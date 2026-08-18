package {{packageName}}.infrastructure.memory;

import {{packageName}}.application.port.out.WorkItemNotificationGateway;
import {{packageName}}.application.view.WorkItemView;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(
        name = "app.adapters.dubbo.mode",
        havingValue = "memory",
        matchIfMissing = true
)
public class LoggingWorkItemNotificationGateway implements WorkItemNotificationGateway {

    private static final Logger LOGGER = LoggerFactory.getLogger(LoggingWorkItemNotificationGateway.class);

    @Override
    public void completed(WorkItemView workItem) {
        LOGGER.atInfo()
                .addKeyValue("workItemId", workItem.id())
                .addKeyValue("adapter", "memory")
                .log("Work item completion notification recorded");
    }
}
