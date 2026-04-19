CREATE TABLE IF NOT EXISTS products (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    description VARCHAR(500),
    price DECIMAL(10, 2) NOT NULL,
    stock_quantity INT NOT NULL,
    category VARCHAR(50),
    brand VARCHAR(50),
    sku VARCHAR(50) UNIQUE,
    image_url VARCHAR(255),
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT chk_price CHECK (price >= 0),
    CONSTRAINT chk_stock CHECK (stock_quantity >= 0)
);

CREATE INDEX idx_product_category ON products(category);
CREATE INDEX idx_product_brand ON products(brand);
CREATE INDEX idx_product_sku ON products(sku);
CREATE INDEX idx_product_is_active ON products(is_active);
CREATE INDEX idx_product_name ON products(name);

INSERT INTO products (
    name, description, price, stock_quantity,
    category, brand, sku, image_url,
    is_active, created_at, updated_at
)
VALUES
    ('Laptop', 'High-performance laptop with 16GB RAM and 512GB SSD', 999.99, 10, 'Electronics', 'TechBrand', 'PROD-001', 'https://example.com/laptop.jpg', TRUE, NOW(), NOW()),
    ('Smartphone', 'Latest smartphone with advanced camera features', 699.99, 5, 'Electronics', 'PhoneCorp', 'PROD-002', 'https://example.com/smartphone.jpg', TRUE, NOW(), NOW());
    ('Tablet', '10-inch tablet with stylus support', 399.99, 4, 'Electronics', 'TechBrand', 'PROD-003', 'https://example.com/tablet.jpg', true, NOW(), NOW()),
    ('Headphones', 'Wireless noise-canceling headphones', 199.99, 8, 'Electronics', 'AudioCo', 'PROD-004', 'https://example.com/headphones.jpg', true, NOW(), NOW()),
    ('Smartwatch', 'Fitness-focused smartwatch with heart rate monitor', 249.99, 5, 'Electronics', 'WearTech', 'PROD-005', 'https://example.com/smartwatch.jpg', true, NOW(), NOW());

