package com.example.pc1.Booking.domain;

import lombok.*;

import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DtoCreateResponse {

    private Long id;
    private Date bookingDate;

    private Long flightId;
    private String flightNumber;
    private String airlineName;
    private Long customerId;
    private String customerFirstName;
    private String customerLastName;
    private Date estDepartureTime;
    private Date estArrivalTime;
}