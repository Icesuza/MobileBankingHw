package com.example.mobilebankingapi.controller;

import com.example.mobilebankingapi.dto.AccountResponse;
import com.example.mobilebankingapi.dto.CreateAccountRequest;
import com.example.mobilebankingapi.dto.UpdateAccountRequest;
import com.example.mobilebankingapi.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/accounts")
@RequiredArgsConstructor
public class AccountController {
    private final AccountService accountService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AccountResponse createAccount(@Valid @RequestBody CreateAccountRequest createAccountRequest) {
        return accountService.createAccount(createAccountRequest);
    }

    @GetMapping
    public List<AccountResponse> getAllAccounts() {
        return accountService.getAccount();
    }

    @GetMapping("/byAccountNumber/{accountNumber}")
    @ResponseStatus(HttpStatus.OK)
    public AccountResponse getAccountByAccountNumber(@PathVariable String accountNumber) {
        return accountService.getAccountByAccountNumber(accountNumber);
    }

    @GetMapping("/byCustomerId/{customer_id}")
    @ResponseStatus(HttpStatus.OK)
    public AccountResponse getAccountByCustomerId(@PathVariable Integer customer_id) {
        return accountService.getAccountByCustomer(customer_id);
    }

    @DeleteMapping("/{accountNumber}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteAccount(@PathVariable String accountNumber) {
        accountService.deleteAccount(accountNumber);
    }

    @PatchMapping("/updateAccount/{accountNumber}")
    public AccountResponse updateAccount(@PathVariable String accountNumber,
                                         @Valid @RequestBody UpdateAccountRequest updateAccountRequest) {
        return accountService.updateAccount(accountNumber, updateAccountRequest);
    }

    @PatchMapping("/disableAccount/{accountNumber}")
    public AccountResponse disableAccount(@PathVariable String accountNumber) {
        return accountService.disableAccount(accountNumber);
    }
}
