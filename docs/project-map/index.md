# Java Microservice Scaffold 项目地图

## 快速导航

1. [项目总览](00-project-overview.md)
2. [系统上下文](01-system-context.md)
3. [模块地图](02-module-map.md)
4. [领域地图](03-domain-map.md)
5. [请求与生成流程](04-request-flow-map.md)
6. [数据与集成](05-data-and-integration-map.md)
7. [开发定位指南](06-dev-guide.md)
8. [变更热点](07-change-hotspots.md)
9. [需求路由指南](08-requirement-routing-guide.md)
10. [通用语言](09-ubiquitous-language.md)

## 重要节点

- [生成流水线](nodes/generation-pipeline.md)
- [WorkItem Sample Domain](nodes/sample-work-item-domain.md)
- [可选适配器模块](nodes/adapter-modules.md)

## 按问题导航

- 新增 CLI/模板能力：先看生成流水线。
- 新增业务规则/API/字段：先看 WorkItem Sample Domain。
- 新增中间件或修改 MySQL/Redis/Dubbo：先看可选适配器模块。
- 排查生成结果无法启动：按 `CreateCommand -> ScaffoldGenerator -> manifest -> generated pom/application.yml` 阅读。
- 排查 local 外连：检查 conditional mode、profile 和 tracing exporter 开关。
