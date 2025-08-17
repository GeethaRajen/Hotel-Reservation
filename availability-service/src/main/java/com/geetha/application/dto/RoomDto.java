package com.geetha.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RoomDto (
        @NotNull
        Integer roomNo,
        @NotNull
        Integer hotelId,
        boolean isAvailable) { }