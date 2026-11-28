# Library Fine Management CI

A Java Maven project demonstrating Continuous Integration (CI) with JUnit 5 automated testing and GitHub Actions.

## Operations Implemented (`LibraryFineService`)
- `calculateFine(daysLate, memberType)` — Calculates overdue fines with a 2-day grace period and role-based daily rates.
- `applyDiscount(fineAmount, hasGoodStanding)` — Applies a 20% discount for members in good standing.
- `checkBorrowingEligibility(overdueBooks, unpaidFine)` — Validates whether a member can borrow more books.
- `processPayment(currentFine, paymentAmount)` — Processes fine payments and returns the remaining balance.

## Build & Test Locally
```bash
mvn clean test
```
