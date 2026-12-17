package com.shoppers.startup.product;

import com.shoppers.startup.common.exception.NotFoundException;
import com.shoppers.startup.common.exception.OutOfStockException;
import com.shoppers.startup.product.dto.CreateProductRequest;
import com.shoppers.startup.product.dto.ProductResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository repo;

    public ProductService(ProductRepository repo) { this.repo = repo; }

    public ProductResponse create(CreateProductRequest r) {
        Product saved = repo.save(new Product(r.name(), r.price(), r.stock()));
        return ProductResponse.from(saved);
    }

    public List<ProductResponse> list() {
        return repo.findAll().stream().map(ProductResponse::from).toList();
    }

    public ProductResponse get(Long id) {
        return repo.findById(id)
                .map(ProductResponse::from)
                .orElseThrow(() -> new NotFoundException("Product " + id + " not found"));
    }

    public void reserve(Long productId, int qty) {
        if (repo.reserve(productId, qty) == 0) {
            throw new OutOfStockException("Product " + productId + " is unavailable");
        }
    }
}
