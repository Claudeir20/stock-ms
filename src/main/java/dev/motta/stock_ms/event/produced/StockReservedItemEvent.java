package dev.motta.stock_ms.event.produced;

import java.util.UUID;

public record StockReservedItemEvent(
        UUID productId,
        int quantity
) {
}
