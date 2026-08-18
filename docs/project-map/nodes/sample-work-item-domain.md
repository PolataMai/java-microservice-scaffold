# WorkItem Sample Domain 节点

## 定位与关键对象

生成项目中的完整示例限界上下文。关键对象为 `WorkItem`、`WorkItemId`、`WorkItemRepository`、`WorkItemApplicationService`、`WorkItemController`。

## 用例与规则

- 创建工作项：标题必填且限长，初始状态 OPEN。
- 查询工作项：先缓存后仓储。
- 完成工作项：仅 OPEN 可完成，记录完成时间，保存后通知。

## 依赖与数据

REST 是上游；Repository、Cache、Notification Gateway 是下游 Port。默认全部进程内；可选 Adapter 可落到 MySQL、Redis、Dubbo。

## 阅读与风险

阅读顺序为 aggregate -> ports -> application service -> controller -> adapters。完成和通知不是原子事务；Cache 是派生数据，Repository 才是事实来源。

## 相关节点

[可选适配器模块](adapter-modules.md)
