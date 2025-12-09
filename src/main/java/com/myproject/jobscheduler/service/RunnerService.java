package com.myproject.jobscheduler.service;

import com.myproject.jobscheduler.model.Runner;
import com.myproject.jobscheduler.repo.RunnerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

/**
 * Manages registered runners (simple heartbeat update on registration).
 */
@Service
public class RunnerService {
    private final RunnerRepository runnerRepository;

    public RunnerService(RunnerRepository runnerRepository) {
        this.runnerRepository = runnerRepository;
    }

    @Transactional
    public Runner register(String id) {
        Runner r = runnerRepository.findById(id).orElse(new Runner(id));
        r.setLastHeartbeat(Instant.now());
        return runnerRepository.save(r);
    }

    public List<Runner> listRunners() {
        return runnerRepository.findAll();
    }
}
