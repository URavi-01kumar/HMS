package com.rating.ratingService.controller;

import com.rating.ratingService.entities.Rating;
import com.rating.ratingService.serviceImpl.RatingServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ratings")
public class RatingController {

    @Autowired
    private RatingServiceImpl ratingServiceimpl;

    @PostMapping
    public ResponseEntity<Rating> create (@RequestBody Rating rating){
       Rating rating1= ratingServiceimpl.create(rating);
       return ResponseEntity.status(HttpStatus.CREATED).body(rating1);
    }

    @GetMapping
    public  ResponseEntity<List<Rating>> getAllRating(){
      List<Rating>ratings= ratingServiceimpl.getALlRating();
      return  ResponseEntity.status(HttpStatus.OK).body(ratings);
    }

//    @GetMapping("/user/{userId}")
//    public  ResponseEntity<Rating> getRatingUserId( @PathVariable String userId){
//       Rating rating1=  ratingServiceimpl.getRatingByUserId(userId);
//        return  ResponseEntity.status(HttpStatus.OK).body(rating1);
//    }
@GetMapping("/user/{userId}")
public ResponseEntity<List<Rating>> getRatingUserId(@PathVariable String userId) {
    List<Rating> ratings = ratingServiceimpl.getRatingsByUserId(userId);  // Return a list
    return ResponseEntity.status(HttpStatus.OK).body(ratings);
}

    @GetMapping("/hotel/{hotelId}")
    public  ResponseEntity<Rating> getRatingHotelId(@PathVariable String hotelId){
        Rating rating1=  ratingServiceimpl.getRatingByHotelId(hotelId);
        return  ResponseEntity.status(HttpStatus.OK).body(rating1);
    }
}
