package com.finance.lending.tracker.repository;

import com.finance.lending.tracker.model.Payment;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<Payment,Long> {

    @Query("""
            SELECT p FROM Payment p WHERE p.loanEntry.id =:loanId
            """)
    List<Payment> findByLoanId(Long loanId);

//    boolean existsByLoanEntry_Borrower_Id(Long borrowerId);
@Modifying
@Transactional
void deleteByLoanEntry_Borrower_Id(Long borrowerId);


}
