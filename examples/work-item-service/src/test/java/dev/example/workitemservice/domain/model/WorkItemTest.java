package dev.example.workitemservice.domain.model;

import dev.example.workitemservice.shared.domain.DomainException;
import org.junit.jupiter.api.Test;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class WorkItemTest {

    private static final Instant NOW = Instant.parse("2026-01-02T03:04:05Z");
    private static final Clock CLOCK = Clock.fixed(NOW, ZoneOffset.UTC);

    @Test
    void createsAnOpenWorkItem() {
        WorkItem workItem = WorkItem.create("Ship the sample", CLOCK);

        assertThat(workItem.status()).isEqualTo(WorkItemStatus.OPEN);
        assertThat(workItem.createdAt()).isEqualTo(NOW);
        assertThat(workItem.completedAt()).isNull();
    }

    @Test
    void completesOnlyOnce() {
        WorkItem workItem = WorkItem.create("Ship the sample", CLOCK);
        workItem.complete(CLOCK);

        assertThat(workItem.status()).isEqualTo(WorkItemStatus.COMPLETED);
        assertThat(workItem.completedAt()).isEqualTo(NOW);
        assertThatThrownBy(() -> workItem.complete(CLOCK))
                .isInstanceOf(DomainException.class)
                .hasMessageContaining("already completed");
    }

    @Test
    void rejectsBlankTitle() {
        assertThatThrownBy(() -> WorkItem.create("  ", CLOCK))
                .isInstanceOf(DomainException.class)
                .hasMessageContaining("must not be blank");
    }
}
