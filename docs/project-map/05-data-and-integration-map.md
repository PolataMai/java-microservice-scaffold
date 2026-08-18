# 数据与集成地图

## 数据落点

- Memory Repository：进程内 `ConcurrentHashMap<WorkItemId, WorkItem>`。
- MySQL：`work_items(id, title, status, created_at, completed_at)`；Adapter 启动时幂等建表。
- Memory Cache：进程内 `ConcurrentHashMap<String, WorkItemView>`。
- Redis：`work-item:{id}`，JSON 值，默认 TTL 10 分钟。

## 外部接口

- Dubbo Consumer 接口：`WorkItemNotificationRpcService.completed(id, title)`。
- REST：`/api/work-items`。
- Observability：`/actuator/health|info|metrics|prometheus`。

## 配置与开关

- `app.adapters.mysql.mode=memory|real`
- `app.adapters.redis.mode=memory|real`
- `app.adapters.dubbo.mode=memory|real`
- `local` 为默认 profile，三个 mode 均为 memory。
- `mysql`、`redis`、`dubbo` profile 只在对应 Feature 被生成时存在，并从环境变量读取真实连接信息。
- `management.otlp.tracing.export.enabled=false` 保证 local 不连接 Collector。

## ACL/Adapter

MySQL Repository、Redis Cache、Dubbo Gateway 都位于 infrastructure adapter。外部 DTO/协议不进入 domain。V1 没有 MQ topic 或 consumer。
