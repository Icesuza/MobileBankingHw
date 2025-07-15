package com.example.mobilebankingapi.service;

import com.example.mobilebankingapi.dto.CreateSegmentRequest;
import com.example.mobilebankingapi.dto.SegmentResponse;

public interface SegmentService {
    SegmentResponse createSegment (CreateSegmentRequest createSegmentRequest);
}
