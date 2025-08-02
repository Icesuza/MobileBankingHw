package com.example.mobilebankingapi.repository;

import com.example.mobilebankingapi.domain.Media;
import com.example.mobilebankingapi.dto.MediaResponse;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MediaRepository extends JpaRepository<Media, Integer> {

    Optional<Media> findByNameAndExtension(String name, String extension);
}
