# 项目总览

## 项目定位

`java-microservice-scaffold` 是一个 Java 21、Spring Boot 3.x、DDD-first 的开源项目生成器。它把架构规范和可选基础设施封装为可组合 Feature；生成项目默认使用内存适配器，不需要 MySQL、Redis、注册中心或 Dubbo Provider 即可启动。

## 技术栈

- 生成器：Java 21、Maven、picocli、ServiceLoader
- 生成项目：Spring Boot 3.5、Spring MVC、Validation
- 可观测性：Actuator、Micrometer、Prometheus、Micrometer Tracing、OpenTelemetry、结构化 JSON 日志
- 测试：JUnit 5、AssertJ、ArchUnit、Spring Boot Test
- 可选基础设施：MySQL JDBC、Lettuce Redis、Apache Dubbo

## 架构风格

生成器采用 `ProjectSpec -> FeatureRegistry -> TemplateRenderer -> AtomicProjectWriter` 流水线。生成项目采用 `interfaces -> application -> domain <- infrastructure` 的依赖方向；业务依赖 Port，Memory/Real Adapter 通过配置条件切换。

## 模块概览

- `scaffold-core`：生成模型、Feature SPI、校验、渲染与原子写入。
- `scaffold-templates`：必选 DDD 基线和完整 WorkItem Sample Domain。
- `scaffold-modules`：可选模块聚合器；下含 MySQL、Redis、Dubbo Feature。
- `scaffold-cli`：`jms create` 命令和可选生成后校验。
- `scaffold-tests`：跨模块组合与生成产物测试。

## 核心流程

1. CLI 将用户输入转为 `ProjectSpec`。
2. Registry 发现 base 及可选 Feature，并校验选择。
3. Generator 合并依赖片段和模板文件，检测路径冲突与越界。
4. 临时目录完整写入后原子移动到目标目录。
5. 默认执行生成项目的 Maven `verify`；可显式跳过。
6. 生成项目通过 REST API 驱动 WorkItem 创建、查询和完成流程。

## 启动入口

- 生成器：`io.github.javamicroservicescaffold.cli.JmsCli`
- 生成项目：模板中的 `{{applicationClassName}}`
- 示例 API：`/api/work-items`
- 健康检查：`/actuator/health`

## 推荐阅读顺序

1. [模块地图](02-module-map.md)
2. [生成流水线节点](nodes/generation-pipeline.md)
3. [领域地图](03-domain-map.md)
4. [WorkItem 示例领域节点](nodes/sample-work-item-domain.md)
5. [适配器模块节点](nodes/adapter-modules.md)
