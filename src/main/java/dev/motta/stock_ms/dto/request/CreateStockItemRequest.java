package dev.motta.stock_ms.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.util.UUID;

public record CreateStockItemRequest(
        @NotNull(message = "Product id is required")
        UUID productId,

        @PositiveOrZero(message = "Quantity cannot be negative")
        int quantity
) {
}
