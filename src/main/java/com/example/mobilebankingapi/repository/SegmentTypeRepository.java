package com.example.mobilebankingapi.repository;

import com.example.mobilebankingapi.domain.SegmentType;
import org.springframework.data.repository.CrudRepository;

public interface SegmentTypeRepository extends CrudRepository<SegmentType, Integer> {
    boolean existsByTypeName(String typeName);
}
