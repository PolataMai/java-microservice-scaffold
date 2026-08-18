# Java Microservice Scaffold

[![CI](https://github.com/PolataMai/java-microservice-scaffold/actions/workflows/ci.yml/badge.svg)](https://github.com/PolataMai/java-microservice-scaffold/actions/workflows/ci.yml)
[![Secret scan](https://github.com/PolataMai/java-microservice-scaffold/actions/workflows/secret-scan.yml/badge.svg)](https://github.com/PolataMai/java-microservice-scaffold/actions/workflows/secret-scan.yml)
[![License](https://img.shields.io/badge/license-Apache--2.0-blue.svg)](LICENSE)

一个可组合、可开源的 Java 微服务项目生成器。V1 固化 Java 21、Spring Boot 3.5、DDD-first、可观测基线和完整 WorkItem Sample Domain；MySQL、Redis、Dubbo 在生成时可选，但生成项目默认使用 Memory Adapter，不安装任何中间件也能直接运行。

> V1 的产品承诺：生成、验证、启动、健康检查全部成功，local profile 零外部依赖。

## 30 秒开始

前置要求：JDK 21。仓库和生成项目都携带 Maven Wrapper，不要求预装 Maven。

```bash
git clone https://github.com/PolataMai/java-microservice-scaffold.git
cd java-microservice-scaffold
./mvnw package

./jms features
./jms create payment-service \
  --group-id com.example \
  --features mysql,redis,dubbo \
  --output ./generated
```

CLI 默认对生成项目执行 `./mvnw verify`。只想快速查看文件时可加 `--skip-verify`。

```bash
cd generated/payment-service
./mvnw spring-boot:run
```

```bash
curl -s http://localhost:8080/actuator/health
curl -s -X POST http://localhost:8080/api/work-items \
  -H 'Content-Type: application/json' \
  -d '{"title":"Ship the first capability"}'
```

## 生成内容

- Java 21 + Spring Boot 3.5.16
- DDD 分层：`interfaces`、`application`、`domain`、`infrastructure`
- 完整 WorkItem 聚合：创建、查询、完成、规则校验、持久化、缓存、完成通知
- Actuator、Health、Micrometer、Prometheus、Micrometer Tracing、OpenTelemetry
- Spring Boot 原生 Logstash JSON 结构化日志
- JUnit 5、Spring Boot Test、ArchUnit
- Maven Wrapper、README、架构文档、Apache-2.0 License、`.gitignore`

## 可选模块

| Feature | 生成内容 | local 默认 | real profile |
| --- | --- | --- | --- |
| `mysql` | JDBC Repository Adapter、建表基线 | InMemory Repository | `mysql` |
| `redis` | Lettuce Cache Adapter、10 分钟 TTL | InMemory Cache | `redis` |
| `dubbo` | Dubbo Consumer Gateway Adapter | Logging Gateway | `dubbo` |

选择 Feature 只表示“生成真实适配器能力”，不会改变默认运行模式。真实连接配置只从环境读取，不在仓库或模板内保存连接凭据。

## CLI

```text
jms create <project-name>
  --group-id <group>
  --artifact-id <artifact>
  --package-name <package>
  --description <text>
  --features mysql,redis,dubbo
  --output <directory>
  --skip-verify
```

生成器拒绝非法 Maven/Java 标识、未知 Feature、目标路径越界、模板路径冲突以及非空目标目录。文件先写入临时目录，完整成功后再移动到最终位置。

## 模块结构

```text
java-microservice-scaffold
├── scaffold-cli
├── scaffold-core
├── scaffold-templates
├── scaffold-modules
│   ├── scaffold-module-mysql
│   ├── scaffold-module-redis
│   └── scaffold-module-dubbo
├── scaffold-tests
├── examples
└── docs
```

`scaffold-core` 只定义生成模型和 `ScaffoldFeature` SPI，不知道任何具体中间件。模板和三个可选模块通过 Java ServiceLoader 注册，因此后续可以独立增加 Kafka、RabbitMQ、Nacos 等 Feature。

## 验收

```bash
./mvnw verify
./scripts/verify-generated-project.sh
./scripts/scan-secrets.sh
```

第二条会生成全 Feature 项目，执行其 `mvn verify`，启动 jar，并断言 `/actuator/health` 返回 `UP`。CI 对 pull request 和主分支重复执行这些检查。

## 文档

- [设计与生成流水线](docs/architecture.md)
- [Memory/Real Adapter 切换](docs/adapters.md)
- [可观测性基线](docs/observability.md)
- [安全与凭据规则](docs/security.md)
- [项目地图](docs/project-map/index.md)
- [贡献指南](CONTRIBUTING.md)
- [变更记录](CHANGELOG.md)

## V1 边界

真实 Adapter 是清晰可运行的参考实现，不宣称替代生产平台能力。正式上线前通常还需要数据库迁移、连接池治理、可靠事件/Outbox、认证授权、重试熔断、配置中心和部署清单。local 零依赖及 DDD 依赖方向不应因这些扩展而破坏。

## License

Apache License 2.0。
