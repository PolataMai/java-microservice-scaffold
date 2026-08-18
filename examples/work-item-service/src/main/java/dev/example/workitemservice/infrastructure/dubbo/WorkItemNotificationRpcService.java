package dev.example.workitemservice.infrastructure.dubbo;

public interface WorkItemNotificationRpcService {

    void completed(String workItemId, String title);
}
