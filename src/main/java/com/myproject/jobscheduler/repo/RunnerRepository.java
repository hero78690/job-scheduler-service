package com.myproject.jobscheduler.repo;

import com.myproject.jobscheduler.model.Runner;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RunnerRepository extends JpaRepository<Runner, String> {
}
