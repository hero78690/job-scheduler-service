package com.myproject.jobscheduler.model;

import jakarta.persistence.*;
import java.time.Instant;

/**
 * Registered runner instance.
 */
@Entity
@Table(name = "runners")
public class Runner {
    @Id
    private String id;

    private Instant lastHeartbeat;

    public Runner() {}

    public Runner(String id) {
        this.id = id;
        this.lastHeartbeat = Instant.now();
    }

    // getters/setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Instant getLastHeartbeat() { return lastHeartbeat; }
    public void setLastHeartbeat(Instant lastHeartbeat) { this.lastHeartbeat = lastHeartbeat; }
}
