package com.shoppers.startup.product;

import com.shoppers.startup.product.dto.CreateProductRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository repo;

    public ProductService(ProductRepository repo) { this.repo = repo; }

    public Product create(CreateProductRequest r) {
        return repo.save(new Product(r.name(), r.price(), r.stock()));
    }

    public List<Product> list() { return repo.findAll(); }
}
