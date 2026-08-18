package dev.example.workitemservice.domain.model;

import dev.example.workitemservice.shared.domain.DomainException;

import java.time.Clock;
import java.time.Instant;
import java.util.Objects;

public final class WorkItem {

    private static final int MAX_TITLE_LENGTH = 120;

    private final WorkItemId id;
    private final String title;
    private final Instant createdAt;
    private WorkItemStatus status;
    private Instant completedAt;

    private WorkItem(
            WorkItemId id,
            String title,
            WorkItemStatus status,
            Instant createdAt,
            Instant completedAt
    ) {
        this.id = Objects.requireNonNull(id, "id");
        this.title = normalizeTitle(title);
        this.status = Objects.requireNonNull(status, "status");
        this.createdAt = Objects.requireNonNull(createdAt, "createdAt");
        this.completedAt = completedAt;
        if (status == WorkItemStatus.COMPLETED && completedAt == null) {
            throw new DomainException("A completed work item requires completedAt.");
        }
        if (status == WorkItemStatus.OPEN && completedAt != null) {
            throw new DomainException("An open work item cannot have completedAt.");
        }
    }

    public static WorkItem create(String title, Clock clock) {
        return new WorkItem(
                WorkItemId.newId(),
                title,
                WorkItemStatus.OPEN,
                Instant.now(clock),
                null
        );
    }

    public static WorkItem reconstitute(
            WorkItemId id,
            String title,
            WorkItemStatus status,
            Instant createdAt,
            Instant completedAt
    ) {
        return new WorkItem(id, title, status, createdAt, completedAt);
    }

    public void complete(Clock clock) {
        if (status == WorkItemStatus.COMPLETED) {
            throw new DomainException("Work item is already completed.");
        }
        status = WorkItemStatus.COMPLETED;
        completedAt = Instant.now(clock);
    }

    public WorkItem copy() {
        return reconstitute(id, title, status, createdAt, completedAt);
    }

    public WorkItemId id() {
        return id;
    }

    public String title() {
        return title;
    }

    public WorkItemStatus status() {
        return status;
    }

    public Instant createdAt() {
        return createdAt;
    }

    public Instant completedAt() {
        return completedAt;
    }

    private static String normalizeTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new DomainException("Work item title must not be blank.");
        }
        String normalized = title.trim();
        if (normalized.length() > MAX_TITLE_LENGTH) {
            throw new DomainException("Work item title must not exceed " + MAX_TITLE_LENGTH + " characters.");
        }
        return normalized;
    }
}
