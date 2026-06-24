package com.interviewlab.backend.patterns;

import com.interviewlab.backend.domain.PaymentMethod;
import org.springframework.stereotype.Component;

@Component
public class PaymentStrategyFactory {
    // Factory: centraliza a escolha de qual Strategy usar.
    // Em entrevista: Factory decide "qual objeto criar"; Strategy decide "qual comportamento executar".
    public PaymentStrategy create(PaymentMethod method) {
        return switch (method) {
            case CREDIT_CARD -> new CreditCardPaymentStrategy();
            case PIX -> new PixPaymentStrategy();
            case BOLETO -> amount -> "Generated boleto for " + amount;
        };
    }
}
