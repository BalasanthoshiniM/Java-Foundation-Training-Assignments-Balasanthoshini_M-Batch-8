# Day 4 - Digital Wallet Application (Mid-Sprint Change)

## 1. Velocity, Sprint Backlog & Sprint Goal

- **Team:** 5 developers, 10-day sprint
- **Previous velocities:** 21, 24, 23 story points
- **Average velocity:** `(21 + 24 + 23) / 3 = 22.67` (~23 points)
- **Committed Sprint Capacity:** **22 story points** (slightly conservative to leave room for unknowns)

### Initial Sprint Backlog (22 points)

| ID | Story | Priority | Points | Status (Day 0) |
|---|---|---|---|---|
| DW-01 | As a user, I want to add money to my wallet via UPI, so that I have balance to spend | Must | 5 | To Do |
| DW-02 | As a user, I want to send money to another wallet user, so that I can pay friends quickly | Must | 5 | To Do |
| DW-03 | As a user, I want to view my transaction history, so that I can track my spending | Must | 3 | To Do |
| DW-04 | As a user, I want PIN verification before every payment, so that my wallet stays secure | Must | 2 | To Do |
| DW-05 | As a user, I want a low-balance alert below ₹500, so that I can top up in time | Should | 2 | To Do |
| DW-06 | As a user, I want to export a monthly PDF statement, so that I can keep records | Could | 5 | To Do |
| **Total** | | | **22** | |

### Sprint Goal (Measurable)
> Enable users to securely **add money (UPI), send money, verify payments with a PIN, and view transaction history** — achieving **100% pass rate on all core payment test cases** and **zero critical bugs** by the end of Day 10.

---

## 2. Task Breakdown & Sprint Board (3 Selected Stories)

### Task Breakdown with Hour Estimates

| Story | Task ID | Task | Est. Hours | Owner | Status (Day 3) |
|---|---|---|---|---|---|
| **DW-01** (Add money via UPI, 5 pts) | T-1.1 | Design UPI payment request API | 4 h | Arun | Done |
| | T-1.2 | Integrate sandbox UPI gateway callback | 6 h | Arun | In Progress |
| | T-1.3 | Build "Add Money" UI screen | 4 h | Priya | Done |
| | T-1.4 | Write unit & edge-case tests | 3 h | Karthik | To Do |
| **DW-02** (Send money, 5 pts) | T-2.1 | Create wallet-to-wallet transfer logic | 5 h | Meera | Done |
| | T-2.2 | Add balance check & atomic update | 4 h | Meera | In Progress |
| | T-2.3 | Build "Send Money" form UI | 4 h | Divya | To Do |
| | T-2.4 | Test insufficient-balance & retry cases | 3 h | Karthik | To Do |
| **DW-04** (PIN verification, 2 pts) | T-4.1 | Hash & store 4-digit wallet PIN | 3 h | Karthik | Done |
| | T-4.2 | Add PIN prompt modal before payment | 3 h | Priya | In Progress |
| | T-4.3 | Lock account after 3 wrong PIN tries | 2 h | Karthik | To Do |

### Simple Sprint Board Snapshot (Day 3)

| To Do | In Progress | Done |
|---|---|---|
| T-1.4 Unit tests (3h) | T-1.2 UPI callback (6h) | T-1.1 UPI API design (4h) |
| T-2.3 Send Money UI (4h) | T-2.2 Atomic transfer (4h) | T-1.3 Add Money UI (4h) |
| T-2.4 Transfer tests (3h) | T-4.2 PIN modal (3h) | T-2.1 Transfer logic (5h) |
| T-4.3 PIN lock rule (2h) | | T-4.1 PIN hashing (3h) |

---

## 3. Daily Stand-Up (Day 3) & Impediment Log

### Stand-Up Updates (Day 3)

| Developer | Yesterday | Today | Impediment |
|---|---|---|---|
| **Arun** | Finished UPI API design (`T-1.1`) | Working on UPI callback (`T-1.2`) | Sandbox UPI webhook keeps timing out since morning |
| **Priya** | Completed Add Money UI (`T-1.3`) | Building PIN prompt modal (`T-4.2`) | Waiting on Meera for the exact error-message format |
| **Karthik** | Finished PIN hashing (`T-4.1`) | Starting lock-after-3-tries rule (`T-4.3`) | No blocker |

### Impediment Log

