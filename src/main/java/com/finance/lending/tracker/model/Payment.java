package com.finance.lending.tracker.model;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "payments",
        indexes = {
                @Index(name = "idx_payment_loan", columnList = "loan_id")
        }
)
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "loan_id" ,nullable = false)
    private LoanEntry loanEntry;

    @Column(nullable = false,precision = 19,scale = 2)
    private BigDecimal amount;

    @CreationTimestamp
    private LocalDateTime paidAt;


}
