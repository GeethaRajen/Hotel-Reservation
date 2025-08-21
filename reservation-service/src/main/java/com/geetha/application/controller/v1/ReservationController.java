package com.geetha.application.controller.v1;

import com.geetha.application.dto.ReservationRequestDto;
import com.geetha.application.dto.ReservationResponseDto;
import com.geetha.domain.service.ReservationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/reservations")
public class ReservationController {

    private final ReservationService service;

    public ReservationController(ReservationService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ReservationResponseDto> addRoomReservation(@RequestBody @Valid ReservationRequestDto dto) {
        return new ResponseEntity<>(service.addRoomReservation(dto), HttpStatus.CREATED);
    }

    @PatchMapping("{id}")
    public ResponseEntity<HttpStatus> cancelReservation(@PathVariable("id") Integer reservationId) {
        service.cancelReservation(reservationId);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping("/hotel/{hotelId}")
    public ResponseEntity<List<ReservationResponseDto>> getActiveReservations(@PathVariable Integer hotelId) {
        return new ResponseEntity<>(service.getActiveReservations(hotelId), HttpStatus.OK);
    }

    @GetMapping("{id}")
    public ResponseEntity<ReservationResponseDto> getReservationDetails(Integer reservationId) {
        return new ResponseEntity<>(service.getReservationDetails(reservationId), HttpStatus.FOUND);
    }
}
