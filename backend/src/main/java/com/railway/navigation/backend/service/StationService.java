package com.railway.navigation.backend.service;

import com.railway.navigation.backend.dto.StationRequestDTO;
import com.railway.navigation.backend.dto.StationResponseDTO;
import com.railway.navigation.backend.entity.Station;
import com.railway.navigation.backend.repository.StationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StationService {

    private final StationRepository stationRepository;

    public StationService(StationRepository stationRepository) {
        this.stationRepository = stationRepository;
    }

    public StationResponseDTO createStation(StationRequestDTO dto) {
        Station station = new Station();
        station.setStationCode(dto.getStationCode());
        station.setName(dto.getName());
        station.setCity(dto.getCity());

        Station saved = stationRepository.save(station);

        return mapToResponse(saved);
    }

    public List<StationResponseDTO> getAllStations() {
        return stationRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private StationResponseDTO mapToResponse(Station station) {
        StationResponseDTO dto = new StationResponseDTO();
        dto.setId(station.getId());
        dto.setStationCode(station.getStationCode());
        dto.setName(station.getName());
        dto.setCity(station.getCity());
        return dto;
    }
}
