package com.example.mobilebankingapi.domain;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "segments")
@Data
@NoArgsConstructor
public class Segment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "segmentType_id", nullable = false)
    private SegmentType segmentType;

    @Column(nullable = false)
    Boolean isDeleted;

    @OneToMany(mappedBy = "segment")
    private List<Account> accounts;
}
