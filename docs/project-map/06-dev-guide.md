# 开发定位指南

## 新增生成器能力

1. 新 CLI 参数：先改 `CreateCommand`，再扩展 `ProjectSpec`。
2. 新模板变量：改 `TemplateContext`，同时增加 core 测试。
3. 新可选中间件：新增 `scaffold-modules/scaffold-module-*`，实现 `ScaffoldFeature` 并注册 ServiceLoader；不要修改 core 判断具体模块。
4. 新模板文件：更新对应 manifest，并检查目标路径是否使用受控 token。

## 修改 Sample Domain

1. 新 API：interfaces DTO/Controller -> application service。
2. 新业务规则：优先放 `WorkItem` 聚合或新增领域对象。
3. 新字段：API DTO -> application view/command -> aggregate -> MySQL 映射 -> Redis 序列化 -> 测试。
4. 新事件/MQ：先定义 application/domain Port，再在独立 Feature 中实现 Adapter。
5. 外部集成：Port -> ACL Adapter -> 条件配置/profile；local 必须保留 Memory/No-op 实现。

## 验证路径

- 根项目：`./mvnw verify`
- 生成全功能项目：`./scripts/verify-generated-project.sh`
- 健康检查：启动生成项目后请求 `/actuator/health` 并断言 `UP`。
- 架构约束：生成项目内的 ArchUnit 测试必须通过。
