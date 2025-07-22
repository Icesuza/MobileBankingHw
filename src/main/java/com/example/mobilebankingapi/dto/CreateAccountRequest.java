package com.example.mobilebankingapi.dto;

import com.example.mobilebankingapi.domain.AccountType;
import com.example.mobilebankingapi.domain.Customer;
import com.example.mobilebankingapi.util.CurrencyUtil;

import java.math.BigDecimal;

public record CreateAccountRequest(
        String actNo,
        String actName,
        CurrencyUtil actCurrency,
        BigDecimal balance,
        String phoneNumber,
        String accountType
) {
}
