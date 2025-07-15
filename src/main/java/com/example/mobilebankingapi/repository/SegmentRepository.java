package com.example.mobilebankingapi.repository;

import com.example.mobilebankingapi.domain.Segment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SegmentRepository extends JpaRepository<Segment, Integer> {
}
