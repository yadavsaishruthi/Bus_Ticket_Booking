package com.example.demo;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BusRepository extends JpaRepository<Bus, Integer> {

    List<Bus> findBySourceAndDestination(String source, String destination);

    Bus findByBusNumber(String busNumber);

}