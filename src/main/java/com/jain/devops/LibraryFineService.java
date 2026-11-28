package com.jain.devops;

/**
 * Service class for managing library overdue fines, discounts,
 * borrowing eligibility, and fine payments.
 */
public class LibraryFineService {

    private static final double STUDENT_RATE_PER_DAY = 2.0;
    private static final double REGULAR_RATE_PER_DAY = 5.0;
    private static final double FACULTY_RATE_PER_DAY = 1.0;
    private static final int GRACE_PERIOD_DAYS = 2;
    private static final double GOOD_STANDING_DISCOUNT = 0.20;
    private static final int MAX_ALLOWED_OVERDUE_BOOKS = 2;
    private static final double MAX_ALLOWED_UNPAID_FINE = 100.0;

    /**
     * Calculates the overdue fine based on the number of days late and member type.
     * A 2-day grace period applies before fines accrue.
     *
     * @param daysLate   number of days past the due date (must be >= 0)
     * @param memberType type of member ("STUDENT", "FACULTY", or "REGULAR")
     * @return calculated fine amount
     */
    public double calculateFine(int daysLate, String memberType) {
        if (daysLate < 0) {
            throw new IllegalArgumentException("Days late cannot be negative.");
        }
        if (memberType == null || memberType.isBlank()) {
            throw new IllegalArgumentException("Member type must not be null or empty.");
        }

        if (daysLate <= GRACE_PERIOD_DAYS) {
            return 0.0;
        }

        int chargeableDays = daysLate - GRACE_PERIOD_DAYS;
        double dailyRate = switch (memberType.trim().toUpperCase()) {
            case "STUDENT" -> STUDENT_RATE_PER_DAY;
            case "FACULTY" -> FACULTY_RATE_PER_DAY;
            case "REGULAR" -> REGULAR_RATE_PER_DAY;
            default -> throw new IllegalArgumentException("Unsupported member type: " + memberType);
        };

        return chargeableDays * dailyRate;
    }

    /**
     * Applies a 20% discount to the fine if the member has good standing.
     *
     * @param fineAmount      original fine amount (must be >= 0)
     * @param hasGoodStanding true if the member has a good standing record
     * @return final fine after discount
     */
    public double applyDiscount(double fineAmount, boolean hasGoodStanding) {
        if (fineAmount < 0) {
            throw new IllegalArgumentException("Fine amount cannot be negative.");
        }
        if (hasGoodStanding) {
            return Math.round(fineAmount * (1.0 - GOOD_STANDING_DISCOUNT) * 100.0) / 100.0;
        }
        return fineAmount;
    }

    /**
     * Determines whether a member is eligible to borrow additional books.
     *
     * @param overdueBooks number of currently overdue books
     * @param unpaidFine   total unpaid fine balance
     * @return true if eligible to borrow, false otherwise
     */
    public boolean checkBorrowingEligibility(int overdueBooks, double unpaidFine) {
        if (overdueBooks < 0 || unpaidFine < 0) {
            throw new IllegalArgumentException("Overdue books and unpaid fine must be non-negative.");
        }
        return overdueBooks <= MAX_ALLOWED_OVERDUE_BOOKS && unpaidFine <= MAX_ALLOWED_UNPAID_FINE;
    }

    /**
     * Processes a fine payment and returns the remaining balance.
     *
     * @param currentFine   current outstanding fine
     * @param paymentAmount amount being paid (must be > 0 and <= currentFine)
     * @return remaining fine balance
     */
    public double processPayment(double currentFine, double paymentAmount) {
        if (currentFine < 0) {
            throw new IllegalArgumentException("Current fine cannot be negative.");
        }
        if (paymentAmount <= 0 || paymentAmount > currentFine) {
            throw new IllegalArgumentException("Payment amount must be positive and cannot exceed current fine.");
        }
        return Math.round((currentFine - paymentAmount) * 100.0) / 100.0;
    }
}
