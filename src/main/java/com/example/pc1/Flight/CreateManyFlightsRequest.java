package com.example.pc1.Flight;

import com.example.pc1.DTOFlight_CreateRequest.DTOFlight_CreateRequest;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Getter
@Setter
@AllArgsConstructor
public class CreateManyFlightsRequest {
    private List<DTOFlight_CreateRequest> inputs;
}
