# 生成流水线节点

## 定位与关键类

生成器核心节点，覆盖 `ProjectSpec`、`FeatureRegistry`、`ScaffoldGenerator`、`TemplateContext` 和 CLI `CreateCommand`。

## 用例与规则

- 发现 base/optional Feature 并按稳定顺序合并。
- 拒绝未知 Feature、非法 Maven/Java 标识、重复目标路径和路径越界。
- 写入临时目录，全部成功后再移动；不覆盖非空目标。
- `mvnw` 必须带可执行权限。

## 上下游与落点

上游是 CLI/测试；下游是 Feature 模板资源和本地文件系统。无外部服务集成。

## 阅读与风险

先读 core generator，再读 base Feature manifest，最后读 CLI。修改路径处理时重点验证 `..`、绝对路径、符号链接和部分失败；V1 根据设计不跟随模板提供的外部路径。

## 相关节点

[可选适配器模块](adapter-modules.md)
