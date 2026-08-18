# Contributing

感谢参与 Java Microservice Scaffold。

## 开发环境

- JDK 21
- Git
- 可访问 Maven Central 的网络

```bash
./mvnw verify
```

## 变更流程

1. 从 issue 或明确的需求开始，保持一次变更只解决一个主题。
2. 先阅读 [项目地图](docs/project-map/index.md)，确认所属模块、领域与风险点。
3. 新 Feature 必须实现 `ScaffoldFeature`，通过 ServiceLoader 注册，且不能让 `scaffold-core` 依赖具体模块。
4. 新真实 Adapter 必须保留 local 的 Memory/No-op 实现和零外部依赖启动能力。
5. 为行为、Feature 组合和架构边界增加测试。
6. 执行全部验收与敏感信息扫描。

```bash
./mvnw verify
./scripts/verify-generated-project.sh
./scripts/scan-secrets.sh
```

## 代码约定

- Java 包全小写，Feature id 使用稳定的小写短名。
- 领域规则放在 aggregate/value object/domain service；应用服务只编排。
- domain 不依赖 Spring；application 不依赖 interfaces/infrastructure。
- 不提交连接凭据、本地环境文件、证书、私钥或构建产物。
- 提交信息使用简短祈使句；pull request 说明变更原因、影响和验证方式。

## 新增可选模块

至少提供：独立 Maven 子模块、Feature provider、ServiceLoader 文件、manifest、真实 Adapter 模板、real profile、生成组合测试、文档和全功能 smoke 验收。
