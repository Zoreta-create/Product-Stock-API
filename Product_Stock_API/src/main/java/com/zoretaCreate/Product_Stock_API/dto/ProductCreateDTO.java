package com.zoretaCreate.Product_Stock_API.dto;

import com.zoretaCreate.Product_Stock_API.enums.ProductCategory;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;


public record ProductCreateDTO (
        @NotBlank(message = "O nome do produto é obrigatório")
        String name,

        @Size(max = 255, message = "A descrição deve ter no máximo 255 caracteres")
        String description,

        @NotNull(message = "O preço é obrigatório")
        @Positive(message = "O preço deve ser maior que zero")
        BigDecimal price,

        @NotNull(message = "A quantidade é obrigatória")
        @PositiveOrZero(message = "A quantidade não pode ser negativa")
        Integer quantity,

        @NotNull(message = "A categoria é obrigatória")
        ProductCategory category
) {
}
