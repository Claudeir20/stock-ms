package dev.motta.stock_ms.event.consumed;

import com.fasterxml.jackson.annotation.JsonAlias;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record ProductCreatedEvent(
        @JsonAlias("id")
        UUID productId,
        String name,
        BigDecimal price,
        int quantity,
        LocalDateTime occurredAt
) {
}
