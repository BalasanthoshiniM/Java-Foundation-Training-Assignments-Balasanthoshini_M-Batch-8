-- Day 5: Retail Inventory Management (3NF Schema, MySQL 8.0)

CREATE DATABASE IF NOT EXISTS retail_inventory;
USE retail_inventory;

-- 1. Categories table
CREATE TABLE categories (
    category_id   INT PRIMARY KEY AUTO_INCREMENT,
    category_name VARCHAR(50) NOT NULL UNIQUE
) ENGINE=InnoDB;

-- 2. Suppliers table
CREATE TABLE suppliers (
    supplier_id    INT PRIMARY KEY AUTO_INCREMENT,
    supplier_name  VARCHAR(100) NOT NULL,
    supplier_phone VARCHAR(15) NOT NULL UNIQUE
) ENGINE=InnoDB;

-- 3. Products table (depends on categories and suppliers)
CREATE TABLE products (
    sku             VARCHAR(20) PRIMARY KEY,
    product_name    VARCHAR(100) NOT NULL,
    category_id     INT NOT NULL,
    supplier_id     INT NOT NULL,
    reorder_level   INT NOT NULL DEFAULT 10,
    is_discontinued TINYINT(1) NOT NULL DEFAULT 0,
    CONSTRAINT fk_product_category
        FOREIGN KEY (category_id) REFERENCES categories(category_id)
        ON DELETE RESTRICT ON UPDATE CASCADE,
    CONSTRAINT fk_product_supplier
        FOREIGN KEY (supplier_id) REFERENCES suppliers(supplier_id)
        ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE=InnoDB;

-- 4. Inventory table (stock per product per warehouse)
CREATE TABLE inventory (
    inventory_id INT PRIMARY KEY AUTO_INCREMENT,
    sku          VARCHAR(20) NOT NULL,
    warehouse    VARCHAR(50) NOT NULL,
    quantity     INT NOT NULL DEFAULT 0,
    CONSTRAINT uq_sku_warehouse UNIQUE (sku, warehouse),
    CONSTRAINT chk_quantity_non_negative CHECK (quantity >= 0),
    CONSTRAINT fk_inventory_product
        FOREIGN KEY (sku) REFERENCES products(sku)
        ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE=InnoDB;

