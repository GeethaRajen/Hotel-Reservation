package com.geetha.domain.service;

import com.geetha.application.dto.HotelRequestDto;
import com.geetha.application.dto.HotelResponseDto;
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
    public HotelResponseDto addHotel(HotelRequestDto dto) {
        log.info("Adding new Hotel {}", dto);
        return CommonMapper.toHotelDto(
                repository.save(
                        CommonMapper.requestDtoToHotelEntity(dto)));
    }

    @Override
    public HotelResponseDto getHotel(Integer hotelId) {
        log.info("Getting hotel details for hotel id {}", hotelId);
        Hotel hotel = repository.findById(hotelId).orElse(null);
        if(hotel == null) throw new RuntimeException("Hotel not found for the id "+hotelId);
        return CommonMapper.toHotelDto(hotel);
    }

    @Override
    public List<HotelResponseDto> getAllHotels() {
        log.info("Getting all hotels");
        return repository.findAll().stream().map(CommonMapper::toHotelDto).toList();
    }
}