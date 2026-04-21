package com.rating.ratingService.service;

import com.rating.ratingService.entities.Rating;

import java.util.List;

public interface RatingService {
    //create
    public Rating create(Rating rating);

    //getAll
    public List<Rating> getALlRating();


    //getById
    public List<Rating> getRatingsByUserId(String userId);

    public  Rating getRatingByHotelId(String hotelId);

}
