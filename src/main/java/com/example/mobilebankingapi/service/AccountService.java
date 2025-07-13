package com.example.mobilebankingapi.service;

import com.example.mobilebankingapi.dto.AccountResponse;
import com.example.mobilebankingapi.dto.CreateAccountRequest;
import com.example.mobilebankingapi.dto.UpdateAccountRequest;

import java.util.List;

public interface AccountService {
    AccountResponse createAccount(CreateAccountRequest createAccountRequest);
    List<AccountResponse> getAccount();
    AccountResponse getAccountByAccountNumber(String accountNumber);
    AccountResponse getAccountByCustomer(Integer customerId);
    AccountResponse updateAccount(String accountNumber, UpdateAccountRequest updateAccountRequest);
    void deleteAccount(String accountNumber);
    AccountResponse disableAccount(String accountNumber);
}
