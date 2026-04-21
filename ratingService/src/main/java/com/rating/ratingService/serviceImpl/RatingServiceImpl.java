package com.rating.ratingService.serviceImpl;

import com.rating.ratingService.entities.Rating;
import com.rating.ratingService.repositry.RatingRepository;
import com.rating.ratingService.service.RatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class RatingServiceImpl implements RatingService {
    @Autowired
    private RatingRepository ratingRepository;
    @Override
    public Rating create(Rating rating) {
        String randomratingId=UUID.randomUUID().toString();
        rating.setRatingId(randomratingId);

       Rating rating1= ratingRepository.save(rating);
        return rating1;
    }

    @Override
    public List<Rating> getALlRating() {
        return ratingRepository.findAll();
    }

    @Override
    public List<Rating> getRatingsByUserId(String userId) {
        return ratingRepository.findRatingByUserId(userId);
    }



    @Override
    public Rating getRatingByHotelId(String hotelId) {
        Rating rating1= ratingRepository.findRatingByHotelId(hotelId);
        return rating1;
    }
}
