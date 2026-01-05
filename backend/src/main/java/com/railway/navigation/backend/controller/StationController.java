package com.railway.navigation.backend.controller;

import com.railway.navigation.backend.dto.StationRequestDTO;
import com.railway.navigation.backend.dto.StationResponseDTO;
import com.railway.navigation.backend.service.StationService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stations")
public class StationController {

    private final StationService stationService;

    public StationController(StationService stationService) {
        this.stationService = stationService;
    }

    @PostMapping
    public StationResponseDTO createStation(@Valid @RequestBody StationRequestDTO dto) {
        return stationService.createStation(dto);
    }

    @GetMapping
    public List<StationResponseDTO> getAllStations() {
        return stationService.getAllStations();
    }
}
