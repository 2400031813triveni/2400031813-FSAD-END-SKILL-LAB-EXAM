package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;
import com.klef.fsad.exam.model.Hotel;
import com.klef.fsad.exam.repository.HotelRepository;

@Service
public class HotelService {

    @Autowired
    private HotelRepository repository;

    // ADD HOTEL (POST)
    public Hotel addHotel(Hotel hotel) {
        if (hotel.getHotelId() == null) {
            throw new RuntimeException("Hotel ID must not be null");
        }
        return repository.save(hotel);
    }

    // UPDATE HOTEL (PUT)
    public Hotel updateHotel(Integer id, Hotel hotelDetails) {
        Optional<Hotel> optional = repository.findById(id);

        if (optional.isPresent()) {
            Hotel hotel = optional.get();

            hotel.setName(hotelDetails.getName());
            hotel.setDate(hotelDetails.getDate());
            hotel.setStatus(hotelDetails.getStatus());
            hotel.setLocation(hotelDetails.getLocation());
            hotel.setPrice(hotelDetails.getPrice());

            return repository.save(hotel);
        } else {
            throw new RuntimeException("Hotel not found with ID: " + id);
        }
    }
}