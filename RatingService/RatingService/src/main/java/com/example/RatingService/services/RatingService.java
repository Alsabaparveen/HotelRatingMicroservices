package com.example.RatingService.services;

import com.example.RatingService.entities.Rating;

import java.util.List;

public interface RatingService {
    Rating create(Rating rating);
    List<Rating> getAllRatings();
    Rating getRatingByRatingId(int rateId);
    List<Rating>getRatingByUserId(String userId);
    List<Rating>getRatingByHotelId(String hotelId);
    Rating updateRating(Rating rating,int ratingId);
    void deleteRating(int rateId);
}
