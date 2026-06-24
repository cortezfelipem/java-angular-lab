package com.interviewlab.backend.kafka;

import java.math.BigDecimal;
import java.time.Instant;

// Evento publicado quando um pedido e criado.
// Record e uma boa escolha aqui porque o evento e um pacote de dados imutavel.
public record OrderCreatedEvent(String orderId, String userId, BigDecimal total, Instant createdAt) {
}
