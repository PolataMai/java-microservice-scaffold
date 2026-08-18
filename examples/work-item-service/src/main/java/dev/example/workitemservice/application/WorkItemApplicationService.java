package dev.example.workitemservice.application;

import dev.example.workitemservice.application.port.out.WorkItemCache;
import dev.example.workitemservice.application.port.out.WorkItemNotificationGateway;
import dev.example.workitemservice.application.view.WorkItemView;
import dev.example.workitemservice.domain.model.WorkItem;
import dev.example.workitemservice.domain.model.WorkItemId;
import dev.example.workitemservice.domain.repository.WorkItemRepository;
import dev.example.workitemservice.shared.domain.DomainException;
import io.micrometer.observation.annotation.Observed;
import org.springframework.stereotype.Service;

import java.time.Clock;

@Service
public class WorkItemApplicationService {

    private final WorkItemRepository repository;
    private final WorkItemCache cache;
    private final WorkItemNotificationGateway notificationGateway;
    private final Clock clock;

    public WorkItemApplicationService(
            WorkItemRepository repository,
            WorkItemCache cache,
            WorkItemNotificationGateway notificationGateway,
            Clock clock
    ) {
        this.repository = repository;
        this.cache = cache;
        this.notificationGateway = notificationGateway;
        this.clock = clock;
    }

    @Observed(name = "work.item.create", contextualName = "create-work-item")
    public WorkItemView create(String title) {
        WorkItem workItem = WorkItem.create(title, clock);
        repository.save(workItem);
        WorkItemView view = WorkItemView.from(workItem);
        cache.put(view);
        return view;
    }

    @Observed(name = "work.item.find", contextualName = "find-work-item")
    public WorkItemView find(String rawId) {
        WorkItemId id = WorkItemId.from(rawId);
        return cache.findById(id).orElseGet(() -> {
            WorkItemView view = WorkItemView.from(requireWorkItem(id));
            cache.put(view);
            return view;
        });
    }

    @Observed(name = "work.item.complete", contextualName = "complete-work-item")
    public WorkItemView complete(String rawId) {
        WorkItemId id = WorkItemId.from(rawId);
        WorkItem workItem = requireWorkItem(id);
        workItem.complete(clock);
        repository.save(workItem);
        WorkItemView view = WorkItemView.from(workItem);
        cache.put(view);
        notificationGateway.completed(view);
        return view;
    }

    private WorkItem requireWorkItem(WorkItemId id) {
        return repository.findById(id)
                .orElseThrow(() -> new DomainException("Work item not found: " + id));
    }
}
