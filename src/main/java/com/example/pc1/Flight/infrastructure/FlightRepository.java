package com.example.pc1.Flight.infrastructure;

import com.example.pc1.Flight.domain.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FlightRepository extends JpaRepository<Flight, Long> {
    boolean existsByFlightNumber (String flightNumber);
}
