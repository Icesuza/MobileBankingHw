package com.example.mobilebankingapi.service.impl;

import com.example.mobilebankingapi.domain.Customer;
import com.example.mobilebankingapi.domain.KYC;
import com.example.mobilebankingapi.dto.CreateKYCRequest;
import com.example.mobilebankingapi.dto.KYCResponse;
import com.example.mobilebankingapi.mapper.KYCMapper;
import com.example.mobilebankingapi.repository.CustomerRepository;
import com.example.mobilebankingapi.repository.KYCRepository;
import com.example.mobilebankingapi.service.KYCService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
@Slf4j
public class KYCServiceImpl implements KYCService {
    private final KYCRepository kycRepository;
    private final KYCMapper kycMapper;
    private final CustomerRepository customerRepository;
    @Override
    public void createKYC(CreateKYCRequest kycRequest) {
        Customer customer = customerRepository.findById(kycRequest.customer_id())
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        KYC kyc = kycMapper.toKYC(kycRequest);
        kyc.setCustomer(customer);
        kyc.setIsDeleted(kycRequest.isDeleted());
        kyc.setIsVerified(kycRequest.isVerified());
        kycRepository.save(kyc);
    }

    @Transactional
    @Override
    public void verifyByCustomerId(Integer customerId) {
        if(!kycRepository.existsByCustomerId(customerId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Customer not found");
        }
        kycRepository.verifiedByCustomerId(customerId);
    }
}
