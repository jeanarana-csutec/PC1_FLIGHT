package com.example.pc1.Booking.aplication;

import com.example.pc1.Booking.domain.BookingService;
import com.example.pc1.Booking.domain.DtoCreateRequest;
import com.example.pc1.Booking.domain.DtoCreateResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/flights")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;
    @PostMapping("/book")
    public ResponseEntity<DtoCreateResponse> createBooking(
            @RequestBody DtoCreateRequest request
    ) {
        return ResponseEntity.ok(bookingService.createBooking(request));
    }
    @GetMapping("/book/{id}")
    public ResponseEntity<DtoCreateResponse> getBookingById(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(
                bookingService.getBookingById(id)
        );
    }
}