package com.example.macquarie.order;

import com.example.macquarie.CreteOrderRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/order")
public class OrderController {
    private final OrderService orderService;

    OrderController(OrderService orderService){
        this.orderService = orderService;
    }
    @PostMapping("create")
    public ResponseEntity<OrderResponse> createOrder(@Valid @RequestBody CreteOrderRequest creteOrderRequest){
        return  ResponseEntity.status(HttpStatus.CREATED).body(orderService.createOrder(creteOrderRequest));
    }

    @GetMapping("get/{id}")
    public OrderResponse getById(@PathVariable Long id){
        return orderService.getById(id);
    }

    @PutMapping("cancel/{id}")
    public OrderResponse cancelOrder(@PathVariable Long id){
        return orderService.cancelOrder(id);
    }


}
