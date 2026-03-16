package com.example.hotel.Service.Service;

import com.example.hotel.Service.DTO.HotelDTO;
import com.example.hotel.Service.Entity.Hotel;

import java.util.List;

public interface HotelService {

    // Create a new hotel
    HotelDTO create(HotelDTO hotelDTO);

    // Get all hotels
    List<HotelDTO> getAll();

    // Get a single hotel by ID
    Hotel get(String id);

    // Update hotel details
    HotelDTO update(String id, HotelDTO hotelDTO);

    // Delete a hotel by ID
    HotelDTO delete(String id);

    HotelDTO getById(String id);
}