| ID | Raised On | Description | Owner | Action / Resolution | Status |
|---|---|---|---|---|---|
| IMP-01 | Day 3 | Sandbox UPI webhook timing out during testing | Scrum Master | Escalated to payment provider support; using mock callback meanwhile | Open |
| IMP-02 | Day 3 | Error message contract missing between backend and UI | Meera & Priya | 15-min sync right after stand-up to finalize JSON format | Resolved |

---

## 4. Mid-Sprint Change (Day 4): Refund-to-Wallet Request

On Day 4, the business urgently requested **refund-to-wallet** (`DW-07`, estimated at **5 story points**).

- **Added:** `DW-07` — *As a user, I want failed payment amounts refunded to my wallet automatically, so that I don't lose money.* (**5 points**, Must)
- **Removed (moved back to Product Backlog):** `DW-06` — *Export monthly PDF statement* (**5 points**, Could — lowest priority, not part of the Sprint Goal)
- **Who decides:** The **Product Owner** decides priority and approves the trade-off after consulting the **Developers** (who confirm effort and impact on the Sprint Goal) and the **Scrum Master** (who ensures total sprint scope stays within capacity).
- **Result:** Sprint total stays **22 story points** — no over-commitment, and the core payment Sprint Goal remains safe.

---

## 5. Sprint Burndown (10 Days)

Total committed work = **22 story points** (Ideal burn = `2.2 points/day`).

| Day | Completed Today | Actual Remaining | Ideal Remaining | Note |
|---|---|---|---|---|
| 0 | 0 | 22 | 22.0 | Sprint starts |
| 1 | 2 | 20 | 19.8 | On track |
| 2 | 2 | 18 | 17.6 | On track |
| 3 | 3 | 15 | 15.4 | Slightly ahead |
| 4 | 0 | 15 | 13.2 | Mid-sprint swap (`-DW-06`, `+DW-07`); re-planning |
| 5 | 2 | 13 | 11.0 | Behind ideal after Day 4 pause |
| 6 | 3 | 10 | 8.8 | Steady recovery |
| 7 | 3 | 7 | 6.6 | Almost back on ideal line |
| 8 | 2 | 5 | 4.4 | Slight dip during refund edge-case testing |
| 9 | 3 | 2 | 2.2 | Back on track |
| 10 | 2 | 0 | 0.0 | Sprint completed |

![Sprint Burndown Chart](burndown_chart.svg)

### Trend Interpretation
- **Days 1–3:** Healthy progress — the team burned 7 points and even dipped slightly below the ideal line on Day 3.
- **Day 4:** Flat line (`0` points burned) caused by pausing briefly to evaluate and swap in `DW-07` (refund-to-wallet). Because `DW-06` (equal 5 points) was removed, the remaining line stayed flat instead of spiking upward.
- **Days 5–10:** Steady recovery averaging ~2.5 points/day, finishing all **22 points** on Day 10 right on target.

---

## 6. Retrospective & DoD → Build Pipeline Mapping

### Sprint Retrospective
- **What went well:**
  - Smooth swap on Day 4 kept total sprint load realistic at 22 points.
  - Good teamwork between backend and UI to unblock `IMP-02` within 15 minutes.
- **What to improve:**
  - Sandbox payment environment was unstable and delayed UPI testing.
  - API request/response formats weren't agreed on before coding started.
- **Action Items:**
  1. Set up a local mock payment server before Sprint 2 starts — **Owner:** Arun *(Due: Sprint 2, Day 1)*
  2. Agree on API JSON contracts during Sprint Planning / backlog refinement — **Owner:** Meera *(Due: Next Sprint Planning)*

### Definition of Done (DoD) Mapped to Build Pipeline

| Pipeline Stage | What Runs Automatically / Manually | DoD Check Satisfied |
|---|---|---|
| **1. Build** | `mvn clean compile` / Gradle build runs on every push | Code compiles cleanly with zero errors or missing dependencies |
| **2. Test** | Automated unit & integration tests (e.g., JUnit) + coverage report | All acceptance criteria & edge cases pass; no regression bugs |
| **3. Review** | Pull Request (PR) reviewed by at least 1 peer developer + static check | Code follows team standards, is readable, and has no hardcoded secrets |
| **4. Merge** | PR merged to `main` branch and deployed to staging environment | Feature is integrated, working end-to-end, and ready for PO acceptance |

By mapping each DoD item to a stage in the CI/CD pipeline, the team avoids moving incomplete or broken stories to **Done** — a ticket only finishes when the build is green, tests pass, peer review is approved, and code is safely merged.

