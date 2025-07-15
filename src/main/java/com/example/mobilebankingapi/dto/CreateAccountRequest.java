package com.example.mobilebankingapi.dto;

import com.example.mobilebankingapi.domain.AccountType;
import com.example.mobilebankingapi.domain.Customer;

import java.math.BigDecimal;

public record CreateAccountRequest(
    String accountNumber,
    String accountCurrency,
    BigDecimal balance,
    Integer customer_id,
    Integer accType_id,
    Integer segment_id
) {
}
