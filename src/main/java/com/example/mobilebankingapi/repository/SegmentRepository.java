package com.example.mobilebankingapi.repository;

import com.example.mobilebankingapi.domain.Segment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SegmentRepository extends JpaRepository<Segment, Integer> {
    Optional<Segment> findBySegment(String segment);
}
