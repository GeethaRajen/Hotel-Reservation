package com.geetha.domain.entity;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class RoomId {
    private Integer roomNo;
    private Integer hotelId;

//    @ManyToOne
//    @JoinColumn(name = "hotel_id")
//    private Hotel hotel;
}