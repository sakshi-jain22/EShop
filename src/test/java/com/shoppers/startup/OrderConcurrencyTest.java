package com.shoppers.startup;

import com.shoppers.startup.common.exception.OutOfStockException;
import com.shoppers.startup.order.OrderService;
import com.shoppers.startup.order.dto.PlaceOrderRequest;
import com.shoppers.startup.product.ProductService;
import com.shoppers.startup.product.dto.CreateProductRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@Import(TestcontainersConfiguration.class)
class OrderConcurrencyTest {

    @Autowired ProductService products;
    @Autowired OrderService orders;

    static {
    TimeZone.setDefault(TimeZone.getTimeZone("Asia/Kolkata"));
    }

    @Test
    void doesNotOversell() throws Exception {
        Long productId = products.create(
                new CreateProductRequest("Mouse", new BigDecimal("499"), 5)).id();

        var request = new PlaceOrderRequest(
                List.of(new PlaceOrderRequest.Item(productId, 1)));

        Callable<Boolean> buy = () -> {
            try {
                orders.place(UUID.randomUUID().toString(), request);
                return true;
            } catch (OutOfStockException e) {
                return false;
            }
        };

        int successful = 0;
        try (var pool = Executors.newFixedThreadPool(20)) {
            for (var result : pool.invokeAll(Collections.nCopies(20, buy))) {
                if (result.get()) successful++;
            }
        }

        assertEquals(5, successful);
        assertEquals(0, products.get(productId).stock());
    }
}