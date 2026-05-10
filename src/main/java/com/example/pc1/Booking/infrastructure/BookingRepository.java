package com.example.pc1.Booking.infrastructure;

import com.example.pc1.Booking.domain.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    long countByFlightId(Long flightId);
    List<Booking> findByCustomerId(Long customerId);
}