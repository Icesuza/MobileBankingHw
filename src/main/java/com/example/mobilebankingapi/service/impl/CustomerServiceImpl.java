package com.example.mobilebankingapi.service.impl;

import com.example.mobilebankingapi.domain.Customer;
import com.example.mobilebankingapi.domain.KYC;
import com.example.mobilebankingapi.domain.Segment;
import com.example.mobilebankingapi.dto.CreateCustomerRequest;
import com.example.mobilebankingapi.dto.CustomerReponse;
import com.example.mobilebankingapi.dto.UpdateCustomerRequest;
import com.example.mobilebankingapi.mapper.CustomerMapper;
import com.example.mobilebankingapi.repository.CustomerRepository;
import com.example.mobilebankingapi.repository.KYCRepository;
import com.example.mobilebankingapi.repository.SegmentRepository;
import com.example.mobilebankingapi.service.CustomerService;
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
    private final KYCRepository kycRepository;
    private final SegmentRepository segmentRepository;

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
        Customer customer = customerRepository.findByPhoneNumber(phone)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        customerMapper.toCustomerPartially(customer, updateCustomerRequest);
        customerRepository.save(customer);
        return customerMapper.fromCustomer(customer);
    }

    @Override
    public void deleteCustomerByPhone(String phone) {
        Customer customer = customerRepository.findByPhoneNumber(phone)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        customerRepository.delete(customer);
    }

    @Override
    public CustomerReponse createCustomer(CreateCustomerRequest createCustomerRequest) {
        if(customerRepository.existsByEmail(createCustomerRequest.email())){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists");
        }
        if(customerRepository.existsByPhoneNumber(createCustomerRequest.phoneNumber())){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Phone already exists");
        }
        if(kycRepository.existsByNationalCardId(createCustomerRequest.nationalCardId())){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "National Card already exists");
        }

        Segment segment = segmentRepository.findBySegment(createCustomerRequest.customerSegment())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Segment doesn't exist"));

        Customer customer = customerMapper.toCustomer(createCustomerRequest);

        KYC kyc = new KYC();
        kyc.setIsDeleted(false);
        kyc.setIsVerified(false);
        kyc.setNationalCardId(createCustomerRequest.nationalCardId());
        kyc.setCustomer(customer);


        customer.setIsDeleted(false);
        customer.setAccounts(new ArrayList<>());
        customer.setCustomerSegment(segment);
        customer.setKyc(kyc);

        log.info("Customer before save: {}", customer.getId());
        customer = customerRepository.save(customer);
        log.info("Customer after save: {}", customer.getId());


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
        return customerRepository.findByPhoneNumberAndIsDeletedFalse(phone)
                .map(customerMapper::fromCustomer)
                .orElseThrow(() ->new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
}
