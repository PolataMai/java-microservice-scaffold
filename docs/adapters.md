# Adapter 选择

## 原则

选择 MySQL、Redis 或 Dubbo 表示把真实 Adapter 和其依赖生成进项目，并不表示 local 启动时访问它。应用和领域只依赖 Port。

| Port | Memory Adapter | Real Adapter | 配置开关 |
| --- | --- | --- | --- |
| `WorkItemRepository` | ConcurrentHashMap | MySQL JDBC | `app.adapters.mysql.mode` |
| `WorkItemCache` | ConcurrentHashMap | Lettuce Redis | `app.adapters.redis.mode` |
| `WorkItemNotificationGateway` | 结构化日志 | Dubbo direct consumer | `app.adapters.dubbo.mode` |

`application-local.yml` 将三者设为 `memory`。每个可选 Feature 单独生成 `application-<feature>.yml`，通过 `local,<feature>` 的 profile 顺序覆盖为 `real`。

## 真实连接

真实 profile 不提供默认地址或默认连接凭据。运行前设置模板中声明的环境变量，再显式启用 profile。不要把本地值写回版本库。

## 生产扩展

MySQL 参考实现使用 DriverManager 和幂等建表，适合解释映射规则；生产建议替换为连接池与 Flyway/Liquibase。Redis 需要补失败降级策略。Dubbo 完成通知和数据库保存不是原子事务，生产建议引入 Outbox 与可靠消息。
