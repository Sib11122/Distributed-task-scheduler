package com.SehajDeep.worker_service.model;

import java.time.LocalDateTime;
import java.util.UUID;

public record TaskRecord(
        UUID id,
        String taskName,
        String taskType,
        TaskStatus status,
        LocalDateTime scheduledTime,
        int retries,
        int maxRetries
) {}