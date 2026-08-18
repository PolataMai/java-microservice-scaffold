# 请求与生成流程地图

## 生成项目流程

```text
jms create
  -> CreateCommand
  -> ProjectSpec validation
  -> FeatureRegistry selection
  -> ScaffoldGenerator merge/render
  -> temporary directory
  -> atomic move
  -> generated ./mvnw verify
```

失败时不会把半成品移动到最终目录；现有非空目标目录不会被覆盖。

## WorkItem 同步流程

- 创建：Controller -> ApplicationService -> `WorkItem.create` -> Repository.save -> Cache.put -> View。
- 查询：Controller -> ApplicationService -> Cache.get -> Repository.findById（miss）-> Cache.put -> View。
- 完成：Controller -> ApplicationService -> Repository.findById -> `WorkItem.complete` -> Repository.save -> Cache.put -> NotificationGateway -> View。

## 其他流

- 异步/MQ：V1 未引入，待后续 Feature 扩展。
- 定时任务：V1 无。
- 回调：V1 无。
- 领域事件：完成时间由聚合生成；跨进程发布待 MQ Feature 引入。当前通知由应用层显式编排，避免伪装成可靠事件。
