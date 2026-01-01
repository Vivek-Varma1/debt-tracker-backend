package com.finance.lending.tracker.service;

import com.finance.lending.tracker.model.LoanEntry;

import java.math.BigDecimal;
import java.time.LocalDate;

public interface LoanAggregationService {
//    public BigDecimal calculateTotalOutstandingAmount
//            (Long borrowerId, LocalDate asOfDate);
//    public void doPayment(Long loanId, BigDecimal amount);
    public BigDecimal calculateOutstandingForLoan(LoanEntry loan, LocalDate asOfDate);

    public BigDecimal calculateTotalOutstandingAmount(Long borrowerId, LocalDate asOfDate);
}
