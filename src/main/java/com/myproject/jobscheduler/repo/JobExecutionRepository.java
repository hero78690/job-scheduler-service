package com.myproject.jobscheduler.repo;

import com.myproject.jobscheduler.model.JobExecution;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface JobExecutionRepository extends JpaRepository<JobExecution, Long> {
    List<JobExecution> findByJobIdOrderByAttemptAsc(String jobId);
    Optional<JobExecution> findTopByJobIdOrderByAttemptDesc(String jobId);
}
