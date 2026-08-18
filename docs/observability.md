# 可观测性基线

生成项目默认包含：

- Spring Boot Actuator
- Micrometer Observation 与 Prometheus registry
- Micrometer Tracing + OpenTelemetry bridge
- OTLP exporter 依赖
- Logstash-compatible JSON stdout 日志
- 自定义 `adapterModes` HealthIndicator

## local 行为

OTLP export 在 local 基线中关闭，避免启动时访问 Collector；trace/span 上下文仍可进入观测和日志。要在部署环境导出 trace，请在环境专属配置中设置 Collector endpoint 并启用 export。

## 端点

- `/actuator/health`
- `/actuator/info`
- `/actuator/metrics`
- `/actuator/prometheus`

Health 详情会显示当前 MySQL、Redis、Dubbo Adapter mode。生产环境是否公开详情与端点必须由平台安全策略决定。
