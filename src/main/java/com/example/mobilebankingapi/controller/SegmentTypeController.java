package com.example.mobilebankingapi.controller;

import com.example.mobilebankingapi.dto.CreateSegmentTypeRequest;
import com.example.mobilebankingapi.dto.SegmentTypeResponse;
import com.example.mobilebankingapi.service.SegmentTypeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/segmentTypes")
@RequiredArgsConstructor
public class SegmentTypeController {
    private final SegmentTypeService segmentTypeService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SegmentTypeResponse createSegmentType(@RequestBody CreateSegmentTypeRequest createSegmentTypeRequest) {
        return segmentTypeService.createSegmentType(createSegmentTypeRequest);
    }
}
