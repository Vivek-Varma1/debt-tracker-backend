package com.finance.lending.tracker.emailRemainder;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoanReminderItem {
    private String loanReference;   // optional
    private double amount;
    private String takenDate;
    private String dueDate;
}
