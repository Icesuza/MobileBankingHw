package com.example.mobilebankingapi.dto;

import java.math.BigDecimal;

public record UpdateAccountRequest (
        String accountCurrency,
        BigDecimal balance
){
}
