# 设计与生成流水线

## 两套架构

本仓库同时维护“生成器架构”和“生成项目架构”。生成器以 Feature 组合模板；生成项目以 DDD Port/Adapter 隔离业务和基础设施。

```text
CLI -> ProjectSpec -> FeatureRegistry -> ScaffoldGenerator -> Generated Project
                         |                    |
                   ServiceLoader       render + safe write
                         |
              base/mysql/redis/dubbo
```

`scaffold-core` 不引用任何具体 Feature。`scaffold-templates` 提供唯一 required Feature；可选模块通过 `META-INF/services` 注册。Shade 打包时合并这些注册文件，最终 CLI 是一个可执行 jar。

## 生成安全

- 输入先经过 Maven 坐标和 Java package 规则校验。
- 模板目标路径必须是相对路径，规范化后仍在项目根内。
- 多个 Feature 不能写同一路径。
- 非空目标目录不会被覆盖。
- 所有文件先写入 generator-owned 临时目录，成功后原子移动。

## 生成项目依赖方向

```text
interfaces -> application -> domain
                    |           ^
                    v           |
              output ports   repository port
                    ^           ^
                    |           |
               infrastructure adapters
```

ArchUnit 自动检查 domain 的框架隔离、application 的外层隔离以及 interfaces 不依赖 infrastructure。

更细的变更导航见 [项目地图](project-map/index.md)。
