package com.example.pc1.DTOFlight_CreateRequest;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DTOFlight_CreateRequest {
    @NotNull
    @NotEmpty
    private String airlineName;
    @NotNull
    @NotEmpty
    @Pattern(
            regexp ="^[A-Z]{2,3}[0-9]{3}$",
            message = "El FlightNumber debe tener 6 carácteres."
    )
    private String flightNumber;
    @NotNull
    private Date estDepartureTime;
    @NotNull
    private Date estArrivalTime;
    @NotNull
    @Min(value = 1, message = "Tiene que ser mayor o igual a 1.")
    private Integer availableSeats;
}
