package com.example.mobilebankingapi.service.impl;

import com.example.mobilebankingapi.domain.SegmentType;
import com.example.mobilebankingapi.dto.CreateSegmentTypeRequest;
import com.example.mobilebankingapi.dto.SegmentTypeResponse;
import com.example.mobilebankingapi.mapper.SegmentTypeMapper;
import com.example.mobilebankingapi.repository.SegmentTypeRepository;
import com.example.mobilebankingapi.service.SegmentTypeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
@Slf4j
public class SegmentTypeServiceImpl implements SegmentTypeService {
    private final SegmentTypeRepository segmentTypeRepository;
    private final SegmentTypeMapper segmentTypeMapper;
    @Override
    public SegmentTypeResponse createSegmentType(CreateSegmentTypeRequest requestSegmentType) {
        if(segmentTypeRepository.existsByTypeName(requestSegmentType.typeName())){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Segment type already exists");
        }
        SegmentType segmentType = segmentTypeMapper.toSegmentType(requestSegmentType);
        segmentTypeRepository.save(segmentType);
        return segmentTypeMapper.fromSegmentType(segmentType);
    }
}
