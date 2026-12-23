package com.beetracker.bee_tacker_api.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class Apiary {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;    // e.g., "Mountain Yard" or "منحل الجبل"
    private String location;    // City, GPS, or landmark
    private String notes;

    @OneToMany(mappedBy = "apiary", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Hive> hives = new ArrayList<>();

}
