package com.hotel.hotelService.serviceImpl;

import com.hotel.hotelService.entities.Hotel;
import com.hotel.hotelService.exceptions.ResourceNotFoundException.ResourceNotFoundException;
import com.hotel.hotelService.repositories.HotelRepository;
import com.hotel.hotelService.services.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class HotelServiceImpl implements HotelService {
    @Autowired
    private HotelRepository hotelRepository;


    @Override
    public Hotel createHotel(Hotel hotel) {
        String randomUID=UUID.randomUUID().toString();
        hotel.setId(randomUID);
      Hotel hotel1=hotelRepository.save(hotel);
        return hotel1;
    }

    @Override
    public List<Hotel> getALlHotel() {
       List<Hotel>hotels= hotelRepository.findAll();
        return hotels;
    }

    @Override
    public Hotel getById(String id) {
        Hotel hotel1=hotelRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Not found Hotel with given id"+ id));
        return hotel1;
    }
}
