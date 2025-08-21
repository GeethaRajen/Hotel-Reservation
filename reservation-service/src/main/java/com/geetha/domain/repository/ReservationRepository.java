package com.geetha.domain.repository;

import com.geetha.application.Status;
import com.geetha.domain.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Integer> {

    @Modifying
    @Query("UPDATE Reservation r SET r.status = :status WHERE r.reservationId = :reservationId")
    void updateReservationStatus(@Param("reservationId") Integer reservationId,
                                 @Param("status") Status status);

    List<Reservation> findAllByStatusAndHotelId(Status status, Integer hotelId);
}