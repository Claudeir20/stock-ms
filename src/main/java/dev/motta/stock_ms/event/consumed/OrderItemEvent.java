package dev.motta.stock_ms.event.consumed;

import java.math.BigDecimal;
import java.util.UUID;

public record OrderItemEvent(
        UUID productId,
        String name,
        BigDecimal price,
        int quantity
) {
}
