package com.interviewlab.backend.patterns;

import java.math.BigDecimal;

public class CreditCardPaymentStrategy implements PaymentStrategy {
    @Override
    public String pay(BigDecimal amount) {
        return "Paid " + amount + " with credit card";
    }
}
