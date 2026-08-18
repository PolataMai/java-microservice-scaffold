spring:
  application:
    name: {{artifactId}}
  profiles:
    default: local

server:
  shutdown: graceful

management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics,prometheus
  endpoint:
    health:
      show-details: always
      probes:
        enabled: true
  observations:
    annotations:
      enabled: true
  tracing:
    sampling:
      probability: 1.0
  otlp:
    tracing:
      export:
        enabled: false
  info:
    env:
      enabled: true

info:
  app:
    name: ${spring.application.name}
    architecture: ddd-first
    java: 21

logging:
  structured:
    format:
      console: logstash
