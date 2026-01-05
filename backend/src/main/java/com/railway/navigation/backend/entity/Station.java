package com.railway.navigation.backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "stations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Station {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String city;

    @Column(nullable = false)
    private String name;   // New Delhi Railway Station

    @Column(nullable = false, unique = true)
    private String stationCode;   // e.g. NDLS
}
