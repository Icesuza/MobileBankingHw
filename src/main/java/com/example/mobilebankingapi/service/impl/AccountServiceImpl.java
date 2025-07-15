package com.example.mobilebankingapi.service.impl;

import com.example.mobilebankingapi.domain.Account;
import com.example.mobilebankingapi.domain.AccountType;
import com.example.mobilebankingapi.domain.Customer;
import com.example.mobilebankingapi.domain.Segment;
import com.example.mobilebankingapi.dto.AccountResponse;
import com.example.mobilebankingapi.dto.CreateAccountRequest;
import com.example.mobilebankingapi.dto.CreateSegmentRequest;
import com.example.mobilebankingapi.dto.UpdateAccountRequest;
import com.example.mobilebankingapi.mapper.AccountMapper;
import com.example.mobilebankingapi.repository.*;
import com.example.mobilebankingapi.service.AccountService;
import com.example.mobilebankingapi.service.SegmentService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {
    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;
    private final AccountTypeRepository accountTypeRepository;
    private final AccountMapper accountMapper;
    private final SegmentService segmentService;
    private final SegmentRepository segmentRepository;


    @Override
    public AccountResponse createAccount(CreateAccountRequest createAccountRequest) {
        Integer customerId = createAccountRequest.customer_id();
        Integer accountTypeId = createAccountRequest.accType_id();

        if(accountRepository.existsByAccountNumber(createAccountRequest.accountNumber())){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Account number already exists");
        }
        if(accountRepository.existsByCustomer_Id(customerId)){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Customer id already exists");
        }

        if (createAccountRequest.customer_id() == null) {
            throw new IllegalArgumentException("Customer ID must not be null");
        }

        if (createAccountRequest.accType_id() == null) {
            throw new IllegalArgumentException("Account Type ID must not be null");
        }

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new EntityNotFoundException("Customer not found"));

        AccountType accountType = accountTypeRepository.findById(accountTypeId)
                .orElseThrow(() -> new EntityNotFoundException("Account type not found"));

        Segment segment = segmentRepository.findById(createAccountRequest.segment_id())
                .orElseThrow(() -> new EntityNotFoundException("Segment not found"));

        Account account = accountMapper.toAccount(createAccountRequest);
        account.setCustomer(customer);
        account.setAccountType(accountType);
        account.setSegment(segment);
        account.setIsDeleted(false);
        Account savedAccount = accountRepository.save(account);
        return accountMapper.fromAccount(savedAccount);
    }

    @Override
    public List<AccountResponse> getAccount() {
        List<Account> accounts = accountRepository.findAll();
        return accounts.stream().map(accountMapper::fromAccount).toList();
    }

    @Override
    public AccountResponse getAccountByAccountNumber(String accountNumber) {
        return accountRepository.findByAccountNumber(accountNumber)
                .map(accountMapper::fromAccount)
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    @Override
    public AccountResponse getAccountByCustomer(Integer customerId) {
        return accountRepository.findByCustomerId(customerId)
                .map(accountMapper::fromAccount)
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    @Override
    public AccountResponse updateAccount(String accountNumber, UpdateAccountRequest updateAccountRequest) {
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));
        accountMapper.toAccountPartially(updateAccountRequest, account);
        accountRepository.save(account);
        return accountMapper.fromAccount(account);
    }

    @Override
    public void deleteAccount(String accountNumber) {
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(()->new EntityNotFoundException("Account not found"));
        accountRepository.delete(account);
    }

    @Override
    public AccountResponse disableAccount(String accountNumber) {
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(()->new EntityNotFoundException("Account not found"));
        account.setIsDeleted(true);
        accountRepository.save(account);
        return accountMapper.fromAccount(account);
    }
}
