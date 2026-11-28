package com.jain.devops;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Automated JUnit 5 test suite for {@link LibraryFineService}.
 */
class LibraryFineServiceTest {

    private LibraryFineService service;

    @BeforeEach
    void setUp() {
        service = new LibraryFineService();
    }

    @Test
    void testCalculateFineWithinGracePeriod() {
        assertEquals(0.0, service.calculateFine(2, "STUDENT"), 0.001);
    }

    @Test
    void testCalculateFineForStudentAndRegular() {
        assertEquals(10.0, service.calculateFine(7, "STUDENT"), 0.001);
        assertEquals(25.0, service.calculateFine(7, "REGULAR"), 0.001);
        assertEquals(5.0, service.calculateFine(7, "FACULTY"), 0.001);
    }

    @Test
    void testApplyDiscountForGoodStanding() {
        assertEquals(40.0, service.applyDiscount(50.0, true), 0.001);
        assertEquals(50.0, service.applyDiscount(50.0, false), 0.001);
    }

    @Test
    void testCheckBorrowingEligibility() {
        assertTrue(service.checkBorrowingEligibility(1, 50.0));
        assertFalse(service.checkBorrowingEligibility(3, 20.0));
        assertFalse(service.checkBorrowingEligibility(1, 150.0));
    }

    @Test
    void testProcessPaymentSuccess() {
        assertEquals(35.0, service.processPayment(50.0, 15.0), 0.001);
        assertEquals(0.0, service.processPayment(50.0, 50.0), 0.001);
    }

    @Test
    void testInvalidInputsThrowExceptions() {
        assertThrows(IllegalArgumentException.class, () -> service.calculateFine(-1, "STUDENT"));
        assertThrows(IllegalArgumentException.class, () -> service.calculateFine(5, "GUEST"));
        assertThrows(IllegalArgumentException.class, () -> service.processPayment(30.0, 50.0));
    }
}
