package com.impact.lessons.dto;

import java.math.BigDecimal;

public record ProductResponseDTO(
        Long id,
        String name,
        String description,
        BigDecimal price,
        String category,
        Integer stock,
        String imageUrl,
        boolean available
) {
}
