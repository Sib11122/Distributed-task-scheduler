package com.SehajDeep.task_service.service;

import com.SehajDeep.task_service.dto.TaskRequest;
import com.SehajDeep.task_service.model.Task;
import com.SehajDeep.task_service.model.TaskStatus;
import com.SehajDeep.task_service.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository repository;

    public Task create(TaskRequest request) {

        Task task = Task.builder()
                .taskName(request.getTaskName())
                .status(TaskStatus.SCHEDULED)
                .scheduledTime(request.getScheduledTime())
                .retries(0)
                .maxRetries(request.getMaxRetries())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        return repository.save(task);
    }

    public List<Task> getAll() {
        return repository.findAll();
    }

    public Task getById(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));
    }
}