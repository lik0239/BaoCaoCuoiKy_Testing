package com.example.semaphorebarrier.util;

import com.example.semaphorebarrier.model.ThreadEvent;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class EventLogger {
    private final List<ThreadEvent> events = Collections.synchronizedList(new ArrayList<>());

    public void log(ThreadEvent event) {
        events.add(event);
        System.out.printf("[%s] %-18s %-18s %s%n",
                DateTimeFormatter.ISO_INSTANT.format(event.timestamp()),
                event.workerName(),
                event.eventType(),
                event.details() == null ? "" : event.details());
    }

    public List<ThreadEvent> getEvents() {
        synchronized (events) {
            return List.copyOf(events);
        }
    }
}
