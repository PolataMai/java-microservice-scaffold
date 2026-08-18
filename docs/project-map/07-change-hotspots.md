# 变更热点与风险

## 高风险热点

- `ScaffoldGenerator`：路径规范化、冲突检测和原子移动决定是否会覆盖用户文件。
- `TemplateContext`：转义错误可能生成非法 XML、Java 或 YAML。
- base manifest：遗漏文件会造成生成项目无法编译。
- 可选模块依赖片段：版本或 scope 不兼容会只在特定 Feature 组合中暴露。
- WorkItem MySQL reconstitution：字段与状态映射必须保持聚合不变量。
- Redis 序列化：`WorkItemView` 演进时需兼容已有缓存或调整 key 版本。

## 并发与事务

- Memory Repository 返回/保存聚合时需避免共享可变实例；WorkItem 设计为受控状态对象。
- V1 MySQL Adapter 使用单次 JDBC 操作，没有跨 Repository 事务；不要将其误认为生产级事务模板。
- 完成流程中的保存与 Dubbo 通知不是原子事务；生产扩展应使用 Outbox/MQ。

## 不应轻易修改

- 依赖方向和 ArchUnit 规则。
- local profile 的零外部依赖承诺。
- 已发布 Feature id（`mysql`、`redis`、`dubbo`）。
- “不覆盖非空目标目录”的写入策略。

## 已知 V1 边界

- 没有数据库迁移工具、可靠事件、认证授权或生产部署清单；这些是明确的后续能力，不是隐藏实现。
