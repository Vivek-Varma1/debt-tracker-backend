package com.finance.lending.tracker.repository;

import com.finance.lending.tracker.model.Borrower;
import com.finance.lending.tracker.model.LoanEntry;
import com.finance.lending.tracker.model.LoanStatus;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LoanEntryRepository extends JpaRepository<LoanEntry,Long> {

    List<LoanEntry> findByBorrowerIdAndLoanStatus(Long borrowerId, LoanStatus loanStatus);
    List<LoanEntry> findByBorrowerId(Long borrowerId);
    boolean existsByBorrowerIdAndLoanStatus(Long borrowerId, LoanStatus loanStatus);

    @Modifying
    @Transactional
    void deleteByBorrowerId(Long borrowerId);

}
