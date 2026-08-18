package dev.example.workitemservice.interfaces.rest;

import dev.example.workitemservice.application.view.WorkItemView;
import dev.example.workitemservice.domain.model.WorkItemStatus;

import java.time.Instant;

public record WorkItemResponse(
        String id,
        String title,
        WorkItemStatus status,
        Instant createdAt,
        Instant completedAt
) {

    static WorkItemResponse from(WorkItemView view) {
        return new WorkItemResponse(
                view.id(),
                view.title(),
                view.status(),
                view.createdAt(),
                view.completedAt()
        );
    }
}
