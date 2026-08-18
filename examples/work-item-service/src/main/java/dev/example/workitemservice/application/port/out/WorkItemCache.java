package dev.example.workitemservice.application.port.out;

import dev.example.workitemservice.application.view.WorkItemView;
import dev.example.workitemservice.domain.model.WorkItemId;

import java.util.Optional;

public interface WorkItemCache {

    Optional<WorkItemView> findById(WorkItemId id);

    void put(WorkItemView workItem);
}
