package com.interviewlab.backend.dto;

import com.interviewlab.backend.domain.OrderItem;
import com.interviewlab.backend.domain.OrderStatus;
import com.interviewlab.backend.domain.PaymentMethod;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public record OrderResponse(
        String id,
        String userId,
        List<OrderItem> items,
        BigDecimal total,
        PaymentMethod paymentMethod,
        OrderStatus status,
        Instant createdAt
) {
}
