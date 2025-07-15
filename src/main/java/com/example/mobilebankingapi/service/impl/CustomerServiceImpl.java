package com.example.mobilebankingapi.service.impl;

import com.example.mobilebankingapi.domain.Customer;
import com.example.mobilebankingapi.dto.CreateCustomerRequest;
import com.example.mobilebankingapi.dto.CreateKYCRequest;
import com.example.mobilebankingapi.dto.CustomerReponse;
import com.example.mobilebankingapi.dto.UpdateCustomerRequest;
import com.example.mobilebankingapi.mapper.CustomerMapper;
import com.example.mobilebankingapi.repository.CustomerRepository;
import com.example.mobilebankingapi.service.CustomerService;
import com.example.mobilebankingapi.service.KYCService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;
    private final KYCService kycService;

    @Transactional
    @Override
    public void disableByPhone(String phone) {
        if(!customerRepository.isExistsByPhone(phone)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Phone Number doesn't exist");
        }
        customerRepository.disableByPhone(phone);
    }

    @Override
    public CustomerReponse updateCustomerByPhone(String phone, UpdateCustomerRequest updateCustomerRequest) {
        Customer customer = customerRepository.findByPhone(phone)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        customerMapper.toCustomerPartially(customer, updateCustomerRequest);
        customerRepository.save(customer);
        return customerMapper.fromCustomer(customer);
    }

    @Override
    public void deleteCustomerByPhone(String phone) {
        Customer customer = customerRepository.findByPhone(phone)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        customerRepository.delete(customer);
    }

    @Override
    public CustomerReponse createCustomer(CreateCustomerRequest createCustomerRequest) {
        if(customerRepository.existsByEmail(createCustomerRequest.email())){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists");
        }
        if(customerRepository.existsByPhone(createCustomerRequest.phone())){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Phone already exists");
        }

        Customer customer = customerMapper.toCustomer(createCustomerRequest);
        customer.setIsDeleted(false);
        customer.setAccounts(new ArrayList<>());

        log.info("Customer before save: {}", customer.getId());
        customer = customerRepository.save(customer);
        log.info("Customer after save: {}", customer.getId());

        CreateKYCRequest kycRequest = new CreateKYCRequest(false, false, customer.getId());
        kycService.createKYC(kycRequest);

        return customerMapper.fromCustomer(customer);
    }

    @Override
    public List<CustomerReponse> getAllCustomers() {
        List<Customer> customers = customerRepository.findAllByIsDeletedFalse();
        return customers
                .stream()
                .map(customerMapper::fromCustomer).toList();
    }

    @Override
    public CustomerReponse findByPhone(String phone) {
        return customerRepository.findByPhoneAndIsDeletedFalse(phone)
                .map(customerMapper::fromCustomer)
                .orElseThrow(() ->new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
}
