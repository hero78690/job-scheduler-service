package com.myproject.jobscheduler.repo;

import com.myproject.jobscheduler.model.Job;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<Job, String> {
}
