package com.beetracker.bee_tacker_api.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

    @Entity
    @Data
    public class InspectionLog {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private LocalDate inspectionDate; // Date of the hive check
        private Boolean queenSeen;        // true / false
        private String broodPattern;      // e.g., "SOLID", "SPOTTY", "NONE"
        private String honeyStores;       // e.g., "LOW", "MEDIUM", "FULL"
        private String treatment;         // Optional feeding or mite treatment notes

        @Column(length = 1000)
        private String notes;             // Detailed Arabic or English notes

        @ManyToOne
        @JoinColumn(name = "hive_id", nullable = false)
        private Hive hive;
}
