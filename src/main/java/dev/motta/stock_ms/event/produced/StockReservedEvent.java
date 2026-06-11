package dev.motta.stock_ms.event.produced;

import dev.motta.stock_ms.model.StockReservation;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record StockReservedEvent(
        UUID eventId,
        UUID orderId,
        List<StockReservedItemEvent> items,
        LocalDateTime occurredAt
) {
    public static StockReservedEvent fromReservations(UUID orderId, List<StockReservation> reservations) {
        return new StockReservedEvent(
                UUID.randomUUID(),
                orderId,
                reservations.stream()
                        .map(reservation -> new StockReservedItemEvent(
                                reservation.getProductId(),
                                reservation.getQuantity().getValue()
                        ))
                        .toList(),
                LocalDateTime.now()
        );
    }
}
