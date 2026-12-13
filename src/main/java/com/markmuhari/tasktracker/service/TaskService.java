package com.markmuhari.tasktracker.service;

import com.markmuhari.tasktracker.exception.TaskNotFoundException;
import com.markmuhari.tasktracker.model.Task;
import com.markmuhari.tasktracker.model.TaskStatus;
import com.markmuhari.tasktracker.model.User;
import com.markmuhari.tasktracker.repository.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Transactional
    public Task createTask(String title, String description) {
        Task task = new Task(title, description);
        return taskRepository.save(task);
    }

    public Optional<Task> findTaskById(UUID id) {
        return taskRepository.findById(id);
    }

    @Transactional
    public Task updateTaskStatus(UUID taskId, TaskStatus newStatus) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new TaskNotFoundException(taskId));
        task.updateStatus(newStatus);
        return task;
    }

    @Transactional
    public Task updateTaskDetails(UUID taskId, String newTitle, String newDescription) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new TaskNotFoundException(taskId));
        task.updateDetails(newTitle, newDescription);
        return task;
    }

    @Transactional
    public Task assignTaskToUser(UUID taskId, User user) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new TaskNotFoundException(taskId));
        task.assignTo(user);
        return task;
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public List<Task> getTasksByStatus(TaskStatus status) {
        return taskRepository.findByStatus(status);
    }

    public List<Task> getTasksByAssignee(UUID userId) {
        return taskRepository.findByAssigneeId(userId);
    }

    public Map<TaskStatus, Long> countTasksByStatus() {
        return taskRepository.findAll().stream()
                .collect(Collectors.groupingBy(Task::getStatus, Collectors.counting()));
    }
}