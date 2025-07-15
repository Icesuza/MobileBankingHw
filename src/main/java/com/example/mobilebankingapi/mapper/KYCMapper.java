package com.example.mobilebankingapi.mapper;

import com.example.mobilebankingapi.domain.Customer;
import com.example.mobilebankingapi.domain.KYC;
import com.example.mobilebankingapi.dto.CreateCustomerRequest;
import com.example.mobilebankingapi.dto.CreateKYCRequest;
import com.example.mobilebankingapi.dto.CustomerReponse;
import com.example.mobilebankingapi.dto.KYCResponse;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface KYCMapper {

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    KYCResponse fromKYC(KYC kyc);

    @Mapping(target = "customer.id", source = "customer_id")
    KYC toKYC(CreateKYCRequest kycRequest);
}
