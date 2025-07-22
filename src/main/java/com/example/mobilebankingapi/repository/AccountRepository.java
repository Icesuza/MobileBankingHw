package com.example.mobilebankingapi.repository;

import com.example.mobilebankingapi.domain.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.yaml.snakeyaml.events.Event;

import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Integer> {
    boolean existsByActNo(String accountNumber);
    boolean existsByCustomer_Id(Integer customerId);
    Optional<Account> findByActNo(String accountNumber);
    Optional<Account> findByCustomerId(Integer customerId);
}
