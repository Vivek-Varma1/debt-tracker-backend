package com.finance.lending.tracker.controller;

import com.finance.lending.tracker.dto.request.CreateLoanRequest;
import com.finance.lending.tracker.service.BorrowerService;
import com.finance.lending.tracker.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    private final BorrowerService borrowerService;
    private final PaymentService paymentService;

    public LoanController(BorrowerService borrowerService, PaymentService paymentService) {
        this.borrowerService = borrowerService;
        this.paymentService = paymentService;
    }

    @PostMapping("/{borrowerId}/loans")
    public ResponseEntity<?> createLoan(
            @PathVariable Long borrowerId,
            @Valid @RequestBody CreateLoanRequest request
    ) {
        BigDecimal interestRate=request.getInterestRate()
                .divide(BigDecimal.valueOf(100))
                .multiply(BigDecimal.valueOf(12));
        request.setInterestRate(interestRate);

        return ResponseEntity.ok(borrowerService.createLoan(borrowerId,request));
    }

    @PutMapping("/{loanId}/close")
    public ResponseEntity<Void> closeLoan(@PathVariable Long loanId) {
        borrowerService.closeLoan(loanId);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{loanId}/partial-payment")
    public ResponseEntity<?> partialPaymentLoan(@PathVariable Long loanId,
                                                @RequestParam BigDecimal amount){
        paymentService.doPayment(loanId,amount);
        return ResponseEntity.noContent().build();
    }
}

