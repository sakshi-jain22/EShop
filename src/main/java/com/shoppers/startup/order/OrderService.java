package com.shoppers.startup.order;

import com.shoppers.startup.order.dto.OrderResponse;
import com.shoppers.startup.order.dto.PlaceOrderRequest;
import com.shoppers.startup.product.ProductService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;

@Service
public class OrderService {
    private final OrderRepository orders;
    private final ProductService products;

    public OrderService(OrderRepository orders, ProductService products) {
        this.orders = orders;
        this.products = products;
    }

    @Transactional
    public OrderResponse place(String key, PlaceOrderRequest request) {
        var existing = orders.findByIdempotencyKey(key);
        if (existing.isPresent()) return OrderResponse.from(existing.get());

        Order order = new Order(key);
        request.items().stream()
                .sorted(Comparator.comparing(PlaceOrderRequest.Item::productId))
                .forEach(i -> {
                    products.reserve(i.productId(), i.quantity());
                    order.addItem(i.productId(), i.quantity());
                });
        return OrderResponse.from(orders.save(order));
    }
}
