package com.myproject.jobscheduler.model;

import jakarta.persistence.*;
import java.time.Instant;

/**
 * Tracks each execution attempt of a job.
 */
@Entity
@Table(name = "job_executions", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"jobId", "attempt"})
})
public class JobExecution {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String jobId;

    private int attempt;

    @Enumerated(EnumType.STRING)
    private Status status;

    private String runnerId;

    private String resultMessage;

    private Instant startedAt;

    private Instant finishedAt;

    public enum Status { PENDING, SUCCESS, FAILED, RETRYING, DROPPED }

    public JobExecution() {}

    public JobExecution(String jobId, int attempt, Status status) {
        this.jobId = jobId;
        this.attempt = attempt;
        this.status = status;
        this.startedAt = Instant.now();
    }

    // getters/setters...
    public Long getId() { return id; }
    public String getJobId() { return jobId; }
    public int getAttempt() { return attempt; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
    public String getRunnerId() { return runnerId; }
    public void setRunnerId(String runnerId) { this.runnerId = runnerId; }
    public String getResultMessage() { return resultMessage; }
    public void setResultMessage(String resultMessage) { this.resultMessage = resultMessage; }
    public Instant getStartedAt() { return startedAt; }
    public Instant getFinishedAt() { return finishedAt; }
    public void setFinishedAt(Instant finishedAt) { this.finishedAt = finishedAt; }
}
