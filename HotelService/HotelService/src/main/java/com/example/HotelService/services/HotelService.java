package com.example.HotelService.services;

import com.example.HotelService.entities.Hotel;

import java.util.List;

public interface HotelService {

     Hotel create(Hotel hotel);
     List<Hotel>getAll();
     Hotel getSingle(String id);
     Hotel update(Hotel hotel,String id);
     void delete(Hotel hotel);
}
