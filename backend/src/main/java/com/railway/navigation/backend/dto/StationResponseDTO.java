package com.railway.navigation.backend.dto;

import lombok.Data;

@Data
public class StationResponseDTO {
    private Long id;
    private String stationCode;
    private String name;
    private String city;
}
