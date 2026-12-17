package com.shoppers.startup.order.dto;

import com.shoppers.startup.order.Order;

public record OrderResponse(Long id, String status) {
    public static OrderResponse from(Order o) {
        return new OrderResponse(o.getId(), o.getStatus());
    }
}