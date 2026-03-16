package com.example.hotel.Service.Service;

import com.example.hotel.Service.DTO.HotelDTO;
import com.example.hotel.Service.Entity.Hotel;
import com.example.hotel.Service.Exception.ResourceNotFoundException;
import com.example.hotel.Service.Repository.HotelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class HotelServiceImpl implements HotelService {

    @Autowired
    private HotelRepository hotelRepository;

    // ─── Helper: Entity → DTO ───────────────────────────────
    private HotelDTO mapToDTO(Hotel hotel) {
        HotelDTO dto = new HotelDTO();
        dto.setId(hotel.getId());
        dto.setName(hotel.getName());
        dto.setLocation(hotel.getLocation());
        dto.setAbout(hotel.getAbout());
        return dto;
    }

    @Override
    public HotelDTO create(HotelDTO hotelDTO) {
        Hotel hotel = new Hotel();
        // FIX: removed the redundant first setId()
        String randomId = UUID.randomUUID().toString();
        hotel.setId(randomId);
        hotel.setName(hotelDTO.getName());
        hotel.setLocation(hotelDTO.getLocation());
        hotel.setAbout(hotelDTO.getAbout());

        Hotel savedHotel = hotelRepository.save(hotel);

        // FIX: use savedHotel (the persisted entity) for the response
        return mapToDTO(savedHotel);
    }

    @Override
    public List<HotelDTO> getAll() {
        List<Hotel> hotels = hotelRepository.findAll();
        return hotels.stream()
                .map(this::mapToDTO)
                .toList();
    }

    @Override
    public HotelDTO getById(String id) {
        // FIX 1: added missing "new" keyword
        // FIX 2: convert Hotel entity to HotelDTO before returning
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Hotel with given id not found!!: " + id));
        return mapToDTO(hotel);
    }

    @Override
    public Hotel get(String id) {
        return hotelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Hotel with given id not found!!: " + id));
    }

    @Override
    public HotelDTO update(String id, HotelDTO hotelDTO) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Cannot update. Hotel not found with id: " + id));

        hotel.setName(hotelDTO.getName());
        hotel.setLocation(hotelDTO.getLocation());
        hotel.setAbout(hotelDTO.getAbout());

        Hotel updatedHotel = hotelRepository.save(hotel);
        return mapToDTO(updatedHotel);
    }

    @Override
    public HotelDTO delete(String id) {
        // FIX: deleteById() returns void, so convert BEFORE deleting
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Hotel with given id not found!!: " + id));

        hotelRepository.deleteById(id);

        return mapToDTO(hotel);   // return the deleted hotel's data
    }
}