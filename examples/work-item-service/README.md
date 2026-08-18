# work-item-service

Complete DDD sample with optional infrastructure adapters.

Generated with Java Microservice Scaffold. Selected optional features: `dubbo, mysql, redis`.

## Run locally

Local is the default profile and uses only in-process Memory Adapters:

```bash
./mvnw spring-boot:run
```

No MySQL, Redis, registry, Dubbo Provider, or telemetry collector is required.

```bash
curl -s http://localhost:8080/actuator/health

curl -s -X POST http://localhost:8080/api/work-items \
  -H 'Content-Type: application/json' \
  -d '{"title":"Ship the first capability"}'
```

## Verify

```bash
./mvnw verify
```

The test suite includes domain tests, API/context tests, and ArchUnit dependency rules.

## Architecture

See [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md). Business code depends on ports; Memory and real infrastructure adapters are selected with profiles.

## Real adapters

When an optional adapter was selected during generation, activate its profile after providing the environment variables documented in `application-<adapter>.yml`. For example:

```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=local,mysql
```

Do not commit connection credentials. Keep them in your deployment secret store or local environment.

## Observability

- Health: `/actuator/health`
- Metrics: `/actuator/metrics`
- Prometheus: `/actuator/prometheus`
- Tracing: Micrometer Tracing with OpenTelemetry; OTLP export is disabled in local
- Logs: Logstash-compatible structured JSON on stdout

## License

Apache License 2.0.
