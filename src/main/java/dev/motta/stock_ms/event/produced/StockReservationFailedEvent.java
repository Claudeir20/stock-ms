package dev.motta.stock_ms.event.produced;

import dev.motta.stock_ms.event.consumed.OrderCreatedEvent;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record StockReservationFailedEvent(
        UUID eventId,
        UUID orderId,
        List<StockReservationFailedItemEvent> items,
        String reason,
        LocalDateTime occurredAt
) {
    public static StockReservationFailedEvent fromOrderCreated(OrderCreatedEvent event, String reason) {
        return new StockReservationFailedEvent(
                UUID.randomUUID(),
                event.orderId(),
                event.items()
                        .stream()
                        .map(item -> new StockReservationFailedItemEvent(
                                item.productId(),
                                item.quantity()
                        ))
                        .toList(),
                reason,
                LocalDateTime.now()
        );
    }
}
