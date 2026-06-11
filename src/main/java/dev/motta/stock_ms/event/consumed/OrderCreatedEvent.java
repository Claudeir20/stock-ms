package dev.motta.stock_ms.event.consumed;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record OrderCreatedEvent(
        UUID eventId,
        UUID orderId,
        UUID clientId,
        List<OrderItemEvent> items,
        BigDecimal total,
        LocalDateTime createdAt,
        LocalDateTime occurredAt
) {
}
