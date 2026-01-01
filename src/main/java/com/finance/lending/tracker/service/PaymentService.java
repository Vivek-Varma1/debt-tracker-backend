package com.finance.lending.tracker.service;

import java.math.BigDecimal;

public interface PaymentService {

    void doPayment(Long loanId, BigDecimal amount);
}
