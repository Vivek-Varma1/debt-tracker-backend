package com.finance.lending.tracker;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Objects;

@Component
public class InterestCalculator {

    private static final BigDecimal DAYS_IN_YEAR = BigDecimal.valueOf(365);
    private static final int MONEY_SCALE = 2;


    public BigDecimal calculateInterest(
            BigDecimal principal,
            BigDecimal annualRate,
            LocalDate startDate,
            LocalDate asOfDate
    ) {
        validateInputs(principal, annualRate, startDate, asOfDate);

        long noOfDays= calculateNoOfDays(startDate,asOfDate);
        if (noOfDays == 0) {
            return BigDecimal.ZERO.setScale(MONEY_SCALE, RoundingMode.HALF_UP);
        }

        BigDecimal days=BigDecimal.valueOf(noOfDays);
        BigDecimal interest=principal
                .multiply(annualRate)
                .multiply(days)
                .divide(DAYS_IN_YEAR,MONEY_SCALE,RoundingMode.HALF_UP);
        return interest;

    }

    private long calculateNoOfDays(LocalDate startDate, LocalDate asOfDate) {
        if (asOfDate.isBefore(startDate)) {
            throw new IllegalArgumentException("asOfDate cannot not before startDate");
        }
        return ChronoUnit.DAYS.between(startDate, asOfDate);

    }

    private void validateInputs(
            BigDecimal principal,
            BigDecimal annualRate,
            LocalDate startDate,
            LocalDate asOfDate
    ) {
        Objects.requireNonNull(principal, "principal must not be null");
        Objects.requireNonNull(annualRate, "annualRate must not be null");
        Objects.requireNonNull(startDate, "startDate must not be null");
        Objects.requireNonNull(asOfDate, "asOfDate must not be null");

        if (principal.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("principal must be greater than zero");
        }

        if (annualRate.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("annualRate cannot be negative");
        }
    }
}
