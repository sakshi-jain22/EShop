package com.shoppers.startup.order;

import jakarta.persistence.*;

@Entity
@Table(name = "order_item")
public class OrderItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long productId;
    private int quantity;

    protected OrderItem() {}
    OrderItem(Long productId, int quantity) {
        this.productId = productId;
        this.quantity = quantity;
    }
}