package com.shoppers.startup.order;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
public class Order {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String idempotencyKey;
    private String status = "PLACED";

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "order_id", nullable = false)
    private List<OrderItem> items = new ArrayList<>();

    protected Order() {}
    public Order(String key) { this.idempotencyKey = key; }

    public void addItem(Long productId, int qty) {
        items.add(new OrderItem(productId, qty));
    }
    public Long getId() { return id; }
    public String getStatus() { return status; }
}
