package com.example.HotelService.controllers;

import com.example.HotelService.entities.Hotel;
import com.example.HotelService.services.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hotels")
public class HotelController {

    @Autowired
    private HotelService hotelService;
    @PostMapping
    public ResponseEntity<Hotel>createHotel(@RequestBody Hotel hotel){
        return ResponseEntity.status(HttpStatus.CREATED).body(hotelService.create(hotel));
    }
    @GetMapping("/{hotelId}")
    public ResponseEntity<Hotel>createHotel(@PathVariable String hotelId){
        return ResponseEntity.status(HttpStatus.OK).body(hotelService.getSingle(hotelId));
    }


    @GetMapping
    public ResponseEntity<List<Hotel>>getAllHotel(){
        return ResponseEntity.ok(hotelService.getAll());
    }
    @PutMapping("/{hotelId}")
    public ResponseEntity<Hotel>updateHotel(@RequestBody Hotel hotel,@PathVariable String hotelId){
        return ResponseEntity.status(HttpStatus.CREATED).body(hotelService.update(hotel,hotelId));
    }
    @DeleteMapping
    public void deleteHotel(@RequestBody Hotel hotel){
        hotelService.delete(hotel);
    }
}
