package com.example.mobilebankingapi.repository;

import com.example.mobilebankingapi.domain.AccountType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountTypeRepository extends JpaRepository<AccountType, Integer> {
    boolean existsByType(String typeName);
}
