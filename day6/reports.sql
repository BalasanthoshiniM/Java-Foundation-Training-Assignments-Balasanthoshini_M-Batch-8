-- Day 6: Set 1 - Retail Sales Reporting (MySQL)

-- ============================================
-- 1. SCHEMA & SAMPLE DATA
-- ============================================

DROP TABLE IF EXISTS payments;
DROP TABLE IF EXISTS order_items;
DROP TABLE IF EXISTS orders;
DROP TABLE IF EXISTS products;
DROP TABLE IF EXISTS customers;

CREATE TABLE customers (
    customer_id INT PRIMARY KEY,
    name        VARCHAR(50),
    city        VARCHAR(50)
);

CREATE TABLE products (
    product_id INT PRIMARY KEY,
    name       VARCHAR(50),
    category   VARCHAR(50),
    price      DECIMAL(10, 2)
);

CREATE TABLE orders (
    order_id    INT PRIMARY KEY,
    customer_id INT,
    order_date  DATE,
    discount    DECIMAL(10, 2),
    FOREIGN KEY (customer_id) REFERENCES customers(customer_id)
);

CREATE TABLE order_items (
    item_id    INT PRIMARY KEY,
    order_id   INT,
    product_id INT,
    qty        INT,
    price      DECIMAL(10, 2),
    FOREIGN KEY (order_id) REFERENCES orders(order_id),
    FOREIGN KEY (product_id) REFERENCES products(product_id)
);

CREATE TABLE payments (
    payment_id   INT PRIMARY KEY,
    order_id     INT,
    payment_date DATE,
    amount       DECIMAL(10, 2),
    FOREIGN KEY (order_id) REFERENCES orders(order_id)
);

INSERT INTO customers VALUES
(1, 'Aarav', 'Delhi'),
(2, 'Diya',  'Mumbai'),
(3, 'Kabir', 'Delhi'),
(4, 'Meera', 'Pune');

INSERT INTO products VALUES
(1, 'Laptop',     'Electronics', 50000),
(2, 'Phone',      'Electronics', 20000),
(3, 'Headphones', 'Accessories', 2000),
(4, 'Mouse',      'Accessories', 1000),
(5, 'Chair',      'Furniture',   8000),
(6, 'Desk',       'Furniture',   12000);

INSERT INTO orders VALUES
(1, 1, '2026-01-10', 500),
(2, 1, '2026-01-15', NULL),
(3, 1, '2026-02-05', 1000),
(4, 1, '2026-02-20', NULL),
(5, 2, '2026-01-15', 200),
(6, 2, '2026-02-10', 300),
(7, 3, '2026-02-12', NULL);

INSERT INTO order_items VALUES
(1, 1, 1, 1, 50000),
(2, 2, 2, 1, 20000),
(3, 3, 6, 1, 12000),
(4, 4, 3, 2, 2000),
(5, 5, 2, 1, 20000),
(6, 5, 4, 2, 1000),
(7, 6, 5, 1, 8000),
(8, 7, 4, 1, 1000);

INSERT INTO payments VALUES
(1, 1, '2026-01-10', 49500),
(2, 2, '2026-01-15', 20000),
(3, 3, '2026-02-05', 11000),
(4, 4, '2026-02-20', 4000),
(5, 5, '2026-01-15', 21800),
(6, 6, '2026-02-10', 7700);
-- Note: Order 7 has no payment.

-- ============================================
-- 2. EIGHT REPORTING QUERIES
-- ============================================

-- Q1: Top 5 products by revenue (uses UPPER, CONCAT, ROUND)
SELECT UPPER(p.name) AS product_name,
       CONCAT('Rs. ', ROUND(SUM(oi.qty * oi.price), 2)) AS total_revenue
FROM products p
JOIN order_items oi ON p.product_id = oi.product_id
GROUP BY p.product_id, p.name
ORDER BY SUM(oi.qty * oi.price) DESC
LIMIT 5;

-- Q2: Month-wise sales (uses DATE_FORMAT, ROUND)
SELECT DATE_FORMAT(o.order_date, '%Y-%m') AS month,
       ROUND(SUM(oi.qty * oi.price), 2) AS monthly_sales
FROM orders o
JOIN order_items oi ON o.order_id = oi.order_id
GROUP BY DATE_FORMAT(o.order_date, '%Y-%m')
ORDER BY month;

-- Q3: Customers with more than 3 orders (uses HAVING, UPPER, CONCAT)
SELECT UPPER(c.name) AS customer_name,
       CONCAT(COUNT(o.order_id), ' orders') AS order_count
FROM customers c
JOIN orders o ON c.customer_id = o.customer_id
GROUP BY c.customer_id, c.name
HAVING COUNT(o.order_id) > 3;

-- Q4: Average basket value per city (uses ROUND)
SELECT t.city,
       ROUND(AVG(t.basket_value), 2) AS avg_basket_value
FROM (
    SELECT c.city,
           o.order_id,
           SUM(oi.qty * oi.price) AS basket_value
    FROM customers c
    JOIN orders o ON c.customer_id = o.customer_id
    JOIN order_items oi ON o.order_id = oi.order_id
    GROUP BY c.city, o.order_id
) t
GROUP BY t.city
ORDER BY avg_basket_value DESC;

-- Q5: Orders without payment (uses LEFT JOIN, DATEDIFF)
SELECT o.order_id,
       c.name AS customer_name,
       o.order_date,
       DATEDIFF('2026-02-28', o.order_date) AS days_pending
FROM orders o
JOIN customers c ON o.customer_id = c.customer_id
LEFT JOIN payments p ON o.order_id = p.order_id
WHERE p.payment_id IS NULL;

-- Q6: Customers with no orders (uses LEFT JOIN)
SELECT c.customer_id,
       CONCAT(UPPER(c.name), ' (', c.city, ')') AS customer_info
FROM customers c
LEFT JOIN orders o ON c.customer_id = o.customer_id
WHERE o.order_id IS NULL;

-- Q7: Product-category revenue share (uses ROUND, CONCAT)
SELECT p.category,
       ROUND(SUM(oi.qty * oi.price), 2) AS category_revenue,
       CONCAT(
           ROUND(
               SUM(oi.qty * oi.price) * 100.0 /
               (SELECT SUM(qty * price) FROM order_items),
               2
           ),
           '%'
       ) AS revenue_share
FROM products p
JOIN order_items oi ON p.product_id = oi.product_id
GROUP BY p.category
ORDER BY category_revenue DESC;

-- Q8: Day with the highest sales (uses DATE_FORMAT, ROUND)
SELECT DATE_FORMAT(o.order_date, '%d %b %Y') AS best_day,
       ROUND(SUM(oi.qty * oi.price), 2) AS total_sales
FROM orders o
JOIN order_items oi ON o.order_id = oi.order_id
GROUP BY o.order_date
ORDER BY total_sales DESC
LIMIT 1;

-- ============================================
-- 3. NULL BEHAVIOUR DEMONSTRATION
-- ============================================
-- orders.discount values: 500, NULL, 1000, NULL, 200, 300, NULL
SELECT COUNT(*)                AS count_all_rows,
       COUNT(discount)         AS count_non_null_discounts,
       SUM(discount)           AS sum_discounts,
       ROUND(AVG(discount), 2) AS avg_discount
FROM orders;
