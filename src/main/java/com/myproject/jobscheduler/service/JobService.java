package com.myproject.jobscheduler.service;

import com.myproject.jobscheduler.model.Job;
import com.myproject.jobscheduler.model.JobExecution;
import com.myproject.jobscheduler.repo.JobExecutionRepository;
import com.myproject.jobscheduler.repo.JobRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Responsible for job lifecycle: saving job definitions and recording executions.
 */
@Service
public class JobService {
    private final JobRepository jobRepository;
    private final JobExecutionRepository executionRepository;

    public JobService(JobRepository jobRepository, JobExecutionRepository executionRepository) {
        this.jobRepository = jobRepository;
        this.executionRepository = executionRepository;
    }

    @Transactional
    public Job saveJob(Job job) {
        return jobRepository.save(job);
    }

    @Transactional
    public JobExecution createExecution(String jobId, int attempt) {
        JobExecution ex = new JobExecution(jobId, attempt, JobExecution.Status.PENDING);
        return executionRepository.save(ex);
    }

    public List<JobExecution> getExecutions(String jobId) {
        return executionRepository.findByJobIdOrderByAttemptAsc(jobId);
    }

    public JobExecution getLatestExecution(String jobId) {
        return executionRepository.findTopByJobIdOrderByAttemptDesc(jobId).orElse(null);
    }
}
