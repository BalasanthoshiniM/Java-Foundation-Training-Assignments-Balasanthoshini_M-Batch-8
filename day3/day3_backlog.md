# Day 3 - Online Grocery Delivery Application (Scrum Backlog)

## 1. Product Vision Statement
For busy households who want fresh groceries without visiting the store, our **Online Grocery Delivery App** is a simple mobile and web app that lets customers browse products, check out quickly, and track deliveries in real time. Unlike generic delivery apps, it connects directly to our regional supermarket inventory so orders are fresh, accurate, and delivered on time.

### Scrum Roles & One Anti-Pattern Each

| Role | Responsibility | Anti-Pattern |
|---|---|---|
| **Product Owner (PO)** | Owns the product backlog, prioritizes stories, and defines business value | **Absent or Indecisive PO:** Changes priorities mid-sprint or isn't available to answer team questions |
| **Scrum Master (SM)** | Facilitates Scrum events, removes blockers, and coaches the team | **Team Police / Micro-manager:** Assigns tasks to individuals instead of letting the team self-organize |
| **Developers** | Build, test, and deliver a working increment every sprint | **Working in Silos:** One person only codes and refuses to test/help, leaving unfinished stories at sprint end |

---

## 2. Epics & User Stories (3 Epics, 12 Stories)

### Epic 1: Browse and Search
- **US-01:** As a shopper, I want to search groceries by product name, so that I can find items quickly.
- **US-02:** As a shopper, I want to filter products by category (fruits, dairy, bakery), so that I can browse only what I need.
- **US-03:** As a shopper, I want to view product details (price, weight, expiry/stock status), so that I know what I am buying.
- **US-04:** As a shopper, I want to see out-of-stock items clearly marked, so that I don't waste time trying to order them.

### Epic 2: Cart and Checkout
- **US-05:** As a shopper, I want to add and remove items in my cart, so that I can control what I order.
- **US-06:** As a shopper, I want to update item quantities in my cart, so that I can buy the exact amount I need.
- **US-07:** As a shopper, I want to apply a promo code at checkout, so that I can get eligible discounts.
- **US-08:** As a shopper, I want to pay using UPI, card, or cash on delivery, so that I can check out with my preferred option.

### Epic 3: Delivery Tracking
- **US-09:** As a shopper, I want to choose a delivery time slot during checkout, so that groceries arrive when I am home.
- **US-10:** As a shopper, I want to see my order status (Placed, Packed, Out for Delivery, Delivered), so that I know its progress.
- **US-11:** As a shopper, I want to receive a notification when my order is out for delivery, so that I am ready to receive it.
- **US-12:** As a delivery agent, I want to mark an order as delivered with a photo or OTP, so that delivery is confirmed accurately.

---

## 3. INVEST Checklist & Rewritten Stories

*Legend: I = Independent, N = Negotiable, V = Valuable, E = Estimable, S = Small, T = Testable*

| ID | I | N | V | E | S | T | Status |
|---|---|---|---|---|---|---|---|
| US-01 | Yes | Yes | Yes | Yes | Yes | Yes | Pass |
| US-02 | Yes | Yes | Yes | Yes | Yes | Yes | Pass |
| US-03 | Yes | Yes | Yes | Yes | Yes | Yes | Pass |
| US-04 | Yes | Yes | Yes | Yes | Yes | Yes | Pass |
| US-05 | Yes | Yes | Yes | Yes | Yes | Yes | Pass |
| US-06 | Yes | Yes | Yes | Yes | Yes | Yes | Pass |
| US-07 | Yes | Yes | Yes | Yes | Yes | Yes | Pass |
| **US-08** | Yes | Yes | Yes | No | **No** | Yes | **Fail (too big — 3 payment methods)** |
| US-09 | Yes | Yes | Yes | Yes | Yes | Yes | Pass |
| US-10 | Yes | Yes | Yes | Yes | Yes | Yes | Pass |
| **US-11** | Yes | Yes | Yes | **No** | Yes | **No** | **Fail (unclear channel/trigger)** |
| US-12 | Yes | Yes | Yes | Yes | Yes | Yes | Pass |

### Two Rewritten Stories
1. **US-08 (Original):** *"As a shopper, I want to pay using UPI, card, or cash on delivery, so that I can check out with my preferred option."* — Failed **Small** and **Estimable** because integrating 3 payment methods is too big for one story.
   - **US-08 (Rewritten):** *"As a shopper, I want to pay using Cash on Delivery at checkout, so that I can place an order immediately."* *(Card and UPI can be separate follow-up stories.)*
