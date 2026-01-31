package com.SehajDeep.worker_service.service;

import com.SehajDeep.worker_service.model.TaskRecord;
import org.springframework.stereotype.Service;

@Service
public class TaskExecutorService {

    public void execute(TaskRecord task) {
        // Demo logic
        if (task.taskName() != null && task.taskName().toLowerCase().contains("fail")) {
            throw new RuntimeException("Simulated failure");
        }

        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Interrupted", e);
        }
    }
}