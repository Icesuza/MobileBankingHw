package com.example.mobilebankingapi.service;

import com.example.mobilebankingapi.domain.AccountType;
import com.example.mobilebankingapi.dto.CreateAccountTypeRequest;

public interface AccountTypeService {
    AccountType createAccountType(CreateAccountTypeRequest accountTypeRequest);
}
