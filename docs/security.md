# 安全与敏感信息规则

## 仓库规则

- 不提交 `.env`、私钥、证书、keystore、私有 Spring 配置或构建产物。
- 模板只声明环境变量名，不包含真实值。
- Pull request CI 使用 gitleaks 扫描完整 Git 历史。
- GitHub Actions 只授予 `contents: read`，不在 workflow 中声明写权限。
- 示例数据必须是显然的非生产占位内容。

## 本地提交前

```bash
./scripts/scan-secrets.sh
git diff --cached
```

如果发现误提交的敏感值，仅删除最新文件并不足够；应立即轮换该值，并按团队流程清理历史和通知维护者。

## 生成项目

生成项目的 `.gitignore` 同样排除常见凭据文件。真实 Adapter 从运行环境读取连接配置。部署时使用平台 secret store，并限制 Actuator 暴露范围。
