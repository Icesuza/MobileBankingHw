package com.example.mobilebankingapi.service.impl;

import com.example.mobilebankingapi.domain.Account;
import com.example.mobilebankingapi.domain.AccountType;
import com.example.mobilebankingapi.domain.Customer;
import com.example.mobilebankingapi.dto.AccountResponse;
import com.example.mobilebankingapi.dto.CreateAccountRequest;
import com.example.mobilebankingapi.dto.UpdateAccountRequest;
import com.example.mobilebankingapi.mapper.AccountMapper;
import com.example.mobilebankingapi.repository.*;
import com.example.mobilebankingapi.service.AccountService;
import com.example.mobilebankingapi.util.CurrencyUtil;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {
    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;
    private final AccountTypeRepository accountTypeRepository;
    private final AccountMapper accountMapper;


    @Override
    public AccountResponse createAccount(CreateAccountRequest createAccountRequest) {
        Customer customer = customerRepository.findByPhoneNumber(createAccountRequest.phoneNumber())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Customer phone number Not Found"));
        AccountType accountType = accountTypeRepository.findByType(createAccountRequest.accountType())
                .orElseThrow(()->new ResponseStatusException(HttpStatus.BAD_REQUEST,"Account Type not found"));

        Account account = accountMapper.toAccount(createAccountRequest);
        account.setCustomer(customer);
        account.setAccountType(accountType);
        if(account.getActNo().isBlank()){
            String actNo;
            do{
                actNo = String.format("%09d", new Random().nextInt(1_000_000_000));
            }while (accountRepository.existsByActNo(actNo));
            account.setActNo(actNo);
        }else {
            if(accountRepository.existsByActNo(account.getActNo())){
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Account number already exists");
            }
        }
        account.setIsHide(false);
        account.setIsDeleted(false);
        account.setActCurrency(createAccountRequest.actCurrency().name());

        if(account.getCustomer().getCustomerSegment().getSegment().equals("REGULAR")){
            account.setOverLimit(BigDecimal.valueOf(5000));
        }else if(account.getCustomer().getCustomerSegment().getSegment().equals("SILVER")){
            account.setOverLimit(BigDecimal.valueOf(50000));
        }else {
            account.setOverLimit(BigDecimal.valueOf(100000));
        }

        switch (createAccountRequest.actCurrency()) {
            case CurrencyUtil.DOLLAR ->{
                if(createAccountRequest.balance().compareTo(BigDecimal.TEN)<0){
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Balance must be greater than 10 dollars");
                }
            }
            case CurrencyUtil.RIEL -> {
                if (createAccountRequest.balance().compareTo(BigDecimal.valueOf(40000)) < 0) {
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Balance must be greater than 40000 riels");
                }
            }
            default -> throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Currency is not available");
        }


        account = accountRepository.save(account);
        return accountMapper.fromAccount(account);
    }

    @Override
    public List<AccountResponse> getAccount() {
        List<Account> accounts = accountRepository.findAll();
        return accounts.stream().map(accountMapper::fromAccount).toList();
    }

    @Override
    public AccountResponse getAccountByAccountNumber(String accountNumber) {
        return accountRepository.findByActNo(accountNumber)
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
        Account account = accountRepository.findByActNo(accountNumber)
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));
        accountMapper.toAccountPartially(updateAccountRequest, account);
        accountRepository.save(account);
        return accountMapper.fromAccount(account);
    }

    @Override
    public void deleteAccount(String accountNumber) {
        Account account = accountRepository.findByActNo(accountNumber)
                .orElseThrow(()->new EntityNotFoundException("Account not found"));
        accountRepository.delete(account);
    }

    @Override
    public AccountResponse disableAccount(String accountNumber) {
        Account account = accountRepository.findByActNo(accountNumber)
                .orElseThrow(()->new EntityNotFoundException("Account not found"));
        account.setIsDeleted(true);
        accountRepository.save(account);
        return accountMapper.fromAccount(account);
    }
}
