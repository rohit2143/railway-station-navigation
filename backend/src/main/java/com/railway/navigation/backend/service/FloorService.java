package com.railway.navigation.backend.service;

import com.railway.navigation.backend.entity.Floor;
import com.railway.navigation.backend.entity.Station;
import com.railway.navigation.backend.repository.FloorRepository;
import com.railway.navigation.backend.repository.StationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FloorService {

    private final FloorRepository floorRepository;
    private final StationRepository stationRepository;

    public FloorService(FloorRepository floorRepository,
                        StationRepository stationRepository) {
        this.floorRepository = floorRepository;
        this.stationRepository = stationRepository;
    }

    public Floor createFloor(Long stationId, String floorNumber) {
        Station station = stationRepository.findById(stationId)
                .orElseThrow(() -> new RuntimeException("Station not found"));

        Floor floor = new Floor();
        floor.setFloorNumber(floorNumber);
        floor.setStation(station);

        return floorRepository.save(floor);
    }

    public List<Floor> getFloorsByStation(Long stationId) {
        return floorRepository.findByStationId(stationId);
    }
}
