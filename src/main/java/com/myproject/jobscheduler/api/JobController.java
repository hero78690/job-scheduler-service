package com.myproject.jobscheduler.api;

import com.myproject.jobscheduler.model.Job;
import com.myproject.jobscheduler.model.JobExecution;
import com.myproject.jobscheduler.service.DispatcherService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Job API to trigger jobs and query status.
 */
@RestController
@RequestMapping("/api/jobs")
public class JobController {
    private final DispatcherService dispatcherService;

    public JobController(DispatcherService dispatcherService) {
        this.dispatcherService = dispatcherService;
    }

    @PostMapping
    public ResponseEntity<String> trigger(@RequestBody TriggerJobRequest req) {
        Job j = new Job(req.jobId(), req.type(), req.payload());
        dispatcherService.triggerJob(j);
        return ResponseEntity.accepted().body("Triggered job " + req.jobId());
    }

    @GetMapping("/{jobId}")
    public ResponseEntity<List<JobExecution>> status(@PathVariable String jobId) {
        List<JobExecution> exs = dispatcherService.getExecutions(jobId);
        return ResponseEntity.ok(exs);
    }
}
