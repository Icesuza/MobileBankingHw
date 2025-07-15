package com.example.mobilebankingapi.service.impl;

import com.example.mobilebankingapi.domain.*;
import com.example.mobilebankingapi.dto.CreateSegmentRequest;
import com.example.mobilebankingapi.dto.SegmentResponse;
import com.example.mobilebankingapi.mapper.SegmentMapper;
import com.example.mobilebankingapi.repository.AccountRepository;
import com.example.mobilebankingapi.repository.SegmentRepository;
import com.example.mobilebankingapi.repository.SegmentTypeRepository;
import com.example.mobilebankingapi.service.SegmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SegmentServiceImpl implements SegmentService {
    private final SegmentRepository segmentRepository;
    private final SegmentMapper segmentMapper;
    private final SegmentTypeRepository segmentTypeRepository;
    @Override
    public SegmentResponse createSegment(CreateSegmentRequest createSegmentRequest) {
        SegmentType segmentType = segmentTypeRepository.findById(createSegmentRequest.segmentType_id())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Segment Type Not Found"));

        Segment segment = segmentMapper.toSegment(createSegmentRequest);
        segment.setAccounts(new ArrayList<>());
        segment.setSegmentType(segmentType);
        segment.setIsDeleted(false);
        segmentRepository.save(segment);

        return segmentMapper.fromSegment(segment);
    }
}
