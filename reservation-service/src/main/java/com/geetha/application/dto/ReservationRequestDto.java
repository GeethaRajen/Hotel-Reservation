package com.geetha.application.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record ReservationRequestDto(
                                    @NotNull(message = "Provide the Hotel id")
                                    Integer hotelId,
                                    @Size(min=1, message = "Atleast one room should be selected")
                                    List<Integer> rooms,
                                    /*@NotNull
                                    Status status,*/
                                    @NotNull
                                    Integer noOfDays) {
}