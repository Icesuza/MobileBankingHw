package com.example.mobilebankingapi.repository;

import com.example.mobilebankingapi.domain.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {
    List<Customer> findAllByIsDeletedFalse();

    @Modifying
    @Query(value = """
        UPDATE Customer c SET c.isDeleted = TRUE
            WHERE c.phoneNumber = :phone
    """)
    void disableByPhone(String phone);

    @Query(value = """
        SELECT EXISTS (SELECT c
                 from Customer c
                          WHERE c.phoneNumber = ?1)
        """)
    boolean isExistsByPhone(String phone);

    boolean existsByEmail(String email);
    boolean existsByPhoneNumber(String phone);
    Optional<Customer> findByPhoneNumber(String phone);
    Optional<Customer> findByPhoneNumberAndIsDeletedFalse(String phone);
}
