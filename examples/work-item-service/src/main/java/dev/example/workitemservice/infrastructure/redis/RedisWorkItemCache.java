package dev.example.workitemservice.infrastructure.redis;

import dev.example.workitemservice.application.port.out.WorkItemCache;
import dev.example.workitemservice.application.view.WorkItemView;
import dev.example.workitemservice.domain.model.WorkItemId;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.lettuce.core.RedisClient;
import io.lettuce.core.api.StatefulRedisConnection;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@ConditionalOnProperty(name = "app.adapters.redis.mode", havingValue = "real")
public class RedisWorkItemCache implements WorkItemCache {

    private static final String KEY_PREFIX = "work-item:";

    private final ObjectMapper objectMapper;
    private final RedisClient client;
    private final StatefulRedisConnection<String, String> connection;
    private final long ttlSeconds;

    public RedisWorkItemCache(
            ObjectMapper objectMapper,
            @Value("${app.adapters.redis.uri}") String uri,
            @Value("${app.adapters.redis.ttl-seconds:600}") long ttlSeconds
    ) {
        this.objectMapper = objectMapper;
        this.client = RedisClient.create(uri);
        this.connection = client.connect();
        this.ttlSeconds = ttlSeconds;
    }

    @Override
    public Optional<WorkItemView> findById(WorkItemId id) {
        String json = connection.sync().get(key(id.toString()));
        if (json == null) {
            return Optional.empty();
        }
        try {
            return Optional.of(objectMapper.readValue(json, WorkItemView.class));
        } catch (JsonProcessingException exception) {
            throw new IllegalStateException("Cannot deserialize cached work item", exception);
        }
    }

    @Override
    public void put(WorkItemView workItem) {
        try {
            connection.sync().setex(
                    key(workItem.id()),
                    ttlSeconds,
                    objectMapper.writeValueAsString(workItem)
            );
        } catch (JsonProcessingException exception) {
            throw new IllegalStateException("Cannot serialize work item for Redis", exception);
        }
    }

    @PreDestroy
    void close() {
        connection.close();
        client.shutdown();
    }

    private static String key(String id) {
        return KEY_PREFIX + id;
    }
}
