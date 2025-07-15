package com.example.mobilebankingapi.service;

import com.example.mobilebankingapi.dto.CreateSegmentTypeRequest;
import com.example.mobilebankingapi.dto.SegmentTypeResponse;

public interface SegmentTypeService {
    SegmentTypeResponse createSegmentType(CreateSegmentTypeRequest requestSegmentType);
}
