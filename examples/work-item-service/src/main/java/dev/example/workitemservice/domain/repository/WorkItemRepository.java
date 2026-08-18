package dev.example.workitemservice.domain.repository;

import dev.example.workitemservice.domain.model.WorkItem;
import dev.example.workitemservice.domain.model.WorkItemId;

import java.util.Optional;

public interface WorkItemRepository {

    Optional<WorkItem> findById(WorkItemId id);

    void save(WorkItem workItem);
}
