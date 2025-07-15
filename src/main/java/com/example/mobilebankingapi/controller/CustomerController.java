package com.example.mobilebankingapi.controller;

import com.example.mobilebankingapi.dto.CreateCustomerRequest;
import com.example.mobilebankingapi.dto.CustomerReponse;
import com.example.mobilebankingapi.dto.UpdateCustomerRequest;
import com.example.mobilebankingapi.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
public class CustomerController {
    private final CustomerService customerService;

    @PatchMapping("/{phone}")
    public CustomerReponse updateCustomer(@PathVariable String phone,
                                          @RequestBody UpdateCustomerRequest updateCustomerRequest) {
        return customerService.updateCustomerByPhone(phone, updateCustomerRequest);
    }
    @DeleteMapping("/{phone}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCustomer(@PathVariable String phone) {
        customerService.deleteCustomerByPhone(phone);
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public CustomerReponse createCustomer(@Valid @RequestBody CreateCustomerRequest createCustomerRequest) {
        return customerService.createCustomer(createCustomerRequest);
    }

    @GetMapping
    public List<CustomerReponse> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    @GetMapping("/{phone}")
    @ResponseStatus(HttpStatus.OK)
    public CustomerReponse getCustomerByPhone(@PathVariable String phone) {
        return customerService.findByPhone(phone);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PutMapping("/{phone}")
    public void disableByPhone(@PathVariable String phone) {
        customerService.disableByPhone(phone);
    }
}
