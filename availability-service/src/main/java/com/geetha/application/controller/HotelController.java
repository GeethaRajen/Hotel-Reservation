package com.geetha.application.controller;

import com.geetha.application.dto.HotelRequestDto;
import com.geetha.application.dto.HotelResponseDto;
import com.geetha.domain.service.HotelService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/v1/hotels")
public class HotelController {

    private final HotelService hotelService;

    public HotelController(HotelService hotelService){
        this.hotelService = hotelService;
    }

    @PostMapping
    public ResponseEntity<HotelResponseDto> addHotel(@RequestBody @Valid HotelRequestDto hotelRequestDto){
        log.info("Create new hotel {}", hotelRequestDto);
        return new ResponseEntity<>(hotelService.addHotel(hotelRequestDto), HttpStatus.CREATED);
    }

    @GetMapping("{id}")
    public ResponseEntity<HotelResponseDto> getHotel(@PathVariable("id") int hotelId){
        log.info("Get hotel for id {}",hotelId);
        return new ResponseEntity<>(hotelService.getHotel(hotelId),HttpStatus.FOUND);
    }

    @GetMapping
    public ResponseEntity<List<HotelResponseDto>> getAllHotels(){
        log.info("Get all hotels");
        return new ResponseEntity<>(hotelService.getAllHotels(),HttpStatus.OK);
    }
}