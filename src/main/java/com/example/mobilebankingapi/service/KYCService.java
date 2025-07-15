package com.example.mobilebankingapi.service;

import com.example.mobilebankingapi.domain.KYC;
import com.example.mobilebankingapi.dto.CreateKYCRequest;
import com.example.mobilebankingapi.dto.KYCResponse;

public interface KYCService {
    void createKYC(CreateKYCRequest createKYCRequest);
    void verifyByCustomerId(Integer customerId);
}
