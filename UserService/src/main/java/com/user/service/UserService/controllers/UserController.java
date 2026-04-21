package com.user.service.UserService.controllers;

import com.user.service.UserService.entities.User;
import com.user.service.UserService.serviceImpl.UserServiceImpl;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserServiceImpl userServiceImpl;
    private Logger logger = LoggerFactory.getLogger(UserController.class);

    @PostMapping
    public ResponseEntity<User> createUser (@RequestBody  User user){
       User user1= userServiceImpl.saveUser(user);
     return ResponseEntity.status(HttpStatus.CREATED).body(user1);
//        return new ResponseEntity<User> (HttpStatus.CREATED);
    }

    //Get single user

    //we need to add here Circute breaker because this service is depends on anthor service

//    @CircuitBreaker(name="ratingHotelBreaker", fallbackMethod = "ratingHotelFallBack")
//    @GetMapping(path="/{userId}")
//    public ResponseEntity<User> getSingleUser( @PathVariable String userId){
//       User user1= userServiceImpl.getUser(userId);

//        return ResponseEntity.ok(user1);
//    }

    //now here add retry


    int retryCount=1;
    //
    // @Retry(name="ratingHotelService", fallbackMethod = "ratingHotelFallBack")

    @RateLimiter(name="userRateLimiter", fallbackMethod = "ratingHotelFallBack")
    @GetMapping(path="/{userId}")
    public ResponseEntity<User> getSingleUser( @PathVariable String userId){
        logger.info("Get single user Handler: UserController");
        logger.info("RetryCount : {}", retryCount);
        retryCount++;
        User user1= userServiceImpl.getUser(userId);

        return ResponseEntity.ok(user1);
    }





    //Now creating fallBack method  when service is down this is run
    public ResponseEntity<User> ratingHotelFallBack(String userId, Exception ex){
        logger.info("FallBack is excuted b" +
                "ecause service is down :{} ", ex.getMessage());

        User user = new User();
        user.setEmail("dummay@gmail.com");
        user.setName("dummy");
        user.setAbout("This User is dummy because some Service is down");
        user.setUserId("1234");

        return  new ResponseEntity<>(user,HttpStatus.OK);
    }
    //get all users
    @GetMapping()
    public ResponseEntity<List<User>> getAllUser(){
       List<User> users= userServiceImpl.getAllUser();
       //return  new ResponseEntity<List<User>>(HttpStatus.OK);
        return ResponseEntity.ok(users);
    }
}
