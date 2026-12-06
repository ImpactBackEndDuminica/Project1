package com.impact.lessons.dto;

import com.impact.lessons.Enums.Role;

public record UserResponseDTO(
        Long id,
        String firstName,
        String lastName,
        String Email,
        Role role
) {
}
