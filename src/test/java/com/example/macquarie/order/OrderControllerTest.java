package com.example.macquarie.order;

import org.aspectj.weaver.ast.Or;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;

import java.math.BigDecimal;
import java.time.Instant;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(OrderController.class)
class OrderControllerTest {

    @MockitoBean
    OrderService orderService;

    @Autowired
    MockMvc mockWebMvc;

    @Test
    void createOrder() throws Exception {
        String createRequest = """
                {
                "instrument" : "AAPL",
                "quantity" : 100,
                "side" : "BUY",
                "price" : 2
                }
                """;

        OrderResponse response = new OrderResponse(1L,"AAPL",OrderSide.BUY,10,BigDecimal.valueOf(2),OrderStatus.OPEN,Instant.now());
        when(orderService.createOrder(any())).thenReturn(response);
        mockWebMvc.perform(post("/api/order/create").contentType("application/json").content(createRequest))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L));
    }

    @Test
    void getById() throws Exception {
        OrderResponse response =
                new OrderResponse(
                        1L,
                        "AAPL",
                        OrderSide.BUY,
                        20,
                        BigDecimal.valueOf(20L),
                        OrderStatus.OPEN,
                        Instant.now()
                );
        when(orderService.getById(1L)).thenReturn(response);
        mockWebMvc
                .perform(get("/api/order/get/1")).andExpect(status().isOk()).andExpect(jsonPath("$.instrument").value("AAPL"));

    }

    @Test
    void cancelOrder() throws Exception {
        OrderResponse response = new OrderResponse(1L,"AAPL",OrderSide.BUY,21,BigDecimal.TEN,OrderStatus.CANCELLED,Instant.now());
        when(orderService.cancelOrder(1L)).thenReturn(response);

        mockWebMvc.perform(put("/api/order/cancel/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("CANCELLED"));

    }
}