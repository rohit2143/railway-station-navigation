package com.railway.navigation.backend.controller;

import com.railway.navigation.backend.entity.Floor;
import com.railway.navigation.backend.service.FloorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/floors")
public class FloorController {

    private final FloorService floorService;

    public FloorController(FloorService floorService) {
        this.floorService = floorService;
    }

    @PostMapping("/{stationId}")
    public Floor createFloor(@PathVariable Long stationId,
                             @RequestParam String floorNumber) {
        return floorService.createFloor(stationId, floorNumber);
    }

    @GetMapping("/{stationId}")
    public List<Floor> getFloors(@PathVariable Long stationId) {
        return floorService.getFloorsByStation(stationId);
    }
}
