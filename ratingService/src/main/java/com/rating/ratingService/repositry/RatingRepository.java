package com.rating.ratingService.repositry;

import com.rating.ratingService.entities.Rating;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RatingRepository extends JpaRepository<Rating, String> {
   List<Rating> findRatingByUserId(String userId);
    Rating findRatingByHotelId(String hotelId);
}
