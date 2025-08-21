package com.geetha.application.mapper;

import com.geetha.application.dto.ReservationRequestDto;
import com.geetha.application.dto.ReservationResponseDto;
import com.geetha.domain.entity.Reservation;

import java.time.LocalDate;

public final class ReservationMapper {

    public static Reservation toEntity(ReservationRequestDto dto) {
        Reservation reservation = new Reservation();
        reservation.setHotelId(dto.hotelId());
        reservation.setRooms(dto.rooms());
//        reservation.setStatus(dto.status());
        LocalDate today = LocalDate.now();
        reservation.setCheckinDate(today);
        reservation.setCheckoutDate(today.plusDays(dto.noOfDays()));

        return reservation;
    }

    public static ReservationResponseDto toDto(Reservation reservation) {
        return new ReservationResponseDto(
                reservation.getReservationId(),
                reservation.getHotelId(),
                reservation.getRooms(),
                reservation.getCheckinDate(),
                reservation.getCheckoutDate(),
                reservation.getStatus()
        );
    }
}