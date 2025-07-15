package com.example.mobilebankingapi.service;

import com.example.mobilebankingapi.dto.CreateCustomerRequest;
import com.example.mobilebankingapi.dto.CustomerReponse;
import com.example.mobilebankingapi.dto.UpdateCustomerRequest;

import java.util.List;

public interface CustomerService {
    void disableByPhone(String phone);
    CustomerReponse updateCustomerByPhone(String phone, UpdateCustomerRequest updateCustomerRequest);
    void deleteCustomerByPhone(String phone);
    CustomerReponse createCustomer(CreateCustomerRequest createCustomerRequest);
    List<CustomerReponse> getAllCustomers();
    CustomerReponse findByPhone(String phone);
}
