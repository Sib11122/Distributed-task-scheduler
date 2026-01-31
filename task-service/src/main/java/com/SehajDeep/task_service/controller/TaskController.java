package com.SehajDeep.task_service.controller;

import com.SehajDeep.task_service.dto.TaskRequest;
import com.SehajDeep.task_service.model.Task;
import com.SehajDeep.task_service.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService service;

    @PostMapping
    public Task create(@RequestBody @Valid TaskRequest request) {
        return service.create(request);
    }

    @GetMapping
    public List<Task> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Task getById(@PathVariable UUID id) {
        return service.getById(id);
    }
}