package com.myproject.jobscheduler.api;

import com.myproject.jobscheduler.model.Runner;
import com.myproject.jobscheduler.service.RunnerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Runner registration and listing API.
 */
@RestController
@RequestMapping("/api/runners")
public class RunnerController {
    private final RunnerService runnerService;

    public RunnerController(RunnerService runnerService) {
        this.runnerService = runnerService;
    }

    @PostMapping("/register")
    public ResponseEntity<Runner> register(@RequestBody RegisterRunnerRequest req) {
        Runner r = runnerService.register(req.id());
        return ResponseEntity.ok(r);
    }

    @GetMapping
    public ResponseEntity<List<Runner>> list() {
        return ResponseEntity.ok(runnerService.listRunners());
    }
}
