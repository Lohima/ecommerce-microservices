CREATE TABLE orders (
    order_id BIGSERIAL PRIMARY KEY,
    user_id BIGINT,
    product_id BIGINT,
    product_name VARCHAR(255),
    quantity INT,
    price DOUBLE PRECISION,
    total_amount DOUBLE PRECISION,
    status VARCHAR(50),
    order_date TIMESTAMP
);

CREATE INDEX idx_orders_user_id ON orders(user_id);
CREATE INDEX idx_user_date ON orders(user_id, order_date DESC);