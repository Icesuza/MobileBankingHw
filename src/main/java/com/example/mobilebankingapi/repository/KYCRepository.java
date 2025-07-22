package com.example.mobilebankingapi.repository;

import com.example.mobilebankingapi.domain.KYC;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

public interface KYCRepository extends CrudRepository<KYC, Integer> {
    @Modifying
    @Query(value = """
        UPDATE KYC k SET k.isVerified = TRUE
            WHERE k.customer.id = :id
    """)
    void verifiedByCustomerId(Integer id);
    boolean existsByCustomerId(Integer id);
    boolean existsByNationalCardId(String nationalCardId);
}
