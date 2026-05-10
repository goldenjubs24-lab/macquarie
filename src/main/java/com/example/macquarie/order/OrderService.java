package com.example.macquarie.order;

import com.example.macquarie.CreteOrderRequest;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class OrderService {
    private final Map<Long,Order> orderMap = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(1);

    public OrderResponse createOrder(CreteOrderRequest orderRequest){
        Long id = sequence.getAndIncrement();
        Order order = new Order (id,orderRequest.getInstrument(),orderRequest.getSide(),orderRequest.getQuantity(),orderRequest.getPrice(),OrderStatus.OPEN, Instant.now());
        orderMap.putIfAbsent(id,order);
        return toResponse(order);
    }

    public OrderResponse getById(Long id) throws OrderNotFoundException {
        Order order = orderMap.get(id);
        if ( order == null ){
            throw new OrderNotFoundException();
        }
        return  toResponse(orderMap.get(id));
    }

    public OrderResponse cancelOrder(Long id) throws OrderNotFoundException {

        Order existingOrder = orderMap.get(id);

        if(existingOrder == null ){
            throw new OrderNotFoundException();
        }

        Order order = new Order (id,existingOrder.instrument(),existingOrder.side(),existingOrder.quantity(),existingOrder.price(),OrderStatus.CANCELLED, Instant.now());
        return toResponse(order);

    }
    private OrderResponse toResponse(Order order){
        return  new OrderResponse(order.id(), order.instrument(),order.side(),order.quantity(),order.price(),order.status(),order.createdAt());
    }



}
