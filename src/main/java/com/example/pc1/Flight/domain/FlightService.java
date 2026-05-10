package com.example.pc1.Flight.domain;

import com.example.pc1.DTOFlight_CreateResponse.DTOFlight_CreateResponse;
import com.example.pc1.DTOFlight_CreateRequest.DTOFlight_CreateRequest;
import com.example.pc1.DTOFlight_SearchRequest.DtoSearchRequest;
import com.example.pc1.DTOFlight_SearchResponse.DtoSearchResponse;
import com.example.pc1.Exceptions.FlightException;
import com.example.pc1.Flight.CreateManyFlightsRequest;
import com.example.pc1.Flight.infrastructure.FlightRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FlightService {
    private final ModelMapper modelMapper;
    private final FlightRepository flightRepository;

    public DTOFlight_CreateResponse createFlight (DTOFlight_CreateRequest DTO_RE){
        Flight flight = modelMapper.map(DTO_RE, Flight.class);
        Date salida = flight.getEstDepartureTime();
        Date llegada = flight.getEstArrivalTime();
        if (!llegada.after(salida)){
            throw new FlightException(
                    "Hora no permitida."
            );
        }
        if(flightRepository.existsByFlightNumber(flight.getFlightNumber())){
            throw new FlightException("Ya existe");
        }
        flight = flightRepository.save(flight);
        return modelMapper.map(flight,DTOFlight_CreateResponse.class);
    }
    public List<DtoSearchResponse> searchFlights(DtoSearchRequest request) {

        List<Flight> flights = flightRepository.findAll();

        return flights.stream()
                .filter(f -> request.getFlightNumber() == null ||
                        f.getFlightNumber().toLowerCase()
                                .contains(request.getFlightNumber().toLowerCase()))

                .filter(f -> request.getAirlineName() == null ||
                        f.getAirlineName().toLowerCase()
                                .contains(request.getAirlineName().toLowerCase()))

                .filter(f -> request.getStartDate() == null ||
                        !f.getEstDepartureTime().before(request.getStartDate()))

                .filter(f -> request.getEndDate() == null ||
                        !f.getEstDepartureTime().after(request.getEndDate()))

                .map(f -> modelMapper.map(f, DtoSearchResponse.class))
                .toList();
    }
    public void createManyFlights(CreateManyFlightsRequest request) {

        for (DTOFlight_CreateRequest dto : request.getInputs()) {

            Flight flight = new Flight();
            flight.setAirlineName(dto.getAirlineName());
            flight.setFlightNumber(dto.getFlightNumber());
            flight.setEstDepartureTime(dto.getEstDepartureTime());
            flight.setEstArrivalTime(dto.getEstArrivalTime());
            flight.setAvailableSeats(dto.getAvailableSeats());

            flightRepository.save(flight);
        }
    }
}
