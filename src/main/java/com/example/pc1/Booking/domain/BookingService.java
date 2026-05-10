package com.example.pc1.Booking.domain;

import com.example.pc1.Booking.infrastructure.BookingRepository;
import com.example.pc1.Exceptions.FlightException;
import com.example.pc1.Flight.domain.Flight;
import com.example.pc1.Flight.infrastructure.FlightRepository;
import com.example.pc1.User.domain.User;
import com.example.pc1.User.infrastructure.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.io.FileWriter;
import java.io.IOException;
import java.time.format.DateTimeFormatter;

import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final FlightRepository flightRepository;
    private final UserRepository userRepository;

    public DtoCreateResponse createBooking(DtoCreateRequest request) {

        Flight flight = flightRepository.findById(request.getFlightId())
                .orElseThrow(() -> new FlightException("Flight not found"));

        if (flight.getEstDepartureTime().before(new Date())) {
            throw new FlightException("Flight already departed");
        }

        long bookings = bookingRepository.countByFlightId(flight.getId());
        if (bookings >= flight.getAvailableSeats()) {
            throw new FlightException("No seats available");
        }

        User user = userRepository.findAll()
                .stream()
                .reduce((first, second) -> second)
                .orElseThrow(() -> new FlightException("User not found"));

        List<Booking> userBookings = bookingRepository.findByCustomerId(user.getId());

        for (Booking b : userBookings) {

            Date existingStart = b.getFlight().getEstDepartureTime();
            Date existingEnd = b.getFlight().getEstArrivalTime();

            if (flight.getEstDepartureTime().before(existingEnd) &&
                    flight.getEstArrivalTime().after(existingStart)) {

                throw new FlightException("Schedule conflict with another booking");
            }
        }


        Booking booking = new Booking();
        booking.setFlight(flight);
        booking.setCustomer(user);
        booking.setBookingDate(new Date());

        booking = bookingRepository.save(booking);
        generateBookingFile(booking);


        DtoCreateResponse response = new DtoCreateResponse();
        response.setId(booking.getId());
        response.setFlightId(flight.getId());
        response.setFlightNumber(flight.getFlightNumber());
        response.setAirlineName(flight.getAirlineName());
        response.setBookingDate(booking.getBookingDate());

        return response;
    }

    public DtoCreateResponse getBookingById(Long id) {

        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new FlightException("Booking not found"));

        DtoCreateResponse response = new DtoCreateResponse();
        response.setId(booking.getId());
        response.setBookingDate(booking.getBookingDate());

        response.setFlightId(booking.getFlight().getId());
        response.setFlightNumber(booking.getFlight().getFlightNumber());
        response.setAirlineName(booking.getFlight().getAirlineName());

        response.setCustomerId(booking.getCustomer().getId());
        response.setCustomerFirstName(booking.getCustomer().getFirstName());
        response.setCustomerLastName(booking.getCustomer().getLastName());

        response.setEstDepartureTime(booking.getFlight().getEstDepartureTime());
        response.setEstArrivalTime(booking.getFlight().getEstArrivalTime());

        return response;
    }
    private void generateBookingFile(Booking booking) {
        try {
            String fileName = "C:\\Users\\Pieri\\Downloads\\-cs2031-2026-1-week07-tester-main\\-cs2031-2026-1-week07-tester-main\\target\\flight_booking_email_" + booking.getId() + ".txt";

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSxxx");
            String bookingDateStr = booking.getBookingDate().toInstant()
                    .atOffset(java.time.ZoneOffset.UTC)
                    .format(formatter);

            String departureStr = booking.getFlight().getEstDepartureTime().toInstant()
                    .atOffset(java.time.ZoneOffset.UTC)
                    .format(formatter);

            String arrivalStr = booking.getFlight().getEstArrivalTime().toInstant()
                    .atOffset(java.time.ZoneOffset.UTC)
                    .format(formatter);

            String content =
                    "BOOKING CONFIRMATION\n" +
                            "----------------------\n" +
                            "Customer: " + booking.getCustomer().getFirstName() + " " +
                            booking.getCustomer().getLastName() + "\n" +
                            "Email: " + booking.getCustomer().getEmail() + "\n" +
                            "Flight Number: " + booking.getFlight().getFlightNumber() + "\n" +
                            "Airline: " + booking.getFlight().getAirlineName() + "\n" +
                            "estDepartureTime: " + departureStr + "\n" +
                            "estArrivalTime: " + arrivalStr + "\n" +
                            "booking Date: " + bookingDateStr + "\n";

            FileWriter writer = new FileWriter(fileName);
            writer.write(content);
            writer.close();
        } catch (IOException e) {
            throw new RuntimeException("Error generating booking file");
        }
    }
}