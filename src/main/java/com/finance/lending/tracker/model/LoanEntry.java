package com.finance.lending.tracker.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "loan_entries",
        indexes = {
                @Index(name = "idx_loan_borrower", columnList = "borrower_id")
        }
)
@Getter
@Setter
public class LoanEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "borrower_id", nullable = false)
    private Borrower borrower;

    @Column(nullable = false,precision = 19,scale = 2)
    private BigDecimal principalAmount;

    @Column(nullable = false, precision = 5, scale = 4)
    private BigDecimal interestRate;


    @Column(nullable = false)
    private LocalDate startDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LoanStatus loanStatus;

    @CreationTimestamp
    private LocalDateTime createdAt;
}
