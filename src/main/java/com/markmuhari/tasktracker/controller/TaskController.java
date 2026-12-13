package com.markmuhari.tasktracker.controller;

import com.markmuhari.tasktracker.model.Task;
import com.markmuhari.tasktracker.model.TaskStatus;
import com.markmuhari.tasktracker.service.TaskService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public List<Task> getTasks(@RequestParam(required = false) TaskStatus status) {
        if (status != null) {
            return taskService.getTasksByStatus(status);
        }
        return taskService.getAllTasks();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable UUID id) {
        return taskService.findTaskById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Task createTask(@Valid @RequestBody CreateTaskRequest request) {
        return taskService.createTask(request.title(), request.description());
    }

    @PatchMapping("/{id}/status")
    public Task updateStatus(@PathVariable UUID id, @Valid @RequestBody UpdateStatusRequest request) {
        return taskService.updateTaskStatus(id, request.status());
    }

    @PutMapping("/{id}")
    public Task updateTask(@PathVariable UUID id, @Valid @RequestBody UpdateTaskRequest request) {
        return taskService.updateTaskDetails(id, request.title(), request.description());
    }

    public record UpdateTaskRequest(@NotBlank(message = "Title is required and cannot be blank") String title,
                                    String description) {
    }

    public record CreateTaskRequest(@NotBlank(message = "Title is required and cannot be blank") String title,
                                    String description) {
    }

    public record UpdateStatusRequest(@NotNull(message = "Status is required") TaskStatus status) {
    }
}
