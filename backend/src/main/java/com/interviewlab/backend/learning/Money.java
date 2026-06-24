package com.interviewlab.backend.learning;

import java.math.BigDecimal;

// Record e uma boa escolha para dados imutaveis e pequenos.
public record Money(BigDecimal amount, String currency) {
}
