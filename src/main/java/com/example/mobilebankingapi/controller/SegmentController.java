package com.example.mobilebankingapi.controller;

import com.example.mobilebankingapi.dto.CreateSegmentRequest;
import com.example.mobilebankingapi.dto.SegmentResponse;
import com.example.mobilebankingapi.service.SegmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/segments")
@RequiredArgsConstructor
public class SegmentController {
    private final SegmentService segmentService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SegmentResponse createSegment (@RequestBody CreateSegmentRequest request) {
        return segmentService.createSegment(request);
    }
}
