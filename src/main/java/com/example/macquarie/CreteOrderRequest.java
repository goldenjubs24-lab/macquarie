package com.example.macquarie;

import com.example.macquarie.order.OrderSide;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CreteOrderRequest {
    @NotBlank String instrument;
    @NotNull
    OrderSide side;
    @Positive int quantity;
    @Positive BigDecimal price;
}
