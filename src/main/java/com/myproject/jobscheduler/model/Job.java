package com.myproject.jobscheduler.model;

import jakarta.persistence.*;
import java.time.Instant;

/**
 * Job definition (triggered by client).
 */
@Entity
@Table(name = "jobs")
public class Job {
    @Id
    private String id;

    private String type;

    @Lob
    private String payload;

    private Instant createdAt = Instant.now();

    public Job() {}

    public Job(String id, String type, String payload) {
        this.id = id;
        this.type = type;
        this.payload = payload;
    }

    // getters and setters omitted for brevity (generate in IDE)
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getPayload() { return payload; }
    public void setPayload(String payload) { this.payload = payload; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
