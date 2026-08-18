# 系统上下文

## 上下游与边界

- 上游：开发者通过 CLI 参数调用生成器；CI 可通过非交互参数调用。
- 输出边界：本地文件系统中的独立 Maven/Spring Boot 项目。
- 数据边界：生成器只读取自身 classpath 模板并写入用户指定目录，不读取业务数据库。
- 异步边界：V1 生成器没有异步任务；生成项目的 tracing exporter 在 local profile 禁用。
- 第三方系统：构建时访问 Maven Central；发布时访问 GitHub。

## 生成项目上下文

- 输入边界：REST `POST/GET /api/work-items`。
- 输出边界：`WorkItemRepository`、`WorkItemCache`、`WorkItemNotificationGateway` 三个 Port。
- 默认下游：进程内 ConcurrentHashMap 和日志通知，无外部依赖。
- 可选下游：MySQL、Redis、Dubbo Provider，仅在对应 real profile 显式启用。
- 运维边界：Actuator 提供 health、info、metrics、prometheus；日志输出 Logstash JSON。

## 信任与安全边界

- 项目名、groupId、package 名及目标路径视为不可信输入并校验。
- 生成路径必须保持在目标项目临时目录之内。
- 模板和仓库不得携带真实凭据；真实适配器只从环境变量读取连接配置。
