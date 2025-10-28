package com.example.HotelService.services;

import com.example.HotelService.entities.Hotel;
import com.example.HotelService.exception.ResourceNotFoundException;
import com.example.HotelService.repositories.HotelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class HotelServiceImpl implements HotelService {
    @Autowired
    private HotelRepository hotelRepository;

    @Override
    public Hotel create(Hotel hotel) {
        String randomId = UUID.randomUUID().toString();
        hotel.setHotelId(randomId);
        Hotel saved = hotelRepository.save(hotel);
        return saved;
    }

    @Override
    public List<Hotel> getAll() {
        return hotelRepository.findAll();
    }

    @Override
    public Hotel getSingle(String id) {
        return hotelRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Hotel id is not available on server!!"));
    }

    @Override
    public Hotel update(Hotel hotel, String hotelId) {
        Hotel existingHotel = hotelRepository.findById(hotelId).orElseThrow(() -> new ResourceNotFoundException("Hotel id is not available on server!!"));
        existingHotel.setName(hotel.getName());
        existingHotel.setLocation(hotel.getLocation());
        existingHotel.setAbout(hotel.getAbout());
        return hotelRepository.save(existingHotel);
    }



    @Override
    public void delete(Hotel hotel) {
       hotelRepository.delete(hotel);
    }
}
