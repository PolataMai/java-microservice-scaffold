package {{packageName}}.infrastructure.memory;

import {{packageName}}.application.port.out.WorkItemCache;
import {{packageName}}.application.view.WorkItemView;
import {{packageName}}.domain.model.WorkItemId;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Component
@ConditionalOnProperty(
        name = "app.adapters.redis.mode",
        havingValue = "memory",
        matchIfMissing = true
)
public class InMemoryWorkItemCache implements WorkItemCache {

    private final ConcurrentHashMap<String, WorkItemView> cache = new ConcurrentHashMap<>();

    @Override
    public Optional<WorkItemView> findById(WorkItemId id) {
        return Optional.ofNullable(cache.get(id.toString()));
    }

    @Override
    public void put(WorkItemView workItem) {
        cache.put(workItem.id(), workItem);
    }
}
