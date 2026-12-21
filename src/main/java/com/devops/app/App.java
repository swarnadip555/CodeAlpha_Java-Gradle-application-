package com.devops.app;

import com.devops.app.model.TaskItem;
import com.devops.app.model.TaskItem.Status;
import com.devops.app.service.TaskService;

/**
 * Entry point for the Java Gradle DevOps demo application.
 */
public class App {

    public static void main(String[] args) {
        TaskService service = createSampleService();

        if (args.length > 0 && "--json".equalsIgnoreCase(args[0])) {
            System.out.println(service.toJsonReport());
            return;
        }

        System.out.println("=== Java Gradle Application ===");
        for (TaskItem task : service.listAll()) {
            System.out.printf("[%s] %s - %s%n", task.getId(), task.getStatus(), task.getTitle());
        }
        System.out.printf(
                "Summary: total=%d, completed=%d, in_progress=%d, pending=%d%n",
                service.listAll().size(),
                service.countByStatus(Status.COMPLETED),
                service.countByStatus(Status.IN_PROGRESS),
                service.countByStatus(Status.PENDING)
        );
    }

    public static TaskService createSampleService() {
        TaskService service = new TaskService();
        TaskItem build = service.addTask("Automate Java project builds using Gradle");
        TaskItem deps = service.addTask("Manage dependencies efficiently with Version Catalog");
        TaskItem cicd = service.addTask("Integrate CI/CD pipelines for continuous delivery");

        service.updateStatus(build.getId(), Status.COMPLETED);
        service.updateStatus(deps.getId(), Status.COMPLETED);
        service.updateStatus(cicd.getId(), Status.IN_PROGRESS);
        return service;
    }
}
