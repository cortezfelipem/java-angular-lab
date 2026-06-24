package com.interviewlab.backend.patterns;

import java.math.BigDecimal;

// Strategy: contrato comum para varias formas de pagamento.
// Quem chama nao precisa saber se o pagamento e PIX, cartao ou boleto.
public interface PaymentStrategy {
    String pay(BigDecimal amount);
}
