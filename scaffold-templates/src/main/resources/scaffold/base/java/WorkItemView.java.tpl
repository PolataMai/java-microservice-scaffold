package {{packageName}}.application.view;

import {{packageName}}.domain.model.WorkItem;
import {{packageName}}.domain.model.WorkItemStatus;

import java.time.Instant;

public record WorkItemView(
        String id,
        String title,
        WorkItemStatus status,
        Instant createdAt,
        Instant completedAt
) {

    public static WorkItemView from(WorkItem workItem) {
        return new WorkItemView(
                workItem.id().toString(),
                workItem.title(),
                workItem.status(),
                workItem.createdAt(),
                workItem.completedAt()
        );
    }
}
