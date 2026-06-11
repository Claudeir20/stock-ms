package dev.motta.stock_ms.model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Entity
@Table(name = "stock_items")
public class StockItem {

    @Id
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "product_id", nullable = false, updatable = false)
    private UUID productId;

    @Column(name = "available_quantity", nullable = false)
    private int availableQuantity;

    @Column(name = "reserved_quantity", nullable = false)
    private int reservedQuantity;

    @Column(name = "is_active", nullable = false)
    private boolean isActive;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;


    protected StockItem(){
    }

    private StockItem(UUID id, UUID productId, int availableQuantity, int reservedQuantity, boolean isActive, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.productId = productId;
        this.availableQuantity = availableQuantity;
        this.reservedQuantity = reservedQuantity;
        this.isActive = isActive;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }



    public static StockItem createFromProductCreated(
            UUID productId,
            int quantity
    ) {
        if (productId == null) {
            throw new IllegalArgumentException("Product id is required");
        }

        validateInitialQuantity(quantity);

        return new StockItem(
                UUID.randomUUID(),
                productId,
                quantity,
                0,
                true,
                LocalDateTime.now(),
                null
        );
    }

    public void addAvailableQuantity(int quantity) {
        validatePositiveQuantity(quantity);
        availableQuantity += quantity;
    }

    public void reserve(int quantity) {
        validatePositiveQuantity(quantity);

        if (quantity > availableQuantity) {
            throw new IllegalArgumentException("Reserved quantity cannot be greater than available quantity");
        }

        availableQuantity -= quantity;
        reservedQuantity += quantity;
    }

    public void releaseReservation(int quantity) {
        validatePositiveQuantity(quantity);

        if (quantity > reservedQuantity) {
            throw new IllegalArgumentException("Released quantity cannot be greater than reserved quantity");
        }

        reservedQuantity -= quantity;
        availableQuantity += quantity;
    }

    public void commitReservation(int quantity) {
        validatePositiveQuantity(quantity);

        if (quantity > reservedQuantity) {
            throw new IllegalArgumentException("Committed quantity cannot be greater than reserved quantity");
        }

        reservedQuantity -= quantity;
    }

    private void validatePositiveQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }
    }

    private static void validateInitialQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Available quantity cannot be negative");
        }
    }
}
