package com.railway.navigation.backend.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class StationRequestDTO {

    @NotBlank(message = "Station code is required")
    private String stationCode;

    @NotBlank(message = "Station name is required")
    private String name;

    @NotBlank(message = "City is required")
    private String city;
}
