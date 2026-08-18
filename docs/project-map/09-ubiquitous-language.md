# 通用语言

| 中文 | 英文/代码名 | 定义 |
| --- | --- | --- |
| 脚手架 | Scaffold | 本仓库提供的生成器及模板体系 |
| 生成项目 | Generated Project | `jms create` 输出的独立 Spring Boot 项目 |
| 能力/特性 | Feature / `ScaffoldFeature` | 可发现、可组合的一组依赖和模板贡献 |
| 基线 | Base Feature | 永远存在的 DDD、Sample Domain、可观测性和测试 |
| 适配器 | Adapter | Port 的 Memory 或真实基础设施实现 |
| 端口 | Port | application/domain 对外部能力的抽象 |
| 工作项 | WorkItem | Sample Domain 的聚合根，不等同于生成器内部任务 |
| 内存模式 | memory | local 默认、不访问外部中间件的运行模式 |
| 真实模式 | real | 显式 profile 启用的外部中间件模式 |

命名约定：Feature id 使用小写短名；Java 包全小写；领域类不带 `Entity` 后缀；具体基础设施实现使用 `Mysql`、`Redis`、`Dubbo` 前缀。
