package com.example.mobilebankingapi.dto;

import com.example.mobilebankingapi.domain.AccountType;
import com.example.mobilebankingapi.domain.Customer;

import java.math.BigDecimal;

public record AccountResponse(
        String accountNumber,
        String accountCurrency,
        BigDecimal balance,
        CustomerReponse customer,
        AccountTypeResponse accountType,
        Boolean isDeleted
) {
}
