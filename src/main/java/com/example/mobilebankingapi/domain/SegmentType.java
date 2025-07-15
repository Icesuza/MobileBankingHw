package com.example.mobilebankingapi.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "segmentTypes")
@NoArgsConstructor
@Data
public class SegmentType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique=true, nullable=false)
    private String typeName;

    @Column(unique=true, nullable=false)
    private String benefit;

    @OneToMany(mappedBy = "segmentType")
    private List<Segment> segments;

}
