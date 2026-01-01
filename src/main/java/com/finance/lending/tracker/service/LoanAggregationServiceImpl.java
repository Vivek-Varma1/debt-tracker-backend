package com.finance.lending.tracker.service;

import com.finance.lending.tracker.InterestCalculator;
import com.finance.lending.tracker.model.LoanEntry;
import com.finance.lending.tracker.model.LoanStatus;
import com.finance.lending.tracker.model.Payment;
import com.finance.lending.tracker.repository.LoanEntryRepository;
import com.finance.lending.tracker.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

@Service
public class LoanAggregationServiceImpl implements LoanAggregationService {

    private final LoanEntryRepository loanEntryRepository;
    private final InterestCalculator interestCalculator;
    private final PaymentRepository paymentRepository;

    public LoanAggregationServiceImpl(
            LoanEntryRepository loanEntryRepository,
            InterestCalculator interestCalculator,
            PaymentRepository paymentRepository
    ) {
        this.loanEntryRepository = loanEntryRepository;
        this.interestCalculator = interestCalculator;
        this.paymentRepository = paymentRepository;
    }

    // ✅ SINGLE SOURCE OF TRUTH (loan-level)
    @Override
    public BigDecimal calculateOutstandingForLoan(LoanEntry loan, LocalDate asOfDate) {

        BigDecimal interest = interestCalculator.calculateInterest(
                loan.getPrincipalAmount(),
                loan.getInterestRate(),
                loan.getStartDate(),
                asOfDate
        );

        BigDecimal totalPaid = paymentRepository.findByLoanId(loan.getId())
                .stream()
                .map(Payment::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return loan.getPrincipalAmount()
                .add(interest)
                .subtract(totalPaid)
                .max(BigDecimal.ZERO)
                .setScale(2, RoundingMode.HALF_UP);
    }

    // ✅ Borrower-level aggregation
    @Override
    public BigDecimal calculateTotalOutstandingAmount(Long borrowerId, LocalDate asOfDate) {

        return loanEntryRepository
                .findByBorrowerIdAndLoanStatus(borrowerId, LoanStatus.ACTIVE)
                .stream()
                .map(loan -> calculateOutstandingForLoan(loan, asOfDate))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
