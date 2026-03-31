package com.example.semaphorebarrier.model;

import java.time.Instant;

public record ThreadEvent(
        String workerName,
        EventType eventType,
        Instant timestamp,
        String details
) {
}
