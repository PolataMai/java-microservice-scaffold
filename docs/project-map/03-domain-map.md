# 领域地图

## 生成器领域

- 聚合式输入：`ProjectSpec`，封装项目名、坐标、包名、描述和 Feature 选择。
- 领域能力：Feature 发现与选择、模板贡献合并、目标路径验证、冲突检测、原子生成。
- 扩展点：`ScaffoldFeature`；base 必选，mysql/redis/dubbo 可选。

## 生成项目 Sample Bounded Context

- 限界上下文：Work Management Sample。
- 聚合根：`WorkItem`。
- 值对象：`WorkItemId`。
- 状态：`OPEN`、`COMPLETED`。
- 核心规则：标题非空且限长；只有 OPEN 可完成；重复完成拒绝。
- 仓储 Port：`WorkItemRepository`，位于 domain。
- 应用 Port：`WorkItemCache`、`WorkItemNotificationGateway`，位于 application。
- 应用服务：`WorkItemApplicationService` 负责事务外的流程编排，不承载状态规则。

## 关系

WorkItem 是唯一业务聚合。缓存保存只读 `WorkItemView`；Dubbo 通知只接收完成后的视图；MySQL Adapter 负责聚合持久化映射。三种基础设施都不能反向污染领域模型。
