# Examples

`work-item-service` 是由当前 CLI 选择 `mysql,redis,dubbo` 后生成的完整示例。它仍默认使用 local Memory Adapter，可直接运行：

```bash
cd examples/work-item-service
./mvnw verify
./mvnw spring-boot:run
```

该目录由 `scripts/refresh-example.sh` 刷新，展示生成结果而不是第二套手工维护实现。
