package dev.example.workitemservice.infrastructure.observability;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

@Component("adapterModes")
public class AdapterHealthIndicator implements HealthIndicator {

    private final String mysqlMode;
    private final String redisMode;
    private final String dubboMode;

    public AdapterHealthIndicator(
            @Value("${app.adapters.mysql.mode:memory}") String mysqlMode,
            @Value("${app.adapters.redis.mode:memory}") String redisMode,
            @Value("${app.adapters.dubbo.mode:memory}") String dubboMode
    ) {
        this.mysqlMode = mysqlMode;
        this.redisMode = redisMode;
        this.dubboMode = dubboMode;
    }

    @Override
    public Health health() {
        return Health.up()
                .withDetail("mysql", mysqlMode)
                .withDetail("redis", redisMode)
                .withDetail("dubbo", dubboMode)
                .build();
    }
}
