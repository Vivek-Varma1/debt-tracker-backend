package com.finance.lending.tracker;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class InterestCalculatorTest {

    private InterestCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new InterestCalculator();
    }

    @Test
    void shouldReturnZeroInterestWhenNoDaysElapsed() {
        BigDecimal interest = calculator.calculateInterest(
                new BigDecimal("1000.00"),
                new BigDecimal("0.1200"),
                LocalDate.of(2024, 1, 1),
                LocalDate.of(2024, 1, 1)
        );

        assertEquals(new BigDecimal("0.00"), interest);
    }

    @Test
    void shouldCalculateCorrectInterestForThirtyDays() {
        BigDecimal interest = calculator.calculateInterest(
                new BigDecimal("1000.00"),
                new BigDecimal("0.1200"),
                LocalDate.of(2024, 1, 1),
                LocalDate.of(2024, 1, 31)
        );

        assertEquals(new BigDecimal("9.86"), interest);
    }

    @Test
    void shouldThrowExceptionWhenAsOfDateIsBeforeStartDate() {
        assertThrows(IllegalArgumentException.class, () ->
                calculator.calculateInterest(
                        new BigDecimal("1000.00"),
                        new BigDecimal("0.1200"),
                        LocalDate.of(2024, 1, 10),
                        LocalDate.of(2024, 1, 1)
                )
        );
    }

    @Test
    void shouldThrowExceptionForNegativePrincipal() {
        assertThrows(IllegalArgumentException.class, () ->
                calculator.calculateInterest(
                        new BigDecimal("-1000.00"),
                        new BigDecimal("0.1200"),
                        LocalDate.of(2024, 1, 1),
                        LocalDate.of(2024, 1, 31)
                )
        );
    }
}
