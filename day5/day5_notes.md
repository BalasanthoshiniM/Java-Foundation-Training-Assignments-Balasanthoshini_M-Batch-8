# Day 5 - Retail Inventory Management (MySQL & 3NF)

## 1. Original Spreadsheet & Anomalies

Original single sheet columns:
`SKU, product_name, category, supplier_name, supplier_phone, warehouse, quantity, reorder_level`

### Anomalies in the Unnormalized Table
- **Insert Anomaly:** You cannot add a new supplier or category until at least one product uses it and has a warehouse/quantity row.
- **Update Anomaly:** If a supplier changes their phone number, you have to update it on every single row for that supplier. Missing one row causes conflicting phone numbers.
- **Delete Anomaly:** If you delete the last stock row for a discontinued product, you also accidentally lose the product's category and supplier details.

---

## 2. Normalization to 3NF

- **1NF (Atomic values, no repeating groups):** Every cell holds a single value, and each `(SKU, warehouse)` row is unique.
- **2NF (No partial dependencies):** `product_name`, `category`, `supplier_name`, `supplier_phone`, and `reorder_level` depend only on `SKU`, not on `warehouse`. Split them out into a `products` table, leaving `(sku, warehouse, quantity)` in `inventory`.
- **3NF (No transitive dependencies):** `category_name` depends on `category_id`, and `supplier_phone` depends on `supplier_name/supplier_id` — not directly on `SKU`. Split them into separate `categories` and `suppliers` tables.

Final 4 tables:
1. `categories(category_id PK, category_name UNIQUE)`
2. `suppliers(supplier_id PK, supplier_name, supplier_phone UNIQUE)`
3. `products(sku PK, product_name, category_id FK, supplier_id FK, reorder_level, is_discontinued)`
4. `inventory(inventory_id PK, sku FK, warehouse, quantity CHECK >= 0, UNIQUE(sku, warehouse))`

---

## 3. ER Diagram

```mermaid
erDiagram
    CATEGORIES {
        int category_id PK
        varchar category_name UK
    }
    SUPPLIERS {
        int supplier_id PK
        varchar supplier_name
        varchar supplier_phone UK
    }
    PRODUCTS {
        varchar sku PK
        varchar product_name
        int category_id FK
        int supplier_id FK
        int reorder_level
        tinyint is_discontinued
    }
    INVENTORY {
        int inventory_id PK
        varchar sku FK
        varchar warehouse
        int quantity
    }

    CATEGORIES ||--o{ PRODUCTS : classifies
    SUPPLIERS  ||--o{ PRODUCTS : supplies
    PRODUCTS   ||--o{ INVENTORY : stocked_in
```

---

## 4. MySQL System Databases

| System Database | Purpose |
|---|---|
| `information_schema` | Read-only metadata about databases, tables, columns, engines, constraints, and row counts |
| `mysql` | Internal MySQL system tables (users, passwords, roles, privileges) |
| `performance_schema` | Runtime performance metrics (queries, waits, locks, memory usage) |
| `sys` | Human-friendly views built on top of `performance_schema` for easier troubleshooting |

---

## 5. How to Run & Capture Evidence

Run these in **MySQL Workbench** (or MySQL CLI):
1. Run [schema.sql](schema.sql) — creates `retail_inventory` and all 4 InnoDB tables with constraints.
2. Run [seed_data.sql](seed_data.sql) — inserts 10 rows into each table.
3. Open [queries_and_errors.sql](queries_and_errors.sql) and run each section **one query at a time** to capture:
   - The **4 failing inserts** (ERROR `1062` duplicate key, `1452` missing parent FK, `3819` negative quantity CHECK, `1048` NULL in NOT NULL column).
   - `SELECT` before and after the `UPDATE` (supplier phone) and `DELETE` (discontinued `SKU010`).
   - `information_schema.tables` showing `categories`, `suppliers`, `products`, and `inventory` with engine `InnoDB` and row counts.

*(Note: `SHOW TABLES IN mysql LIMIT 5;` may be skipped in Workbench if your user lacks privilege on `mysql`; in CLI run `SHOW TABLES FROM mysql;`.)*

