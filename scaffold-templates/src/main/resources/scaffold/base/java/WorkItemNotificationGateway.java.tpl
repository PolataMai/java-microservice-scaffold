package {{packageName}}.application.port.out;

import {{packageName}}.application.view.WorkItemView;

public interface WorkItemNotificationGateway {

    void completed(WorkItemView workItem);
}
