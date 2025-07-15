package com.example.mobilebankingapi.mapper;

import com.example.mobilebankingapi.domain.Account;
import com.example.mobilebankingapi.domain.AccountType;
import com.example.mobilebankingapi.domain.Customer;
import com.example.mobilebankingapi.dto.*;
import org.mapstruct.*;

@Mapper(componentModel = "spring", uses = {CustomerMapper.class, AccountTypeMapper.class})
public interface AccountMapper {
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toAccountPartially(UpdateAccountRequest updateAccountRequest, @MappingTarget Account account);
    AccountResponse fromAccount(Account account);
    @Mapping(target = "customer.id", source = "customer_id")
    @Mapping(target = "accountType.id", source = "accType_id")
    @Mapping(target = "segment.id", source = "segment_id")
    Account toAccount(CreateAccountRequest createAccountRequest);
}
