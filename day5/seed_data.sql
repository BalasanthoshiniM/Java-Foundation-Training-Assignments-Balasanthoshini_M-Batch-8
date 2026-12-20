-- Day 5: Seed Data (10 rows per table)
USE retail_inventory;

-- 1. Categories (10 rows)
INSERT INTO categories (category_name) VALUES
('Beverages'),
('Dairy'),
('Bakery'),
('Snacks'),
('Grains'),
('Oils'),
('Spices'),
('Personal Care'),
('Cleaning'),
('Frozen');

-- 2. Suppliers (10 rows)
INSERT INTO suppliers (supplier_name, supplier_phone) VALUES
('FreshFarm Foods', '9876543210'),
('DailyDairy Co', '9876543211'),
('BakeHouse India', '9876543212'),
('CrunchyBites Ltd', '9876543213'),
('AgroGrains Pvt', '9876543214'),
('PureOil Mills', '9876543215'),
('SpiceRoute Traders', '9876543216'),
('CarePlus Goods', '9876543217'),
('SparkleClean Inc', '9876543218'),
('ArcticFrost Foods', '9876543219');

-- 3. Products (10 rows; SKU010 is marked discontinued for Task 4)
INSERT INTO products (sku, product_name, category_id, supplier_id, reorder_level, is_discontinued) VALUES
('SKU001', 'Green Tea 250g', 1, 1, 15, 0),
('SKU002', 'Whole Milk 1L', 2, 2, 25, 0),
('SKU003', 'Brown Bread', 3, 3, 20, 0),
('SKU004', 'Potato Chips 100g', 4, 4, 30, 0),
('SKU005', 'Basmati Rice 5kg', 5, 5, 10, 0),
('SKU006', 'Sunflower Oil 1L', 6, 6, 12, 0),
('SKU007', 'Turmeric Powder 200g', 7, 7, 15, 0),
('SKU008', 'Herbal Shampoo 200ml', 8, 8, 10, 0),
('SKU009', 'Dishwash Liquid 500ml', 9, 9, 12, 0),
('SKU010', 'Frozen Peas 500g', 10, 10, 10, 1);

-- 4. Inventory (10 rows)
INSERT INTO inventory (sku, warehouse, quantity) VALUES
('SKU001', 'Chennai-WH1', 40),
('SKU002', 'Chennai-WH1', 60),
('SKU003', 'Coimbatore-WH2', 35),
('SKU004', 'Chennai-WH1', 80),
('SKU005', 'Madurai-WH3', 25),
('SKU006', 'Madurai-WH3', 30),
('SKU007', 'Coimbatore-WH2', 45),
('SKU008', 'Chennai-WH1', 20),
('SKU009', 'Coimbatore-WH2', 50),
('SKU010', 'Chennai-WH1', 5);

