package com.example.mobilebankingapi.dto;


public record CreateKYCRequest(
        Boolean isDeleted,
        Boolean isVerified,
        Integer customer_id
) {
}
