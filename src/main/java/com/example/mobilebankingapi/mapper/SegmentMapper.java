package com.example.mobilebankingapi.mapper;

import com.example.mobilebankingapi.domain.Segment;
import com.example.mobilebankingapi.dto.CreateSegmentRequest;
import com.example.mobilebankingapi.dto.SegmentResponse;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface SegmentMapper {
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    SegmentResponse fromSegment(Segment segment);
    Segment toSegment(CreateSegmentRequest segmentRequest);
}
