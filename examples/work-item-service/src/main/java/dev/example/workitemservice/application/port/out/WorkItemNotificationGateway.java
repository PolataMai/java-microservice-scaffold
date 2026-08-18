package dev.example.workitemservice.application.port.out;

import dev.example.workitemservice.application.view.WorkItemView;

public interface WorkItemNotificationGateway {

    void completed(WorkItemView workItem);
}
