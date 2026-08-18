package dev.example.workitemservice.infrastructure.mysql;

import dev.example.workitemservice.domain.model.WorkItem;
import dev.example.workitemservice.domain.model.WorkItemId;
import dev.example.workitemservice.domain.model.WorkItemStatus;
import dev.example.workitemservice.domain.repository.WorkItemRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Types;
import java.time.Instant;
import java.util.Optional;

@Repository
@ConditionalOnProperty(name = "app.adapters.mysql.mode", havingValue = "real")
public class MysqlWorkItemRepository implements WorkItemRepository {

    private final String url;
    private final String username;
    private final String password;

    public MysqlWorkItemRepository(
            @Value("${app.adapters.mysql.url}") String url,
            @Value("${app.adapters.mysql.username}") String username,
            @Value("${app.adapters.mysql.password}") String password
    ) {
        this.url = url;
        this.username = username;
        this.password = password;
        initializeSchema();
    }

    @Override
    public Optional<WorkItem> findById(WorkItemId id) {
        String sql = "SELECT id, title, status, created_at, completed_at FROM work_items WHERE id = ?";
        try (Connection connection = connection();
             var statement = connection.prepareStatement(sql)) {
            statement.setString(1, id.toString());
            try (ResultSet result = statement.executeQuery()) {
                return result.next() ? Optional.of(toDomain(result)) : Optional.empty();
            }
        } catch (SQLException exception) {
            throw new IllegalStateException("Cannot read work item from MySQL", exception);
        }
    }

    @Override
    public void save(WorkItem workItem) {
        String sql = """
                INSERT INTO work_items (id, title, status, created_at, completed_at)
                VALUES (?, ?, ?, ?, ?)
                ON DUPLICATE KEY UPDATE
                  title = VALUES(title), status = VALUES(status),
                  created_at = VALUES(created_at), completed_at = VALUES(completed_at)
                """;
        try (Connection connection = connection();
             var statement = connection.prepareStatement(sql)) {
            statement.setString(1, workItem.id().toString());
            statement.setString(2, workItem.title());
            statement.setString(3, workItem.status().name());
            statement.setTimestamp(4, Timestamp.from(workItem.createdAt()));
            if (workItem.completedAt() == null) {
                statement.setNull(5, Types.TIMESTAMP);
            } else {
                statement.setTimestamp(5, Timestamp.from(workItem.completedAt()));
            }
            statement.executeUpdate();
        } catch (SQLException exception) {
            throw new IllegalStateException("Cannot save work item to MySQL", exception);
        }
    }

    private void initializeSchema() {
        String sql = """
                CREATE TABLE IF NOT EXISTS work_items (
                  id CHAR(36) PRIMARY KEY,
                  title VARCHAR(120) NOT NULL,
                  status VARCHAR(20) NOT NULL,
                  created_at TIMESTAMP(6) NOT NULL,
                  completed_at TIMESTAMP(6) NULL
                )
                """;
        try (Connection connection = connection();
             var statement = connection.createStatement()) {
            statement.execute(sql);
        } catch (SQLException exception) {
            throw new IllegalStateException("Cannot initialize MySQL work_items table", exception);
        }
    }

    private WorkItem toDomain(ResultSet result) throws SQLException {
        Timestamp completedAt = result.getTimestamp("completed_at");
        return WorkItem.reconstitute(
                WorkItemId.from(result.getString("id")),
                result.getString("title"),
                WorkItemStatus.valueOf(result.getString("status")),
                result.getTimestamp("created_at").toInstant(),
                completedAt == null ? null : completedAt.toInstant()
        );
    }

    private Connection connection() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }
}
