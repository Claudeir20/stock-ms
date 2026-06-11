package dev.motta.stock_ms.vo;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;

@Getter
@Embeddable
public class StockQuantity {

    @Column(name = "quantity", nullable = false)
    private int value;

    protected StockQuantity() {
    }

    private StockQuantity(int value) {
        validate(value);
        this.value = value;
    }

    public static StockQuantity of(int value) {
        return new StockQuantity(value);
    }

    public void changeTo(int value) {
        validate(value);
        this.value = value;
    }

    private static void validate(int value) {
        if (value <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }
    }
}
