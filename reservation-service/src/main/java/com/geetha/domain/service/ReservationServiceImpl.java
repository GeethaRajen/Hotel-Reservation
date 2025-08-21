package com.geetha.domain.service;

import com.geetha.application.Status;
import com.geetha.application.dto.ReservationRequestDto;
import com.geetha.application.dto.ReservationResponseDto;
import com.geetha.application.mapper.ReservationMapper;
import com.geetha.domain.entity.Reservation;
import com.geetha.domain.repository.ReservationRepository;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.common.errors.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class ReservationServiceImpl implements ReservationService {

    private final ReservationRepository repository;

    public ReservationServiceImpl(ReservationRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional
    public ReservationResponseDto addRoomReservation(ReservationRequestDto dto) {
        Reservation reservation = ReservationMapper.toEntity(dto);
        reservation.setStatus(Status.BOOKED);
        log.info("Booking Hotel room {}", reservation);
        Reservation newReservation = repository.save(reservation);
                //Send room reserved message
        return ReservationMapper.toDto(
                newReservation);
    }

    @Override
    @Transactional
    public void cancelReservation(Integer reservationId) {
        log.info("Cancelling room reservation with id {}", reservationId);
        repository.updateReservationStatus(reservationId, Status.CANCELLED);
        //send room available message
    }

    @Override
    public List<ReservationResponseDto> getActiveReservations(Integer hotelId) {
        log.info("Getting list of 'Booked' Reservations for Hotel {}", hotelId);
        List<Reservation> reservationList = repository.findAllByStatusAndHotelId(Status.BOOKED, hotelId);
        return reservationList.stream().map(ReservationMapper::toDto).toList();
    }

    @Override
    public ReservationResponseDto getReservationDetails(Integer reservationId) {
        log.info("Getting Reservation details for id {}",reservationId);
        Reservation reservation = repository.findById(reservationId).orElseThrow(() ->
                new ResourceNotFoundException("Reservation not found for the id "+reservationId));
        return ReservationMapper.toDto(reservation);
    }

}