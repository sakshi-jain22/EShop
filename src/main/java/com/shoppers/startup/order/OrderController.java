package com.shoppers.startup.order;

import com.shoppers.startup.order.dto.OrderResponse;
import com.shoppers.startup.order.dto.PlaceOrderRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService service;

    public OrderController(OrderService service) { this.service = service; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrderResponse place(
            @RequestHeader("Idempotency-Key") String key,
            @Valid @RequestBody PlaceOrderRequest request) {
        return service.place(key, request);
    }
}