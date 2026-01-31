package com.SehajDeep.worker_service.scheduler;

import com.SehajDeep.worker_service.db.TaskClaimRepository;
import com.SehajDeep.worker_service.model.TaskRecord;
import com.SehajDeep.worker_service.service.TaskExecutorService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.concurrent.ExecutorService;

@Slf4j
@Component
public class TaskPollingScheduler {

    private final TaskClaimRepository repo;
    private final TaskExecutorService executor;
    private final ExecutorService pool;

    public TaskPollingScheduler(
            TaskClaimRepository repo,
            TaskExecutorService executor,
            @Qualifier("workerPool") ExecutorService pool
    ) {
        this.repo = repo;
        this.executor = executor;
        this.pool = pool;
    }

    @Scheduled(fixedDelay = 2000)
    public void pollAndExecute() {
        log.info("Polling for due tasks...");

        List<TaskRecord> tasks = repo.claimDueTasks(10);

        if (tasks.isEmpty()) return;

        log.info("Claimed {} task(s)", tasks.size());

        for (TaskRecord t : tasks) {
            pool.submit(() -> runOne(t));
        }
    }

    private void runOne(TaskRecord task) {
        try {
            executor.execute(task);
            repo.markSuccess(task.id());
            log.info("Task {} SUCCESS", task.id());
        } catch (Exception e) {
            repo.markFailed(task.id());
            log.error("Task {} FAILED: {}", task.id(), e.getMessage());
        }
    }
}