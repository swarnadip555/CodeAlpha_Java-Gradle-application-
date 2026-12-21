package com.devops.app.service;

import com.devops.app.App;
import com.devops.app.model.TaskItem;
import com.devops.app.model.TaskItem.Status;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TaskServiceTest {

    @Test
    void addsTasksWithSequentialIdsAndDefaultPendingStatus() {
        TaskService service = new TaskService();
        TaskItem first = service.addTask("Configure Gradle build");
        TaskItem second = service.addTask("Write unit tests");

        assertEquals("TASK-1", first.getId());
        assertEquals("TASK-2", second.getId());
        assertEquals(Status.PENDING, first.getStatus());
        assertEquals(2, service.listAll().size());
    }

    @Test
    void updatesStatusAndFiltersByStatus() {
        TaskService service = new TaskService();
        TaskItem item = service.addTask("Run CI pipeline");

        assertTrue(service.updateStatus(item.getId(), Status.COMPLETED));
        assertFalse(service.updateStatus("TASK-999", Status.COMPLETED));
        assertEquals(1, service.countByStatus(Status.COMPLETED));
        assertEquals(1, service.listByStatus(Status.COMPLETED).size());
        assertEquals(0, service.countByStatus(Status.PENDING));
    }

    @Test
    void rejectsBlankTitle() {
        TaskService service = new TaskService();
        assertThrows(IllegalArgumentException.class, () -> service.addTask("   "));
    }

    @Test
    void generatesJsonReportWithExpectedFields() {
        TaskService service = App.createSampleService();
        String json = service.toJsonReport();

        assertTrue(json.contains("\"totalTasks\": 3"));
        assertTrue(json.contains("\"completedTasks\": 2"));
        assertTrue(json.contains("\"inProgressTasks\": 1"));
        assertTrue(json.contains("TASK-1"));
    }
}
