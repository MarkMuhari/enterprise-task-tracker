package com.markmuhari.tasktracker.service;

import com.markmuhari.tasktracker.exception.TaskNotFoundException;
import com.markmuhari.tasktracker.model.Task;
import com.markmuhari.tasktracker.model.TaskStatus;
import com.markmuhari.tasktracker.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class TaskServiceTest {

    private TaskService taskService;

    @BeforeEach
    void setUp() {
        taskService = new TaskService();
    }

    @Test
    void shouldCreateTaskWithTodoStatus() {
        // Arrange & Act
        Task created = taskService.createTask("Learn JUnit 5", "Write unit tests for TaskService");

        // Assert
        assertNotNull(created.getId());
        assertEquals("Learn JUnit 5", created.getTitle());
        assertEquals(TaskStatus.TODO, created.getStatus());
        assertTrue(taskService.findTaskById(created.getId()).isPresent());
    }

    @Test
    void shouldUpdateTaskStatusSuccessfully() {
        // Arrange
        Task task = taskService.createTask("Implement Service", "Add stream filters");
        // Act
        Task updated = taskService.updateTaskStatus(task.getId(), TaskStatus.IN_PROGRESS);

        // Assert
        assertEquals(TaskStatus.IN_PROGRESS, updated.getStatus());
    }

    @Test
    void shouldThrowExceptionWhenUpdatingNonExistentTask() {
        // Arrange
        UUID randomId = UUID.randomUUID();

        // Act & Assert
        assertThrows(TaskNotFoundException.class, () -> {
            taskService.updateTaskStatus(randomId, TaskStatus.DONE);
        });
    }

    @Test
    void shouldFilterTasksByAssigneeAndCountByStatus() {
        // Arrange
        User mark = new User("Mark", "mark@example.com");
        Task task1 = taskService.createTask("Task 1", "Desc 1");
        Task task2 = taskService.createTask("Task 2", "Desc 2");
        taskService.assignTaskToUser(task1.getId(), mark);
        taskService.updateTaskStatus(task2.getId(), TaskStatus.DONE);

        // Act
        List<Task> marksTasks = taskService.getTasksByAssignee(mark.getId());
        Map<TaskStatus, Long> statusCounts = taskService.countTasksByStatus();

        // Assert
        assertEquals(1, marksTasks.size());
        assertEquals("Task 1", marksTasks.get(0).getTitle());
        assertEquals(1L, statusCounts.get(TaskStatus.TODO));
        assertEquals(1L, statusCounts.get(TaskStatus.DONE));
    }
}