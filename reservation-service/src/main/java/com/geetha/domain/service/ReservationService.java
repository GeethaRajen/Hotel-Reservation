package com.geetha.domain.service;

import com.geetha.application.dto.ReservationRequestDto;
import com.geetha.application.dto.ReservationResponseDto;

import java.util.List;

public interface ReservationService {

    ReservationResponseDto addRoomReservation(ReservationRequestDto dto);

    void cancelReservation(Integer reservationId);

    List<ReservationResponseDto> getActiveReservations(Integer hotelId);

    ReservationResponseDto getReservationDetails(Integer reservationId);
}
