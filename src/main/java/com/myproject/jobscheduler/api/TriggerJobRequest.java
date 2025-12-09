package com.myproject.jobscheduler.api;

public record TriggerJobRequest(String jobId, String type, String payload) {}
