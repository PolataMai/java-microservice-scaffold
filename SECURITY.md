# Security Policy

## Supported versions

V1 发布前仅维护主分支；首次稳定发布后，本节会列出受支持版本。

## Reporting a vulnerability

请通过 GitHub 仓库的 **Security → Report a vulnerability** 私密报告，不要在公开 issue 中披露可利用细节。维护者会确认影响范围、准备修复并协调披露。

## Credential policy

仓库、模板、示例和测试数据不得包含真实连接凭据、访问令牌、私钥、证书或个人环境文件。真实 Adapter 的连接信息必须在运行时从环境或部署平台的 secret store 注入。
