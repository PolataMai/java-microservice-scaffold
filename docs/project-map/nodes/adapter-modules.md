# 可选适配器模块节点

## 定位

三个独立 `ScaffoldFeature`：mysql 提供 Repository、redis 提供 Cache、dubbo 提供 Notification Gateway。

## 关键用例

- 选择 Feature 时向生成 POM 注入依赖并写入真实 Adapter/profile。
- 不选择时不出现相应依赖或真实 Adapter。
- 无论选择与否，默认 local 都由 base Memory Adapter 满足 Port。

## 配置与集成

- MySQL：JDBC URL、用户和凭据只从环境读取；表 `work_items`。
- Redis：URI 从环境读取；key 为 `work-item:{id}`。
- Dubbo：Provider URL 从环境读取；直连 consumer interface。

## 风险与推荐阅读

先读 Feature 类的 dependency contribution，再读 manifest 和 Adapter 模板。变更版本需运行全 Feature 生成、编译、启动、health 四段验收。真实 Adapter 仅是清晰的 V1 参考实现，生产使用前需补连接池、迁移、重试、超时、熔断和可靠事件。
