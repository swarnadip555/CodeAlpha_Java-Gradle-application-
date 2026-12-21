package com.devops.app.model;

import java.time.Instant;
import java.util.Objects;

/**
 * Represents a tracked task in the application.
 */
public final class TaskItem {

    public enum Status {
        PENDING,
        IN_PROGRESS,
        COMPLETED
    }

    private final String id;
    private final String title;
    private Status status;
    private final String createdAt;

    public TaskItem(String id, String title) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Task id must not be blank");
        }
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Task title must not be blank");
        }
        this.id = id.trim();
        this.title = title.trim();
        this.status = Status.PENDING;
        this.createdAt = Instant.now().toString();
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = Objects.requireNonNull(status, "Status must not be null");
    }

    public String getCreatedAt() {
        return createdAt;
    }
}
