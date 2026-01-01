package com.finance.lending.tracker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BorrowerDetailResponse {
    private Long borrowerId;
    private String name;
    private String mobileNumber;
    List<LoanSummaryResponse>loans;

}
