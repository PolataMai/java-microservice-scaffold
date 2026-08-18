# 需求路由指南

| 需求类型 | 推荐修改路径 | 必查测试 |
| --- | --- | --- |
| 新 CLI 选项 | `CreateCommand` -> `ProjectSpec` -> core validation | CLI/core tests |
| 新模板变量 | `TemplateContext` -> 使用模板 | token escaping/path tests |
| 新可选模块 | module aggregator -> Feature provider -> manifest/templates -> CLI classpath | feature combination test |
| 新查询 API | Controller -> ApplicationService -> read Port -> Adapter | JUnit + ArchUnit |
| 新业务规则 | Aggregate/Value Object -> Application call site | domain unit test |
| WorkItem 新字段 | DTO -> view/aggregate -> Repository/Cache/Dubbo mapping | all-adapters generated verify |
| 新外部集成 | application/domain Port -> 独立 infrastructure Feature -> profile | local context + real adapter unit test |
| 状态转换缺陷 | `WorkItem` -> application orchestration -> persistence mapping -> notification | domain + service test |
| 可观测变更 | generated `application*.yml` -> actuator/tracing dependency | startup + health smoke |

任何引入模块、限界上下文、聚合、关键表、状态机或外部系统的修改，都必须同步本项目地图。
