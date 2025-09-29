package com.example.library.domain.book.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateBookDto(
        @NotBlank(message = "Title is required")
        String title
) {
}
