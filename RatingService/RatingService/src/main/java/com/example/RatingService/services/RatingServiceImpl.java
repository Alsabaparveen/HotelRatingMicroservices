package com.example.RatingService.services;

import com.example.RatingService.entities.Rating;
import com.example.RatingService.exception.ResourceNotFoundException;
import com.example.RatingService.repositories.RatingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RatingServiceImpl implements RatingService{
    @Autowired
    private RatingRepository ratingRepository;
    @Override
    public Rating create(Rating rating) {
        return ratingRepository.save(rating);
    }

    @Override
    public List<Rating> getAllRatings() {
        return ratingRepository.findAll();
    }

    @Override
    public Rating getRatingByRatingId(int rateId) {
        return ratingRepository.findById(rateId).orElseThrow(()->new ResourceNotFoundException("Rating Id is available on server!!"+rateId));
    }

    @Override
    public List<Rating> getRatingByUserId(String userId) {
        return ratingRepository.findByUserId(userId);
    }

    @Override
    public List<Rating> getRatingByHotelId(String hotelId) {
        return ratingRepository.findByHotelId(hotelId);
    }

    @Override
    public Rating updateRating(Rating rating, int ratingId) {
        Rating existingId = ratingRepository.findById(ratingId).orElseThrow(() -> new ResourceNotFoundException("Rating Id is available on server!!" + ratingId));
        existingId.setRating(rating.getRating());
        existingId.setFeedback(rating.getFeedback());
        return ratingRepository.save(existingId);
    }


    @Override
    public void deleteRating(int rateId) {
      ratingRepository.deleteById(rateId);
    }
}
