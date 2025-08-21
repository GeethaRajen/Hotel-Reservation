package com.geetha.application.dto;

import com.geetha.application.Status;
import java.time.LocalDate;
import java.util.List;

public record ReservationResponseDto(Integer reservationId,
                                     Integer hotelId,
                                     List<Integer> rooms,
                                     LocalDate checkinDate,
                                     LocalDate checkoutDate,
                                     Status status
                                     ) {
}
