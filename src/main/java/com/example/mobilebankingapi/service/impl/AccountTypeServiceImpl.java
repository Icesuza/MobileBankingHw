package com.example.mobilebankingapi.service.impl;

import com.example.mobilebankingapi.domain.AccountType;
import com.example.mobilebankingapi.dto.CreateAccountTypeRequest;
import com.example.mobilebankingapi.repository.AccountTypeRepository;
import com.example.mobilebankingapi.service.AccountService;
import com.example.mobilebankingapi.service.AccountTypeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
@Slf4j
public class AccountTypeServiceImpl implements AccountTypeService{
    private final AccountTypeRepository accountTypeRepository;
    @Override
    public AccountType createAccountType(CreateAccountTypeRequest accountTypeRequest) {
        if (accountTypeRepository.existsByType(accountTypeRequest.type())) {
            throw new IllegalArgumentException("Account type already exists");
        }

        AccountType accountType = new AccountType();
        accountType.setType(accountTypeRequest.type());
        accountType.setAccounts(new ArrayList<>());

        return accountTypeRepository.save(accountType);
    }
}
