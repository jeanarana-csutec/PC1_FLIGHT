package com.example.pc1.Flight.aplication;

import com.example.pc1.DTOFlight_CreateRequest.DTOFlight_CreateRequest;
import com.example.pc1.DTOFlight_CreateResponse.DTOFlight_CreateResponse;
import com.example.pc1.DTOFlight_SearchRequest.DtoSearchRequest;
import com.example.pc1.DTOFlight_SearchResponse.DtoSearchResponse;
import com.example.pc1.Flight.CreateManyFlightsRequest;
import com.example.pc1.Flight.domain.FlightService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.*;

import java.util.List;

@RestController
@RequestMapping("/flights")
@RequiredArgsConstructor
public class FlightController {
    private final FlightService fservice;
    @PostMapping("/create")
    public ResponseEntity<DTOFlight_CreateResponse> createFlight (@Valid @RequestBody DTOFlight_CreateRequest dto){
        return new ResponseEntity<>(fservice.createFlight(dto),HttpStatus.CREATED);
    }
    @PostMapping("/create-many")
    public ResponseEntity<Void> createManyFlights(
            @RequestBody CreateManyFlightsRequest request
    ) {
        fservice.createManyFlights(request);
        return ResponseEntity.status(201).build();
    }
    @GetMapping("/search")
    public ResponseEntity<List<DtoSearchResponse>> searchFlights(
            @ModelAttribute DtoSearchRequest request
    ) {
        return ResponseEntity.ok(
                fservice.searchFlights(request)
        );
    }
}