2. **US-11 (Original):** *"As a shopper, I want to receive a notification when my order is out for delivery, so that I am ready to receive it."* — Failed **Estimable** and **Testable** because the notification channel (SMS, email, push) wasn't specified.
   - **US-11 (Rewritten):** *"As a shopper, I want to receive an SMS alert within 1 minute of my order being marked 'Out for Delivery', so that I am ready to receive it."*

---

## 4. Acceptance Criteria (Given / When / Then)

1. **US-01 (Search product by name):**
   - **Given** I am on the home screen and `"Whole Milk"` is in stock,
   - **When** I type `"milk"` in the search bar and press Search,
   - **Then** all matching milk products appear with their price and stock status.

2. **US-05 (Add item to cart):**
   - **Given** I am viewing `"Apples (1 kg)"` which is in stock,
   - **When** I tap **Add to Cart**,
   - **Then** the item is added and the cart count increases by 1.

3. **US-07 (Promo code — NEGATIVE SCENARIO):**
   - **Given** I am on the checkout page with items worth ₹500,
   - **When** I enter an expired or invalid promo code `"SAVE999"` and click **Apply**,
   - **Then** the app shows `"Invalid or expired promo code"` and the total remains ₹500.

4. **US-08 (Cash on Delivery checkout):**
   - **Given** I have at least one item in my cart and a valid delivery address,
   - **When** I select **Cash on Delivery** and tap **Place Order**,
   - **Then** the order is saved with status `"Placed"` and an order confirmation ID is displayed.

5. **US-10 (Order status tracking):**
   - **Given** I have an active order with ID `ORD-101`,
   - **When** I open **My Orders** and tap `ORD-101`,
   - **Then** I see its current status step highlighted (`Placed`, `Packed`, `Out for Delivery`, or `Delivered`).

---

## 5. Backlog Table (MoSCoW Priority & Fibonacci Story Points)

| ID | Epic | Story Summary | MoSCoW | Story Points |
|---|---|---|---|---|
| US-01 | Browse & Search | Search groceries by product name | **Must** | **2** *(Reference)* |
| US-02 | Browse & Search | Filter products by category | Must | 2 |
| US-03 | Browse & Search | View product details (price, weight, stock) | Must | 2 |
| US-04 | Browse & Search | Mark out-of-stock items clearly | Should | 1 |
| US-05 | Cart & Checkout | Add and remove items in cart | Must | 3 |
| US-06 | Cart & Checkout | Update item quantities in cart | Must | 2 |
| US-07 | Cart & Checkout | Apply promo code at checkout | Could | 3 |
| US-08 | Cart & Checkout | Pay using Cash on Delivery (rewritten) | Must | 3 |
| US-09 | Delivery Tracking | Choose a delivery time slot | Must | 5 |
| US-10 | Delivery Tracking | View live order status steps | Must | 3 |
| US-11 | Delivery Tracking | SMS alert when out for delivery (rewritten) | Should | 3 |
| US-12 | Delivery Tracking | Delivery agent confirms delivery (OTP/photo) | Could | 5 |

**Total Estimate:** 34 story points

### Reference Story Justification (Planning Poker)
- We chose **US-01 (Search groceries by product name) = 2 points** as our **reference story**.
- It is small, well-understood, touches both UI and backend lookup once, and has zero external dependencies (unlike SMS or OTP).
- During Planning Poker, the team compares every other story against US-01:
  - Simpler UI badge (**US-04**) = **1 point**
  - Similar size (**US-02, US-03, US-06**) = **2 points**
  - Slightly more logic/validation (**US-05, US-07, US-08, US-10, US-11**) = **3 points**
  - Extra integration or rules (**US-09, US-12**) = **5 points**

---

## 6. Definition of Ready (DoR) & Definition of Done (DoD)

### Definition of Ready (before a story enters a Sprint)
- Story is written in *"As a / I want / so that"* format.
- Passes the INVEST checklist (small enough to finish in one sprint).
- Acceptance criteria (Given / When / Then) are clear and agreed by PO.
- Estimated with Fibonacci story points by the team.
- Any external dependencies or blockers are identified.

### Definition of Done (before a story is moved to Done)
- Code is written, peer-reviewed, and merged into the main branch.
- All acceptance criteria pass manual or automated tests.
- No critical or high-severity bugs remain open.
- Works properly on both mobile and web layouts (where applicable).
- PO has reviewed and accepted the story during Sprint Review.

