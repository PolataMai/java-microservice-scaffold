package {{packageName}}.domain.repository;

import {{packageName}}.domain.model.WorkItem;
import {{packageName}}.domain.model.WorkItemId;

import java.util.Optional;

public interface WorkItemRepository {

    Optional<WorkItem> findById(WorkItemId id);

    void save(WorkItem workItem);
}
