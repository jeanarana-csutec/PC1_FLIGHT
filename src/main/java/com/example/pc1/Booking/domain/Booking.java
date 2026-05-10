package com.example.pc1.Booking.domain;

import com.example.pc1.Flight.domain.Flight;
import com.example.pc1.User.domain.User;
import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "booking")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Flight flight;

    @ManyToOne
    private User customer;

    private Date bookingDate;
}