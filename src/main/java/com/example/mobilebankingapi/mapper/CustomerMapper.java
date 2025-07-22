package com.example.mobilebankingapi.mapper;

import com.example.mobilebankingapi.domain.Customer;
import com.example.mobilebankingapi.dto.CreateCustomerRequest;
import com.example.mobilebankingapi.dto.CustomerReponse;
import com.example.mobilebankingapi.dto.UpdateCustomerRequest;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toCustomerPartially(@MappingTarget Customer customer, UpdateCustomerRequest updateCustomerRequest);
    //DTO -> Model
    //Model -> DTO
    //return is the converted data
    //parameter is source data
    CustomerReponse fromCustomer(Customer customer);
    @Mapping(source = "customerSegment", target = "customerSegment.segment")
    Customer toCustomer(CreateCustomerRequest customerRequest);
}
