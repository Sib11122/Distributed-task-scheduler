package com.SehajDeep.worker_service.db;

import com.SehajDeep.worker_service.model.TaskRecord;
import com.SehajDeep.worker_service.model.TaskStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.util.List;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class TaskClaimRepository {

    private final JdbcTemplate jdbcTemplate;

    public List<TaskRecord> claimDueTasks(int limit) {

        // ⚠️ This query assumes snake_case column names.
        // If your DB has camelCase columns, we will adjust.
        String sql = """
            WITH cte AS (
              SELECT id
              FROM tasks
              WHERE status = 'SCHEDULED'
                AND scheduled_time <= now()
              ORDER BY scheduled_time ASC
              LIMIT ?
              FOR UPDATE SKIP LOCKED
            )
            UPDATE tasks t
            SET status = 'RUNNING',
                updated_at = now()
            FROM cte
            WHERE t.id = cte.id
            RETURNING t.id, t.task_name, t.task_type, t.status, t.scheduled_time, t.retries, t.max_retries;
        """;

        return jdbcTemplate.query(sql, (ResultSet rs, int rowNum) -> new TaskRecord(
                UUID.fromString(rs.getString("id")),
                rs.getString("task_name"),
                rs.getString("task_type"),
                TaskStatus.valueOf(rs.getString("status")),
                rs.getTimestamp("scheduled_time").toLocalDateTime(),
                rs.getInt("retries"),
                rs.getInt("max_retries")
        ), limit);
    }

    public void markSuccess(UUID id) {
        jdbcTemplate.update("""
            UPDATE tasks
            SET status='SUCCESS', updated_at=now()
            WHERE id = ?
        """, id);
    }

    public void markFailed(UUID id) {
        jdbcTemplate.update("""
            UPDATE tasks
            SET status='FAILED', updated_at=now()
            WHERE id = ?
        """, id);
    }
}