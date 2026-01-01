package com.finance.lending.tracker.service;

import com.finance.lending.tracker.dto.BorrowerDetailResponse;
import com.finance.lending.tracker.dto.BorrowerSummaryResponse;
import com.finance.lending.tracker.dto.LoanSummaryResponse;
import com.finance.lending.tracker.dto.TotalOutstandingResponse;
import com.finance.lending.tracker.dto.request.CreateBorrowerRequest;
import com.finance.lending.tracker.dto.request.CreateLoanRequest;
import com.finance.lending.tracker.model.Borrower;
import com.finance.lending.tracker.model.LoanEntry;
import jakarta.validation.Valid;
import org.jspecify.annotations.Nullable;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface BorrowerService {




    List<BorrowerSummaryResponse> getAllBorrowers();

    BorrowerDetailResponse getBorrowerById(Long borrowerId);

    TotalOutstandingResponse getTotalOutstanding(Long borrowerId, LocalDate asOfDate);

    BorrowerSummaryResponse createBorrower(CreateBorrowerRequest  request);
    LoanSummaryResponse createLoan(Long borrowerId,CreateLoanRequest request);

    void closeLoan(Long loanId);

    BorrowerSummaryResponse deleteBorrowerById(Long borrowerId);

//    BigDecimal getTotalOutstandingForLoan(LoanEntry loanEntry);
}
