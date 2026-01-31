package com.SehajDeep.task_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDateTime;
@Data
public class TaskRequest {
    @NotBlank
    private String taskName;
    @NotNull
    private LocalDateTime scheduledTime;
    private int maxRetries = 3;
}

