package com.example.macquarie.order;

import java.math.BigDecimal;
import java.time.Instant;

public record OrderResponse(
        Long id,
        String instrument,
        OrderSide side,
        int quantity,
        BigDecimal price,
        OrderStatus status,
        Instant createdAt
) {
}