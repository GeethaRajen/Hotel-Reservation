package com.geetha.domain.entity;

import com.geetha.application.Status;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
@Entity
public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer reservationId;

    private Integer hotelId;

    @ElementCollection
    private List<Integer> rooms;

    private LocalDate checkinDate;

    private LocalDate checkoutDate;

    @Enumerated(EnumType.STRING)
    private Status status;
}
