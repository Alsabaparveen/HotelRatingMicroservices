package com.example.RatingService.controllers;


import com.example.RatingService.entities.Rating;
import com.example.RatingService.services.RatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ratings")
public class RatingController {
     @Autowired
    private RatingService ratingService;

     @PostMapping
    public ResponseEntity<Rating> create(@RequestBody Rating rating){
         return ResponseEntity.status(HttpStatus.CREATED).body(ratingService.create(rating));
     }
     @GetMapping
    public ResponseEntity<List<Rating>>getAll(){
         return ResponseEntity.ok(ratingService.getAllRatings());
     }
    @GetMapping("/{rateId}")
    public ResponseEntity<Rating>getRatingById(@PathVariable int rateId){
        return ResponseEntity.ok(ratingService.getRatingByRatingId(rateId));
    }
    @GetMapping("/hotels/{hotelId}")
    public ResponseEntity<List<Rating>>getRatingByHotelId(@PathVariable String hotelId){
        return ResponseEntity.ok(ratingService.getRatingByHotelId(hotelId));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Rating>>etRatingByUserId(@PathVariable String userId){
        return ResponseEntity.ok(ratingService.getRatingByUserId(userId));
    }
    @PutMapping("/{rateId}")
    public ResponseEntity<Rating>updateRating(@PathVariable int rateId,@RequestBody Rating rating){
         return ResponseEntity.ok(ratingService.updateRating(rating,rateId));
    }
    @DeleteMapping("/{rateId}")
    public void delete(@PathVariable int rateId){
         ratingService.deleteRating(rateId);
    }

}
