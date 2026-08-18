package dev.example.workitemservice.domain.model;

import dev.example.workitemservice.shared.domain.DomainException;

import java.util.Objects;
import java.util.UUID;

public record WorkItemId(UUID value) {

    public WorkItemId {
        Objects.requireNonNull(value, "value");
    }

    public static WorkItemId newId() {
        return new WorkItemId(UUID.randomUUID());
    }

    public static WorkItemId from(String value) {
        try {
            return new WorkItemId(UUID.fromString(value));
        } catch (IllegalArgumentException exception) {
            throw new DomainException("Invalid work item id: " + value);
        }
    }

    @Override
    public String toString() {
        return value.toString();
    }
}
