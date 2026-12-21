# Day 6 – Set 1: Retail Sales Reporting (Expected Output)

Source SQL: [reports.sql](file:///c:/Users/23cse/OneDrive/Desktop/Assignments/day6/reports.sql)

---

## 1. Expected Results for the Eight Queries

### Q1: Top 5 Products by Revenue
| product_name | total_revenue |
| :--- | :--- |
| LAPTOP | Rs. 50000.00 |
| PHONE | Rs. 40000.00 |
| DESK | Rs. 12000.00 |
| CHAIR | Rs. 8000.00 |
| HEADPHONES | Rs. 4000.00 |

*(Mouse at Rs. 3000.00 is 6th, so excluded by `LIMIT 5`.)*

---

### Q2: Month-wise Sales
| month | monthly_sales |
| :--- | :--- |
| 2026-01 | 92000.00 |
| 2026-02 | 25000.00 |

---

### Q3: Customers with More Than 3 Orders
| customer_name | order_count |
| :--- | :--- |
| AARAV | 4 orders |

---

### Q4: Average Basket Value per City
| city | avg_basket_value |
| :--- | :--- |
| Delhi | 17400.00 |
| Mumbai | 15000.00 |

*(Delhi: 5 orders totaling 87000 → 17400.00; Mumbai: 2 orders totaling 30000 → 15000.00.)*

---

### Q5: Orders Without Payment (`LEFT JOIN`)
| order_id | customer_name | order_date | days_pending |
| :--- | :--- | :--- | :--- |
| 7 | Kabir | 2026-02-12 | 16 |

---

### Q6: Customers with No Orders
| customer_id | customer_info |
| :--- | :--- |
| 4 | MEERA (Pune) |

---

### Q7: Product-Category Revenue Share
| category | category_revenue | revenue_share |
| :--- | :--- | :--- |
| Electronics | 90000.00 | 76.92% |
| Furniture | 20000.00 | 17.09% |
| Accessories | 7000.00 | 5.98% |

*(Total revenue = 117000.00.)*

---

### Q8: Day with the Highest Sales
| best_day | total_sales |
| :--- | :--- |
| 10 Jan 2026 | 50000.00 |

---

## 2. String, Date & Math Functions Used
- `UPPER()` — capitalizes product and customer names (Q1, Q3, Q6).
- `CONCAT()` — formats currency, order counts, labels, and percentages (Q1, Q3, Q6, Q7).
- `DATEDIFF()` — calculates days pending since the order date (Q5).
- `DATE_FORMAT()` — formats order dates as `YYYY-MM` and `DD Mon YYYY` (Q2, Q8).
- `ROUND()` — rounds currency, averages, and percentages to 2 decimal places (Q1, Q2, Q4, Q7, Q8, NULL demo).

---

## 3. NULL Behaviour in Aggregate Functions

Values in `orders.discount`: `500, NULL, 1000, NULL, 200, 300, NULL`

| count_all_rows | count_non_null_discounts | sum_discounts | avg_discount |
| :--- | :--- | :--- | :--- |
| 7 | 4 | 2000.00 | 500.00 |

- **`COUNT(*)`** returns **7** because it counts every row, including rows where `discount` is `NULL`.
- **`COUNT(discount)`** returns **4** because it ignores `NULL` values.
- **`SUM(discount)`** returns **2000.00** because it ignores `NULL` values (`500 + 1000 + 200 + 300`).
- **`AVG(discount)`** returns **500.00** because it divides the sum by the count of non-NULL rows (`2000 / 4`), not by 7.

---

## 4. `WHERE` vs `HAVING` (Using Q3)

In **Q3 (Customers with more than 3 orders)**:
```sql
SELECT UPPER(c.name) AS customer_name,
       CONCAT(COUNT(o.order_id), ' orders') AS order_count
FROM customers c
JOIN orders o ON c.customer_id = o.customer_id
GROUP BY c.customer_id, c.name
HAVING COUNT(o.order_id) > 3;
```

- **`WHERE`** filters **individual rows before** `GROUP BY` runs, so it **cannot** use aggregate functions like `COUNT(o.order_id) > 3`.
- **`HAVING`** filters **grouped results after** `GROUP BY` runs, which is why it is used here to keep only customers whose total order count is greater than 3.
