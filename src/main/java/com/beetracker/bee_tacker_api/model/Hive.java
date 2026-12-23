package com.beetracker.bee_tacker_api.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class Hive {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String hiveNumber;   // e.g., "H-01" or "خلية 1"
    private Integer queenYear;   // e.g., 2025 or 2026
    private String queenColor;   // e.g., "Blue", "White", "Yellow"
    private String status;       // e.g., "HEALTHY", "NEEDS_QUEEN", "HARVEST_READY"

    @ManyToOne
    @JoinColumn(name = "apiary_id", nullable = false)
    private Apiary apiary;

    @OneToMany(mappedBy = "hive", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<InspectionLog> logs = new ArrayList<>();
}
