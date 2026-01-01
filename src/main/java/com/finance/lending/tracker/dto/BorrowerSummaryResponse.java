package com.finance.lending.tracker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BorrowerSummaryResponse {
    private Long borrowerId;
    private String name;
    private String mobileNumber;

//    public BorrowerSummaryResponse(String name, String mobileNumber) {
//    }
}
