package com.geetha.application.controller;

import com.geetha.application.dto.HotelDto;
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
    public ResponseEntity<HotelDto> addHotel(@RequestBody @Valid HotelDto hotelDto){
        log.info("Create new hotel {}",hotelDto);
        return new ResponseEntity<>(hotelService.addHotel(hotelDto), HttpStatus.CREATED);
    }

    @GetMapping("{id}")
    public ResponseEntity<HotelDto> getHotel(@PathVariable("id") int hotelId){
        log.info("Get hotel for id {}",hotelId);
        return new ResponseEntity<>(hotelService.getHotel(hotelId),HttpStatus.FOUND);
    }

    @GetMapping
    public ResponseEntity<List<HotelDto>> getAllHotels(){
        log.info("Get all hotels");
        return new ResponseEntity<>(hotelService.getAllHotels(),HttpStatus.OK);
    }
}