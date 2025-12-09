package com.myproject.jobscheduler.service;

import com.myproject.jobscheduler.model.Job;
import com.myproject.jobscheduler.model.JobExecution;
import com.myproject.jobscheduler.repo.JobExecutionRepository;
import com.myproject.jobscheduler.repo.JobRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.concurrent.*;

/**
 * Dispatcher coordinates job attempts, retries with exponential backoff, and avoids duplicates using DB records.
 * For simplicity, it runs in-process using a ScheduledExecutorService.
 */
@Service
public class DispatcherService {
    private final JobRepository jobRepository;
    private final JobExecutionRepository executionRepository;
    private final JobService jobService;
    private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(4);
    private final Random random = new Random();

    public DispatcherService(JobRepository jobRepository, JobExecutionRepository executionRepository, JobService jobService) {
        this.jobRepository = jobRepository;
        this.executionRepository = executionRepository;
        this.jobService = jobService;
    }

    /**
     * Trigger a job: create job record, create first execution and dispatch immediately.
     */
    @Transactional
    public void triggerJob(Job job) {
        jobRepository.save(job);
        dispatchAttempt(job.getId(), 1);
    }

    /**
     * Dispatch an execution attempt. Uses retry with exponential backoff (max 3 attempts).
     */
    public void dispatchAttempt(String jobId, int attempt) {
        // create execution record - unique constraint prevents duplicate attempt numbers
        JobExecution exec = null;
        try {
            exec = jobService.createExecution(jobId, attempt);
        } catch (Exception e) {
            // duplicate attempt creation or DB error -> log and abort
            System.out.println("Could not create execution record for " + jobId + " attempt " + attempt + " : " + e.getMessage());
            return;
        }
        final JobExecution current = exec;
        // run the actual execution asynchronously
        scheduler.submit(() -> runExecution(current, jobId, attempt));
    }

    private void runExecution(JobExecution execution, String jobId, int attempt) {
        // simulate picking a runner and executing (here execution is local)
        execution.setStatus(JobExecution.Status.PENDING);
        executionRepository.save(execution);

        // Simulate execution: sleep and random success/failure
        try {
            // simulate work duration
            Thread.sleep(500 + random.nextInt(1000));
            boolean success = random.nextDouble() > 0.4; // 60% success rate
            if (success) {
                execution.setStatus(JobExecution.Status.SUCCESS);
                execution.setResultMessage("Completed successfully");
                execution.setFinishedAt(java.time.Instant.now());
                executionRepository.save(execution);
                return;
            } else {
                throw new RuntimeException("Simulated failure");
            }
        } catch (Exception e) {
            execution.setStatus(JobExecution.Status.FAILED);
            execution.setResultMessage(e.getMessage());
            execution.setFinishedAt(java.time.Instant.now());
            executionRepository.save(execution);
            // decide retry
            if (attempt < 3) {
                execution.setStatus(JobExecution.Status.RETRYING);
                executionRepository.save(execution);
                long backoff = (long) Math.pow(2, attempt) * 1000L; // exponential backoff: 2^attempt seconds
                scheduler.schedule(() -> dispatchAttempt(jobId, attempt + 1), backoff, TimeUnit.MILLISECONDS);
            } else {
                execution.setStatus(JobExecution.Status.DROPPED);
                executionRepository.save(execution);
            }
        }
    }

    public List<JobExecution> getExecutions(String jobId) {
        return executionRepository.findByJobIdOrderByAttemptAsc(jobId);
    }
}
