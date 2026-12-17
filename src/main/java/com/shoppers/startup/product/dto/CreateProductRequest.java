package com.shoppers.startup.product.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record CreateProductRequest(
        @NotBlank @Size(max = 200) String name,
        @NotNull @Positive BigDecimal price,
        @PositiveOrZero int stock) {}
