package com.example.mobilebankingapi.mapper;

import com.example.mobilebankingapi.domain.SegmentType;
import com.example.mobilebankingapi.dto.CreateSegmentTypeRequest;
import com.example.mobilebankingapi.dto.SegmentTypeResponse;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface SegmentTypeMapper {
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    SegmentTypeResponse fromSegmentType(SegmentType segmentType);
    SegmentType toSegmentType(CreateSegmentTypeRequest segmentTypeRequest);
}
