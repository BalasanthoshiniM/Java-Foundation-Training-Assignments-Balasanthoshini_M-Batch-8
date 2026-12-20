# Day 1 — Retail Order Desk (Complexity & Rationale Note)

## Summary Table

| Task | Algorithm / Data Structure | Time Complexity | Space Complexity | Why Chosen |
|---|---|---|---|---|
| **1. Order Lookup** | Linear Search | O(n) | O(1) | Works on unsorted data; slow at scale (up to 50,000 checks) |
| **1. Order Lookup** | Binary Search | O(log n) | O(1) | Halves the search space each step; at most ~16 checks for 50,000 orders (requires ID-sorted data) |
| **2. Amount Ranking** | Selection Sort | O(n²) | O(1) | Simple in-place sort; good for learning & small arrays, poor for large lists |
| **2. Amount Ranking** | Merge Sort | O(n log n) | O(n) | Guaranteed O(n log n) even in worst case; stable for equal amounts |
| **2. Amount Ranking** | Built-in `Arrays.sort` (TimSort) | O(n log n) | O(n) | Production-ready hybrid sort; used `Double[]` + `Collections.reverseOrder()` |
| **3. Duplicate Check** | `HashMap<String, String>` | O(n) avg | O(n) | Key `customerId\|amount\|minute` allows O(1) avg lookup in a single pass |
| **4. Undo Edits** | Stack (`SimpleStack` / `ArrayDeque`) | O(1) push/pop | O(n) | LIFO matches "undo last edit" naturally |
| **4. Dispatch Line** | Queue (`SimpleQueue` / `ArrayDeque`) | O(1) enq/deq | O(n) | FIFO ensures earliest orders dispatch first; circular array avoids shifting |
| **5. Refund Change** | Greedy | O(k) | O(1) aux | Fastest for canonical currency sets (e.g., INR notes/coins) |
| **5. Refund Change** | Dynamic Programming | O(amount × k) | O(amount) | Always finds the true minimum even for non-canonical denominations |

*(Here `n` = number of orders, `k` = number of denominations.)*

---

## Task-by-Task Findings

### 1. Linear vs. Binary Search (50,000 orders)
- **First (`ORD00001`):** Linear = 0.02 us (1 check) | Binary = 0.83 us (15 checks)
- **Middle (`ORD25000`):** Linear = 216.39 us (25,000 checks) | Binary = 0.14 us (1 check)
- **Last (`ORD50000`):** Linear = 999.23 us (50,000 checks) | Binary = 0.21 us (16 checks)
- **Missing (`ORD99999`):** Linear = 926.29 us (50,000 checks) | Binary = 0.24 us (16 checks)
- **Takeaway:** Linear search only wins if the target happens to be at index 0. For realistic support lookups (random or missing IDs), binary search is thousands of times faster because `log₂(50,000) ≈ 16`.

### 2. Sorting by Amount Descending (10,000 orders)
**First 3 passes of Selection Sort** on `[450, 1200, 300, 890, 1500, 620]`:
- **Pass 1:** max is `1500` (index 4) → swap with index 0 → `[1500, 1200, 300, 890, 450, 620]`
- **Pass 2:** max is `1200` (index 1) → already in place → `[1500, 1200, 300, 890, 450, 620]`
- **Pass 3:** max is `890` (index 3) → swap with index 2 → `[1500, 1200, 890, 300, 450, 620]`

**Benchmark (10,000 records):**
- Selection Sort O(n²): **36.86 ms**
- Merge Sort O(n log n): **1.68 ms** (≈22× faster than Selection Sort)
- Built-in `Arrays.sort` on boxed `Double[]`: **5.95 ms** (slightly slower than primitive `double[]` Merge Sort here because of object boxing and comparator calls, though it scales reliably and requires less code).

### 3. Hash-Based Duplicate Detection
- Used a `HashMap` keyed by `customerId|amount|yyyy-MM-dd HH:mm` to map each signature to its first `orderId`.
- Scanned all **50,000 orders in 152.63 ms** and caught all **3 planted duplicate pairs** (`ORD01002`, `ORD05002`, `ORD12002`).
- **Time:** O(n) average | **Space:** O(n) to store seen keys.

### 4. Custom Stack & Queue vs. `ArrayDeque`
- Both `SimpleStack` (array top index) and `SimpleQueue` (circular array with `front`, `rear`, `size`) support **O(1)** core operations and match `ArrayDeque` output identically.
- **Why replace with `ArrayDeque`:** Our custom structures use a fixed capacity and throw an error when full; `ArrayDeque` resizes automatically, handles edge cases cleanly, and avoids reinventing standard collections.

### 5. Greedy vs. Dynamic Programming for Refunds
- **Standard set `{500, 200, 100, 50, 20, 10, 5, 2, 1}`, refund `788`:** Greedy picks `[500, 200, 50, 20, 10, 5, 2, 1]` (**8 notes/coins** — optimal).
- **Failing set `{1, 3, 4}`, refund `6`:**
  - Greedy picks `[4, 1, 1]` (**3 coins** — not optimal because it commits to `4` first).
  - Bottom-up DP checks all subproblems `0..6` and finds `[3, 3]` (**2 coins** — optimal).

