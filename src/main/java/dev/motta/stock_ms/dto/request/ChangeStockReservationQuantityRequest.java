package dev.motta.stock_ms.dto.request;

import jakarta.validation.constraints.Positive;

public record ChangeStockReservationQuantityRequest(
        @Positive(message = "Quantity must be greater than zero")
        int quantity
) {
}
