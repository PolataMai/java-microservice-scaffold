package dev.example.workitemservice.infrastructure.dubbo;

import dev.example.workitemservice.application.port.out.WorkItemNotificationGateway;
import dev.example.workitemservice.application.view.WorkItemView;
import jakarta.annotation.PreDestroy;
import org.apache.dubbo.config.ReferenceConfig;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "app.adapters.dubbo.mode", havingValue = "real")
public class DubboWorkItemNotificationGateway implements WorkItemNotificationGateway {

    private final ReferenceConfig<WorkItemNotificationRpcService> reference;
    private volatile WorkItemNotificationRpcService client;

    public DubboWorkItemNotificationGateway(
            @Value("${app.adapters.dubbo.provider-url}") String providerUrl,
            @Value("${app.adapters.dubbo.timeout-millis:3000}") int timeoutMillis
    ) {
        this.reference = new ReferenceConfig<>();
        this.reference.setInterface(WorkItemNotificationRpcService.class);
        this.reference.setUrl(providerUrl);
        this.reference.setCheck(false);
        this.reference.setTimeout(timeoutMillis);
    }

    @Override
    public void completed(WorkItemView workItem) {
        client().completed(workItem.id(), workItem.title());
    }

    @PreDestroy
    void close() {
        reference.destroy();
    }

    private WorkItemNotificationRpcService client() {
        WorkItemNotificationRpcService current = client;
        if (current == null) {
            synchronized (this) {
                current = client;
                if (current == null) {
                    current = reference.get();
                    client = current;
                }
            }
        }
        return current;
    }
}
