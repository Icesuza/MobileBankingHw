package com.example.mobilebankingapi.controller;

import com.example.mobilebankingapi.domain.AccountType;
import com.example.mobilebankingapi.dto.CreateAccountTypeRequest;
import com.example.mobilebankingapi.service.AccountTypeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/account-types")
@RequiredArgsConstructor
public class AccountTypeController {

    private final AccountTypeService accountTypeService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<AccountType> create(@RequestBody CreateAccountTypeRequest request) {
        AccountType created = accountTypeService.createAccountType(request);
        return ResponseEntity.ok(created);
    }
}
