package com.finance.lending.tracker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TotalOutstandingResponse {

    private Long borrowerId;
    private BigDecimal totalOutstanding;
    private LocalDate asOfDate;
}
