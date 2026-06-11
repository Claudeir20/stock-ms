CREATE TABLE stock_items (
    id UUID PRIMARY KEY,
    product_id UUID NOT NULL UNIQUE,
    available_quantity INTEGER NOT NULL CHECK (available_quantity >= 0),
    reserved_quantity INTEGER NOT NULL CHECK (reserved_quantity >= 0),
    is_active BOOLEAN NOT NULL,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP
);

CREATE TABLE stock_reservations (
    id UUID PRIMARY KEY,
    order_id UUID NOT NULL,
    product_id UUID NOT NULL,
    quantity INTEGER NOT NULL CHECK (quantity > 0),
    status VARCHAR(30) NOT NULL,
    created_at TIMESTAMP NOT NULL,
    expires_at TIMESTAMP,
    confirmed_at TIMESTAMP,
    released_at TIMESTAMP,
    CONSTRAINT uk_stock_reservations_order_product UNIQUE (order_id, product_id)
);

CREATE INDEX idx_stock_reservations_order_id
    ON stock_reservations (order_id);

CREATE INDEX idx_stock_reservations_order_status
    ON stock_reservations (order_id, status);
