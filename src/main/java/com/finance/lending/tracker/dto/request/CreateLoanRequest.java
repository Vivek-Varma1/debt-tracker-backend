package com.finance.lending.tracker.dto.request;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateLoanRequest {


    @NotNull(message = "PrincipalAmount must not be null")
    @Positive(message = "Principal amount must be greater than zero")
    private BigDecimal principalAmount;

    @NotNull(message = "interestRate must not be null")
    @PositiveOrZero(message = "interestRate must be greater than or Equals to zero")
    private BigDecimal interestRate;

    @NotNull(message = "startDate must not be null")
    @PastOrPresent(message = "Start date cannot be in the future")
    private LocalDate startDate;
}
