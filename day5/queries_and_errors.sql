-- Day 5: Tasks 3, 4, and 5 (Run one block at a time to capture output/errors)
USE retail_inventory;

-- ============================================================
-- TASK 3: Four deliberately failing INSERT statements
-- ============================================================

-- 1. Duplicate primary key (ERROR 1062: Duplicate entry 'SKU001')
INSERT INTO products (sku, product_name, category_id, supplier_id)
VALUES ('SKU001', 'Duplicate Tea', 1, 1);

-- 2. Missing parent foreign key (ERROR 1452: Foreign key constraint fails)
INSERT INTO products (sku, product_name, category_id, supplier_id)
VALUES ('SKU999', 'Unknown Category Item', 999, 1);

-- 3. Negative quantity CHECK violation (ERROR 3819: Check constraint 'chk_quantity_non_negative' violated)
INSERT INTO inventory (sku, warehouse, quantity)
VALUES ('SKU001', 'Madurai-WH3', -5);

-- 4. NULL in a mandatory NOT NULL column (ERROR 1048: Column 'product_name' cannot be null)
INSERT INTO products (sku, product_name, category_id, supplier_id)
VALUES ('SKU011', NULL, 1, 1);


-- ============================================================
-- TASK 4: UPDATE and DELETE with WHERE (SELECT before & after)
-- ============================================================

-- Correct a supplier's phone number
SELECT * FROM suppliers WHERE supplier_id = 1;

UPDATE suppliers
SET supplier_phone = '9999988888'
WHERE supplier_id = 1;

SELECT * FROM suppliers WHERE supplier_id = 1;

-- Remove discontinued SKU (SKU010)
-- Because of ON DELETE RESTRICT, delete child inventory row first, then product row
SELECT * FROM inventory WHERE sku = 'SKU010';
SELECT * FROM products WHERE is_discontinued = 1;

DELETE FROM inventory WHERE sku = 'SKU010';
DELETE FROM products WHERE sku = 'SKU010' AND is_discontinued = 1;

SELECT * FROM inventory WHERE sku = 'SKU010';
SELECT * FROM products WHERE is_discontinued = 1;


-- ============================================================
-- TASK 5: Explore system databases & information_schema
-- ============================================================

SHOW DATABASES;

-- List tables in retail_inventory with storage engine and row count
SELECT table_name, engine, table_rows
FROM information_schema.tables
WHERE table_schema = 'retail_inventory'
ORDER BY table_name;

-- Quick checks on other system databases
SELECT table_name FROM information_schema.tables WHERE table_schema = 'mysql' LIMIT 5;
SELECT table_name FROM information_schema.tables WHERE table_schema = 'performance_schema' LIMIT 5;
SELECT table_name FROM information_schema.tables WHERE table_schema = 'sys' LIMIT 5;
