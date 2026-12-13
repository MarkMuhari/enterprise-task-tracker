package com.markmuhari.tasktracker.service;

import com.markmuhari.tasktracker.exception.TaskNotFoundException;
import com.markmuhari.tasktracker.model.Task;
import com.markmuhari.tasktracker.model.TaskStatus;
import com.markmuhari.tasktracker.model.User;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class TaskService {
    private final Map<UUID, Task> taskStorage = new HashMap<>();

    public Task createTask(String title, String description) {
        Task task = new Task(title, description);
        taskStorage.put(task.getId(), task);
        return task;
    }

    public Optional<Task> findTaskById(UUID id) {
        return Optional.ofNullable(taskStorage.get(id));
    }

    public Task updateTaskStatus(UUID taskId, TaskStatus newStatus) {
        Task task = findTaskById(taskId).orElseThrow(() -> new TaskNotFoundException(taskId));
        task.updateStatus(newStatus);
        return task;
    }

    public Task assignTaskToUser(UUID taskId, User user) {
        Task task = findTaskById(taskId).orElseThrow(() -> new TaskNotFoundException(taskId));
        task.assignTo(user);
        return task;
    }

    public List<Task> getAllTask() {
        return new ArrayList<>(taskStorage.values());
    }

    public List<Task> getTasksByStatus(TaskStatus status) {
        return taskStorage.values().stream().filter(task -> task.getStatus() == status).toList();
    }

    public List<Task> getTasksByAssignee(UUID userId) {
        return taskStorage.values().stream().filter(task -> task.getAssignee() != null && task.getAssignee().getId().equals(userId)).toList();
    }

    public Map<TaskStatus, Long> countTasksByStatus() {
        return taskStorage.values().stream().collect(Collectors.groupingBy(Task::getStatus, Collectors.counting()));
    }

    public Task updateTaskDetails(UUID taskId, String newTitle, String newDescription) {
        Task task = findTaskById(taskId).orElseThrow(() -> new TaskNotFoundException(taskId));
        task.updateDetails(newTitle, newDescription);
        return task;
    }
}
