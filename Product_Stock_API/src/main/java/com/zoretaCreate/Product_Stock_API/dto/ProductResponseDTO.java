package com.zoretaCreate.Product_Stock_API.dto;

import com.zoretaCreate.Product_Stock_API.enums.ProductCategory;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ProductResponseDTO(
    Long id,
    String name,
    String description,
    BigDecimal price,
    Integer quantity,
    ProductCategory category,
    Boolean active,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {
}
