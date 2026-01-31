package com.SehajDeep.task_service.repository;

import com.SehajDeep.task_service.model.Task;
import com.SehajDeep.task_service.model.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface TaskRepository extends JpaRepository<Task, UUID> {

    List<Task> findByStatusAndScheduledTimeBefore(
            TaskStatus status,
            LocalDateTime time
    );
}