package com.railway.navigation.backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "floors")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Floor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String floorNumber; // e.g. G, 1, 2, B1

    @ManyToOne
    @JoinColumn(name = "station_id", nullable = false)
    private Station station;
}
