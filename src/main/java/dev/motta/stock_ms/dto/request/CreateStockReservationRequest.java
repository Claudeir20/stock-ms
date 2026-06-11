package dev.motta.stock_ms.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.UUID;

public record CreateStockReservationRequest(
        @NotNull(message = "Order id is required")
        UUID orderId,

        @NotNull(message = "Product id is required")
        UUID productId,

        @Positive(message = "Quantity must be greater than zero")
        int quantity
) {
}
