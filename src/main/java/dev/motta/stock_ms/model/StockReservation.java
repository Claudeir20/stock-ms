package dev.motta.stock_ms.model;


import dev.motta.stock_ms.enums.StockItemStatus;
import dev.motta.stock_ms.vo.StockQuantity;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Entity
@Table(name = "stock_reservations")
public class StockReservation {
    @Id
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "order_id", nullable = false, updatable = false)
    private UUID orderId;

    @Column(name = "product_id", nullable = false, updatable = false)
    private UUID productId;

    @Embedded
    @AttributeOverride(name = "value", column = @Column(name = "quantity", nullable = false))
    private StockQuantity quantity;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private StockItemStatus status;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "expires_at")
    private LocalDateTime expiresAt;

    @Column(name = "confirmed_at")
    private LocalDateTime confirmedAt;

    @Column(name = "released_at")
    private LocalDateTime releasedAt;

    protected StockReservation(){}

    private StockReservation(UUID id, UUID orderId, UUID productId, StockQuantity quantity, StockItemStatus status, LocalDateTime createdAt, LocalDateTime expiresAt, LocalDateTime confirmedAt, LocalDateTime releasedAt) {
        this.id = id;
        this.orderId = orderId;
        this.productId = productId;
        this.quantity = quantity;
        this.status = status;
        this.createdAt = createdAt;
        this.expiresAt = expiresAt;
        this.confirmedAt = confirmedAt;
        this.releasedAt = releasedAt;
    }


    public static StockReservation createFromOrderCreated(
            StockItem stockItem,
            UUID orderId,
            int quantity
    ){
        validateStockItem(stockItem);
        validateOrderId(orderId);

        StockQuantity stockQuantity = StockQuantity.of(quantity);
        stockItem.reserve(stockQuantity.getValue());

        return new StockReservation(
                UUID.randomUUID(),
                orderId,
                stockItem.getProductId(),
                stockQuantity,
                StockItemStatus.RESERVED,
                LocalDateTime.now(),
                null,
                null,
                null
        );
    }

    public void confirm(StockItem stockItem) {
        validateStockItem(stockItem);
        validateStockItemMatchesReservation(stockItem);
        validateStatus(StockItemStatus.RESERVED, "Only reserved stock can be confirmed");

        stockItem.commitReservation(quantity.getValue());
        status = StockItemStatus.COMMITTED;
        confirmedAt = LocalDateTime.now();
    }

    public void release(StockItem stockItem) {
        validateStockItem(stockItem);
        validateStockItemMatchesReservation(stockItem);
        validateStatus(StockItemStatus.RESERVED, "Only reserved stock can be released");

        stockItem.releaseReservation(quantity.getValue());
        status = StockItemStatus.RELEASED;
        releasedAt = LocalDateTime.now();
    }

    public void changeQuantity(StockItem stockItem, int newQuantity) {
        validateStockItem(stockItem);
        validateStockItemMatchesReservation(stockItem);
        validateStatus(StockItemStatus.RESERVED, "Only reserved stock can have its quantity changed");

        StockQuantity updatedQuantity = StockQuantity.of(newQuantity);
        int difference = updatedQuantity.getValue() - quantity.getValue();

        if (difference > 0) {
            stockItem.reserve(difference);
        }

        if (difference < 0) {
            stockItem.releaseReservation(Math.abs(difference));
        }

        quantity.changeTo(updatedQuantity.getValue());
    }

    private static void validateStockItem(StockItem stockItem) {
        if (stockItem == null) {
            throw new IllegalArgumentException("Stock item is required");
        }
    }

    private static void validateOrderId(UUID orderId) {
        if (orderId == null) {
            throw new IllegalArgumentException("Order id is required");
        }
    }

    private void validateStockItemMatchesReservation(StockItem stockItem) {
        if (!productId.equals(stockItem.getProductId())) {
            throw new IllegalArgumentException("Stock item product does not match reservation product");
        }
    }

    private void validateStatus(StockItemStatus expectedStatus, String message) {
        if (status != expectedStatus) {
            throw new IllegalStateException(message);
        }
    }
}
