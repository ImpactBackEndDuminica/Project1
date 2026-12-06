package com.impact.lessons.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record ProductRequestDTO(

        @NotBlank
        String name,

        String decription,

        @NotNull@DecimalMin("1")
        BigDecimal price,

        @NotBlank
        String category,

        @NotNull
        @Min(0)
        Integer stockQuantity,

        String imageUrl
) {
}
