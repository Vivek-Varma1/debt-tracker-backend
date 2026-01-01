package com.finance.lending.tracker.controller;

import com.finance.lending.tracker.emailRemainder.EmailService;
import com.finance.lending.tracker.emailRemainder.LoanReminderItem;
import com.finance.lending.tracker.emailRemainder.LoanReminderRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EmailController {

    @Autowired
    private EmailService emailService;

    @PostMapping("/send/remainder")
    public ResponseEntity<?> sendRemainder( @RequestBody LoanReminderRequest request) {
        List<LoanReminderItem> loans = List.of(
                new LoanReminderItem("LN-101", 5000, "01 Jan 2025", "01 Feb 2025"),
                new LoanReminderItem("LN-102", 7000, "10 Feb 2025", "10 Mar 2025"),
                new LoanReminderItem("LN-103", 3000, "01 Mar 2025", "01 Apr 2025")
        );

        emailService.sendLoanReminderForMultipleLoans(
                request.getEmail(),
                request.getBorrowerName(),
                request.getLenderName(),
                request.getLoans()
        );
        return ResponseEntity.ok("sent remainder to borrower:");
    }
}
