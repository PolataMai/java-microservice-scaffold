package {{packageName}}.application.port.out;

import {{packageName}}.application.view.WorkItemView;
import {{packageName}}.domain.model.WorkItemId;

import java.util.Optional;

public interface WorkItemCache {

    Optional<WorkItemView> findById(WorkItemId id);

    void put(WorkItemView workItem);
}
