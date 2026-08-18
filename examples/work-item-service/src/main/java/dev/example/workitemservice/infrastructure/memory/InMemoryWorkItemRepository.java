package dev.example.workitemservice.infrastructure.memory;

import dev.example.workitemservice.domain.model.WorkItem;
import dev.example.workitemservice.domain.model.WorkItemId;
import dev.example.workitemservice.domain.repository.WorkItemRepository;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
@ConditionalOnProperty(
        name = "app.adapters.mysql.mode",
        havingValue = "memory",
        matchIfMissing = true
)
public class InMemoryWorkItemRepository implements WorkItemRepository {

    private final ConcurrentHashMap<WorkItemId, WorkItem> store = new ConcurrentHashMap<>();

    @Override
    public Optional<WorkItem> findById(WorkItemId id) {
        return Optional.ofNullable(store.get(id)).map(WorkItem::copy);
    }

    @Override
    public void save(WorkItem workItem) {
        store.put(workItem.id(), workItem.copy());
    }
}
