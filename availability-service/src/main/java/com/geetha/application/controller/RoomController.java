package com.geetha.application.controller;

import com.geetha.application.dto.RoomDto;
import com.geetha.domain.service.RoomService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/rooms")
public class RoomController {
    RoomService roomService;

    public RoomController(RoomService roomService){
        this.roomService = roomService;
    }

    @GetMapping("hotel/{id}")
    public ResponseEntity<List<RoomDto>> getRoomsByHotelId(@PathVariable("id") Integer hotelId) {
        List<RoomDto> roomsDtoList = roomService.getRoomsByHotelId(hotelId);
        return new ResponseEntity<>(roomsDtoList,
                        roomsDtoList.isEmpty() ? HttpStatus.NOT_FOUND : HttpStatus.FOUND);
    }

    @GetMapping("hotel/{id}/{status}")
    public ResponseEntity<List<RoomDto>> getRoomsByAvailability(
            @PathVariable("id") Integer hotelId,
            @PathVariable("status") boolean isAvailable) {
        List<RoomDto> roomsDtoList = roomService.getRoomsByAvailability(hotelId, isAvailable);
        return new ResponseEntity<>(roomsDtoList,
                            roomsDtoList.isEmpty() ? HttpStatus.NOT_FOUND:HttpStatus.FOUND);
    }

    @PostMapping
    public ResponseEntity<RoomDto> addRoom(@RequestBody @Valid RoomDto dto) {
        return new ResponseEntity<>(roomService.addRoom(dto),HttpStatus.CREATED);
    }

    @PatchMapping
    public ResponseEntity<HttpStatus> updateRoomAvailability(@RequestBody @Valid RoomDto dto){
        roomService.updateRoomAvailability(dto);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}