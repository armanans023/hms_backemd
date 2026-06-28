package com.hms_backend.hms_backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "bed")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Bed {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bedId;

    @Column(nullable = false, length = 20)
    private String bedNumber;

    // Available, Occupied, Maintenance
    @Column(length = 20)
    private String status = "Available";

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "ward_id", nullable = false)
    private Ward ward;
}