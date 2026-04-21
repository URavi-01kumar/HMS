package com.user.service.UserService.serviceImpl;

import com.user.service.UserService.entities.Hotel;
import com.user.service.UserService.entities.Rating;
import com.user.service.UserService.entities.User;
import com.user.service.UserService.exceptions.ResourceNotFoundException;
import com.user.service.UserService.external.HotelService;
import com.user.service.UserService.repositories.UserRepository;
import com.user.service.UserService.services.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RestTemplate restTemplate;


    private Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

    @Autowired
    private HotelService hotelService;

    @Override
    public User saveUser(User user) {

        String randomUserId = UUID.randomUUID().toString();
        user.setUserId(randomUserId);
        return userRepository.save(user);


    }

    @Override
    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    @Override
    public User getUser(String userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User with given id is not found on server !! :" + userId));
        // is exception ko hame globally handle karna padega

        //when fetch user by user Id the not  get any information about rating so for finding rating then we need to communicate from rating service
        //http://localhost:8083/ratings/user/aa88df45-7e1c-4623-8295-e28f133f4964

         Rating[] ratingsOfUser=  restTemplate.getForObject("http://RATING-SERVICE/ratings/user/"+user.getUserId(), Rating[].class);
         logger.info("{} ",ratingsOfUser);

         List<Rating> ratings= Arrays.stream(ratingsOfUser).toList();

         // this using restTemplate
//         List<Rating>RatingList= ratings.stream().map(rating -> {
//              //api call karte hai
//             ResponseEntity<Hotel> forEntity= restTemplate.getForEntity("http://HOTEL-SERVICE/hotels/"+rating.getHotelId(), Hotel.class);
//             Hotel hotel=forEntity.getBody();
//             logger.info("get status code {}",forEntity.getStatusCode());
//
//             rating.setHotel(hotel);
//              return  rating;  
//
//          }
        //Now using feignclient

        List<Rating>RatingList=ratings.stream().map(rating -> {
           Hotel hotel= hotelService.getHotel(rating.getHotelId());
           rating.setHotel(hotel);
           return rating;

        }

          ).collect(Collectors.toList());


         user.setRatings(RatingList);

        return user;
    }
}
