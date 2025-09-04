CREATE TABLE tb_products
(
    id             UUID NOT NULL,
    name           VARCHAR(255),
    image_url      VARCHAR(255),
    sku            VARCHAR(255),
    description    VARCHAR(255),
    price          DECIMAL,
    stock_quantity INTEGER,
    created_at     TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at     TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT pk_tb_products PRIMARY KEY (id)
);