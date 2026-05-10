package com.example.macquarie.order;

import java.math.BigDecimal;
import java.time.Instant;

public record Order (
    Long id,
    String instrument,
    OrderSide side,
    int quantity,
    BigDecimal price,
    OrderStatus status,
    Instant createdAt
){}
