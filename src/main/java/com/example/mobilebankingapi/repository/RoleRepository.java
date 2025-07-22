package com.example.mobilebankingapi.repository;

import com.example.mobilebankingapi.domain.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Integer> {
}
