package com.example.mobilebankingapi.dto;

import lombok.Builder;

@Builder
public record CustomerReponse(
        String fullName,
        String gender,
        String email,
        KYCResponse kycResponse
) {
}
