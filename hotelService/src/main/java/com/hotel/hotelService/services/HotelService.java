package com.hotel.hotelService.services;

import com.hotel.hotelService.entities.Hotel;

import java.util.List;

public interface HotelService {
    //create
    public Hotel createHotel (Hotel hotel);

    //get All Hotel
    public List<Hotel> getALlHotel();

    //Get single hotel
    public Hotel getById(String id);

    //delete hotel
    //update hotel
}
