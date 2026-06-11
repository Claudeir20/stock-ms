package dev.motta.stock_ms.event.produced;

import java.util.UUID;

public record StockReservationFailedItemEvent(
        UUID productId,
        int quantity
) {
}
