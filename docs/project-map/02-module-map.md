# 模块地图

| 模块 | 责任 | 优先阅读 |
| --- | --- | --- |
| `scaffold-core` | `ProjectSpec`、Feature SPI、模板合并、路径安全、原子输出 | `ScaffoldGenerator`、`FeatureRegistry` |
| `scaffold-templates` | 必选 base Feature 和生成项目 DDD 模板 | `DddBaseFeature`、base manifest |
| `scaffold-modules/scaffold-module-mysql` | MySQL 依赖、profile、Repository Adapter | `MysqlFeature` |
| `scaffold-modules/scaffold-module-redis` | Lettuce 依赖、profile、Cache Adapter | `RedisFeature` |
| `scaffold-modules/scaffold-module-dubbo` | Dubbo 依赖、profile、Gateway Adapter | `DubboFeature` |
| `scaffold-cli` | 命令解析、Feature 展示、可选 Maven 验证 | `CreateCommand` |
| `scaffold-tests` | 多 Feature 组合、文件与安全约束测试 | `GeneratedProjectTest` |

## 关键包结构

- `io.github.javamicroservicescaffold.core.model`
- `io.github.javamicroservicescaffold.core.feature`
- `io.github.javamicroservicescaffold.core.generator`
- `io.github.javamicroservicescaffold.templates`
- `io.github.javamicroservicescaffold.modules.*`
- `io.github.javamicroservicescaffold.cli`

## 依赖方向

```text
scaffold-cli ───────┐
scaffold-templates ─┼─> scaffold-core
module-* ───────────┤
scaffold-tests ─────┘ (同时消费所有实现)
```

## 禁止依赖

- `scaffold-core` 不得依赖 CLI、模板或任何具体可选模块。
- 可选模块之间不得互相依赖。
- 生成项目的 domain 不得依赖 Spring、interfaces 或 infrastructure。
- 生成项目的 application 不得依赖具体 Memory/Real Adapter。
