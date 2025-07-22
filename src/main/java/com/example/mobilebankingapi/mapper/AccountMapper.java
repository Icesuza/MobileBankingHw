package com.example.mobilebankingapi.mapper;

import com.example.mobilebankingapi.domain.Account;
import com.example.mobilebankingapi.domain.AccountType;
import com.example.mobilebankingapi.domain.Customer;
import com.example.mobilebankingapi.dto.*;
import org.mapstruct.*;

@Mapper(componentModel = "spring", uses = {CustomerMapper.class})
public interface AccountMapper {
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toAccountPartially(UpdateAccountRequest updateAccountRequest, @MappingTarget Account account);

    @Mapping(target = "actCurrency", ignore = true)
    @Mapping(target = "accountType", ignore = true)
    Account toAccount(CreateAccountRequest createAccountRequest);

    @Mapping(source = "accountType.type", target = "accountType")
    AccountResponse fromAccount(Account account);
}
