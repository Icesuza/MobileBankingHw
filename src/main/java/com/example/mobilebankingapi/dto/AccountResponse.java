package com.example.mobilebankingapi.dto;

import java.math.BigDecimal;

public record AccountResponse(
        String accountNumber,
        String accountCurrency,
        BigDecimal balance,
        CustomerReponse customer,
        AccountTypeResponse accountType,
        SegmentResponse segmentResponse,
        Boolean isDeleted
) {
}
