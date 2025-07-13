package com.example.mobilebankingapi.mapper;

import com.example.mobilebankingapi.domain.AccountType;
import com.example.mobilebankingapi.dto.AccountTypeResponse;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface AccountTypeMapper {
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    AccountTypeResponse toResponse(AccountType accountType);
}
