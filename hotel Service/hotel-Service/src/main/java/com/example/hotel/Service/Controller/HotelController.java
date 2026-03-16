package com.example.hotel.Service.Controller;

import com.example.hotel.Service.DTO.HotelDTO;
import com.example.hotel.Service.Service.HotelService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hotels")
public class HotelController {

    private final HotelService hotelService;

    public HotelController(HotelService hotelService) {
        this.hotelService = hotelService;
    }

    @PostMapping
    public ResponseEntity<HotelDTO> create(@Valid @RequestBody HotelDTO hotelDTO) {
        HotelDTO createdHotel = hotelService.create(hotelDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdHotel);
    }

    @GetMapping
    public ResponseEntity<List<HotelDTO>> getAll() {
        List<HotelDTO> hotelDTO = hotelService.getAll();
        return ResponseEntity.ok(hotelDTO);
    }

    // ✅ FIX 1: "/{id}" instead of "{/id}"
    // ✅ FIX 2: ResponseEntity<HotelDTO> instead of ResponseEntity<String>
    // ✅ FIX 3: Return the HotelDTO object, not just the id
    @GetMapping("/{id}")
    public ResponseEntity<HotelDTO> getById(@PathVariable String id) {
        HotelDTO hotelDTO = hotelService.getById(id);
        return ResponseEntity.ok(hotelDTO);
    }

    @PutMapping("/{id}")
    public ResponseEntity<HotelDTO> update(@PathVariable String id, @Valid @RequestBody HotelDTO hotelDTO) {
        HotelDTO updateHotel = hotelService.update(id, hotelDTO);
        return ResponseEntity.ok(updateHotel);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<HotelDTO> delete(@PathVariable String id) {
        HotelDTO deleteHotel = hotelService.delete(id);
        return ResponseEntity.ok(deleteHotel);
    }
}