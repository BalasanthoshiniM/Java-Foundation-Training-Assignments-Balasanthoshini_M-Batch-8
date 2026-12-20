# Day 2 - E-Commerce Catalogue and Traffic Analysis

## Decision Table

| Problem | Data Structure / Pattern | Time | Reason |
|---|---|---|---|
| 1. Category browsing & search | Binary Search Tree (BST) | O(log n) avg | Keeps categories ordered so search is fast and inorder prints them alphabetically |
| 2. Instant SKU look-up | Hash Table with Chaining / `HashMap` | O(1) avg | Jumps directly to a bucket using the key hash; chaining handles collisions |
| 3. Service deployment order & cycle check | Directed Graph + BFS (Kahn's Topological Sort) | O(V + E) | Naturally models dependencies (`A -> B`); if fewer than V nodes are visited, there is a cycle |
| 4. Busiest 3-hour traffic window | Sliding Window (size = 180 min) | O(n) | Updates the window sum in O(1) per minute instead of re-adding all 180 values each time |
| 5. Order pairs matching gift card | Two Pointers | O(n) | On a sorted array, moving `left` or `right` inward avoids the O(n²) nested loop |

---

## Key Observations

- **Task 1 (BST):** Inserted 15 categories. `inorder` outputs them sorted alphabetically (`Automotive` to `Watches`), `preorder` shows root-first order, and `postorder` shows children before parent. Search found `Books` (`true`) and missed `Furniture` (`false`).
- **Task 2 (Hash Table vs `HashMap`):**
  - On the 5-bucket demo table, `SKU10` and `SKU15` both hashed to Bucket 0, demonstrating a collision handled by chaining.
  - On 100,000 SKUs looking up `SKU99999`: Custom chaining took `52,900 ns` while built-in `HashMap` took `18,100 ns`. `HashMap` is faster and automatically resizes when load grows.
- **Task 3 (Graph):** Valid deployment order found: `inventory -> auth -> pricing -> cart -> payment -> shipping`. After adding `cart -> inventory`, Kahn's algorithm returned fewer than 6 services, detecting the circular dependency.
- **Task 4 (Sliding Window):** Across 1,440 minutes (24 hours), the busiest continuous 3-hour window was `18:00` to `20:59` with `35,254` total requests.
- **Task 5 (Two Pointers):** For `[100, 200, 300, 400, 500, 600, 700, 800, 900]` and gift card `1000`, found all 4 pairs in one pass: `(100, 900)`, `(200, 800)`, `(300, 700)`, `(400, 600)`.

