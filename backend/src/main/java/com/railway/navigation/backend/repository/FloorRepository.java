package com.railway.navigation.backend.repository;

import com.railway.navigation.backend.entity.Floor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FloorRepository extends JpaRepository<Floor, Long> {

    List<Floor> findByStationId(Long stationId);
}
