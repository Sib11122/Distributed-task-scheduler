package com.SehajDeep.task_service.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "tasks")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Task {
    @Id
    @GeneratedValue
    private UUID id;

    private String taskName;

    private String taskType;

    @Enumerated(EnumType.STRING)
    private TaskStatus status;

    private LocalDateTime scheduledTime;

    private int retries;

    private int maxRetries;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
