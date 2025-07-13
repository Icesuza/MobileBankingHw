package com.example.mobilebankingapi.repository;

import com.example.mobilebankingapi.domain.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.yaml.snakeyaml.events.Event;

import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Integer> {
    Boolean existsByAccountNumber(String accountNumber);
    Boolean existsByCustomer_Id(Integer customerId);
    Optional<Account> findByAccountNumber(String accountNumber);
    Optional<Account> findByCustomerId(Integer customerId);
}
