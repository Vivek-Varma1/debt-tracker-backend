package com.finance.lending.tracker.emailRemainder;

import lombok.Data;
import java.util.List;

@Data
public class LoanReminderRequest {
    private String email;
    private String borrowerName;
    private String lenderName;
    private List<LoanReminderItem> loans;
}
