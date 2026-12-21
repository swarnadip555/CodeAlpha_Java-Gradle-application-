package com.devops.app.service;

import com.devops.app.model.TaskItem;
import com.devops.app.model.TaskItem.Status;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Service for managing tasks, status transitions, and JSON reporting.
 */
public class TaskService {

    private static final Logger LOGGER = LoggerFactory.getLogger(TaskService.class);
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    private final Map<String, TaskItem> tasks = new LinkedHashMap<>();
    private int sequence = 1;

    public TaskItem addTask(String title) {
        String id = "TASK-" + sequence++;
        TaskItem item = new TaskItem(id, title);
        tasks.put(id, item);
        LOGGER.info("Added task {} ({})", id, item.getTitle());
        return item;
    }

    public Optional<TaskItem> findById(String id) {
        if (id == null || id.isBlank()) {
            return Optional.empty();
        }
        return Optional.ofNullable(tasks.get(id.trim()));
    }

    public boolean updateStatus(String id, Status newStatus) {
        Optional<TaskItem> existing = findById(id);
        if (existing.isEmpty()) {
            LOGGER.warn("Task not found for id: {}", id);
            return false;
        }
        existing.get().setStatus(newStatus);
        LOGGER.info("Updated task {} to status {}", id, newStatus);
        return true;
    }

    public List<TaskItem> listAll() {
        return Collections.unmodifiableList(new ArrayList<>(tasks.values()));
    }

    public List<TaskItem> listByStatus(Status status) {
        return tasks.values().stream()
                .filter(task -> task.getStatus() == status)
                .toList();
    }

    public long countByStatus(Status status) {
        return tasks.values().stream()
                .filter(task -> task.getStatus() == status)
                .count();
    }

    public String toJsonReport() {
        Map<String, Object> report = new LinkedHashMap<>();
        report.put("totalTasks", tasks.size());
        report.put("completedTasks", countByStatus(Status.COMPLETED));
        report.put("inProgressTasks", countByStatus(Status.IN_PROGRESS));
        report.put("pendingTasks", countByStatus(Status.PENDING));
        report.put("tasks", listAll());
        return GSON.toJson(report);
    }
}
