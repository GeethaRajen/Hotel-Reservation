package com.geetha.domain.service;

import com.geetha.application.dto.HotelDto;
import com.geetha.application.mapper.CommonMapper;
import com.geetha.domain.entity.Hotel;
import com.geetha.domain.repository.HotelRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class HotelServiceImpl implements HotelService {

    private final HotelRepository repository;

    public HotelServiceImpl(HotelRepository repository) {
        this.repository = repository;
    }

    @Override
    public HotelDto addHotel(HotelDto dto) {
        log.info("Adding new Hotel {}", dto);
        return CommonMapper.toHotelDto(
                repository.save(
                        CommonMapper.toHotelEntity(dto)));
    }

    @Override
    public HotelDto getHotel(Integer hotelId) {
        log.info("Getting hotel details for hotel id {}", hotelId);
        Hotel hotel = repository.getReferenceById(hotelId);
//        if(hotel == null) throw new RuntimeException("Hotel not found for the id "+hotelId);
        return CommonMapper.toHotelDto(hotel);
    }

    @Override
    public List<HotelDto> getAllHotels() {
        log.info("Getting all hotels");
        return repository.findAll().stream().map(CommonMapper::toHotelDto).toList();
    }
}