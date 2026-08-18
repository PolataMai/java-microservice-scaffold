spring:
  config:
    activate:
      on-profile: redis

app:
  adapters:
    redis:
      mode: real
      uri: ${REDIS_URI}
      ttl-seconds: 600
