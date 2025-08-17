package com.geetha.domain.repository;

import com.geetha.domain.entity.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HotelRepository extends JpaRepository<Hotel, Integer> {
    //Add hotel - save()
    //Get hotel by Id - findById()
    //Get All hotels - findAll()
}