package com.example.mobilebankingapi.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateAccountTypeRequest(
        @NotBlank(message = "Type name is required")
        String type
) {
}
