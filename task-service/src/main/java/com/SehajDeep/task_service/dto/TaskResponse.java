package com.SehajDeep.task_service.dto;

import com.SehajDeep.task_service.model.TaskStatus;
import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.UUID;
@Data
@Builder
public class TaskResponse {
    private UUID id;
    private String taskName;
    private TaskStatus status;
    private LocalDateTime scheduledTime;
}