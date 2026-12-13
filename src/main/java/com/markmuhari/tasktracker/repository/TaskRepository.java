package com.markmuhari.tasktracker.repository;

import com.markmuhari.tasktracker.model.Task;
import com.markmuhari.tasktracker.model.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface TaskRepository extends JpaRepository<Task, UUID> {

    List<Task> findByStatus(TaskStatus status);

    List<Task> findByAssigneeId(UUID userId);
}