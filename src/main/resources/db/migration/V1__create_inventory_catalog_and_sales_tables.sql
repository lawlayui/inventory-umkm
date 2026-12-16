CREATE TABLE items (
    id VARCHAR(255) PRIMARY KEY,
    sku VARCHAR(64) NOT NULL UNIQUE,
    name VARCHAR(150) NOT NULL,
    unit VARCHAR(32) NOT NULL,
    reorder_point NUMERIC(15, 3) NOT NULL DEFAULT 0 CHECK (reorder_point >= 0),
    current_stock NUMERIC(15, 3) NOT NULL DEFAULT 0,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE stock_movements (
    id VARCHAR(255) PRIMARY KEY,
    item_id VARCHAR(255) NOT NULL REFERENCES items(id),
    type VARCHAR(20) NOT NULL CHECK (type IN ('IN', 'OUT', 'ADJUSTMENT')),
    quantity_delta NUMERIC(15, 3) NOT NULL,
    reference_type VARCHAR(40) NOT NULL,
    reference_id VARCHAR(255) NOT NULL,
    note TEXT,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE sellable_products (
    id VARCHAR(255) PRIMARY KEY,
    sku VARCHAR(64) NOT NULL UNIQUE,
    name VARCHAR(150) NOT NULL,
    price NUMERIC(15, 2) NOT NULL CHECK (price >= 0),
    fulfillment_type VARCHAR(20) NOT NULL CHECK (fulfillment_type IN ('DIRECT_ITEM', 'RECIPE')),
    direct_item_id VARCHAR(255) REFERENCES items(id),
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    CONSTRAINT chk_sellable_product_fulfillment CHECK (
        (fulfillment_type = 'DIRECT_ITEM' AND direct_item_id IS NOT NULL)
        OR (fulfillment_type = 'RECIPE' AND direct_item_id IS NULL)
    )
);

CREATE TABLE recipe_items (
    id VARCHAR(255) PRIMARY KEY,
    product_id VARCHAR(255) NOT NULL REFERENCES sellable_products(id),
    item_id VARCHAR(255) NOT NULL REFERENCES items(id),
    quantity_per_unit NUMERIC(15, 3) NOT NULL CHECK (quantity_per_unit > 0),
    UNIQUE (product_id, item_id)
);

CREATE TABLE sales_orders (
    id VARCHAR(255) PRIMARY KEY,
    order_number VARCHAR(64) NOT NULL UNIQUE,
    status VARCHAR(20) NOT NULL CHECK (status IN ('COMPLETED', 'CANCELLED')),
    total_amount NUMERIC(15, 2) NOT NULL CHECK (total_amount >= 0),
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE sales_order_items (
    id VARCHAR(255) PRIMARY KEY,
    order_id VARCHAR(255) NOT NULL REFERENCES sales_orders(id),
    product_id VARCHAR(255) NOT NULL REFERENCES sellable_products(id),
    quantity NUMERIC(15, 3) NOT NULL CHECK (quantity > 0),
    unit_price NUMERIC(15, 2) NOT NULL CHECK (unit_price >= 0)
);

CREATE INDEX idx_stock_movements_item_created ON stock_movements(item_id, created_at DESC);
CREATE INDEX idx_stock_movements_reference ON stock_movements(reference_type, reference_id);
CREATE INDEX idx_recipe_items_product ON recipe_items(product_id);
CREATE INDEX idx_sales_order_items_order ON sales_order_items(order_id);