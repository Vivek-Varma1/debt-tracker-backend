package com.finance.lending.tracker.service;


import com.finance.lending.tracker.customExceptionHandler.ApiException;
import com.finance.lending.tracker.customExceptionHandler.ResourceNotFoundException;
import com.finance.lending.tracker.model.LoanEntry;
import com.finance.lending.tracker.model.LoanStatus;
import com.finance.lending.tracker.model.Payment;
import com.finance.lending.tracker.repository.LoanEntryRepository;
import com.finance.lending.tracker.repository.PaymentRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

@Service
public class PaymentServiceImpl implements PaymentService{

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private LoanEntryRepository loanEntryRepository;

    @Autowired
    private BorrowerService borrowerService;

    @Autowired
    private LoanAggregationService loanAggregationService;

    @Transactional
    @Override
    public void doPayment(Long loanId, BigDecimal amount) {

        LoanEntry loanEntry = loanEntryRepository.findById(loanId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("LoanEntry", "LoanId", loanId));

        if (loanEntry.getLoanStatus() == LoanStatus.CLOSED) {
            throw new ApiException("Loan already closed");
        }

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ApiException("Payment amount must be greater than zero");
        }

        BigDecimal outstanding =
                loanAggregationService.calculateOutstandingForLoan(
                        loanEntry,
                        LocalDate.now()
                );

        if (amount.compareTo(outstanding) > 0) {
            throw new ApiException("Payment exceeds outstanding amount");
        }

        Payment payment = new Payment();
        payment.setAmount(amount);
        payment.setLoanEntry(loanEntry);
        paymentRepository.save(payment);


        if (amount.setScale(2, RoundingMode.HALF_UP)
                .compareTo(outstanding) == 0) {

            borrowerService.closeLoan(loanId);
        }
    }

}
