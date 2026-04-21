package com.hotel.hotelService.controller;

import com.hotel.hotelService.entities.Hotel;
import com.hotel.hotelService.serviceImpl.HotelServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hotels")
public class HotelController  {

    @Autowired
    private HotelServiceImpl hotelServiceImpl;

    @PostMapping
    public ResponseEntity<Hotel>createHotel( @RequestBody Hotel hotel){
      Hotel hotel1=  this.hotelServiceImpl.createHotel(hotel);
//      return new ResponseEntity<Hotel>(HttpStatus.CREATED);
        return ResponseEntity.status(HttpStatus.CREATED).body(hotel);

    }

    @GetMapping
    public ResponseEntity<List<Hotel>> geAllHotels(){
       List<Hotel> hotels= this.hotelServiceImpl.getALlHotel();
        return ResponseEntity.ok(hotels);
    }

    @GetMapping("/{hotelId}")
    public ResponseEntity<Hotel> getSingleHotel(@PathVariable String hotelId){
       Hotel hotel1= this.hotelServiceImpl.getById(hotelId);
//       return new ResponseEntity<>(HttpStatus.OK);
        return ResponseEntity.ok(hotel1);
    }
}
