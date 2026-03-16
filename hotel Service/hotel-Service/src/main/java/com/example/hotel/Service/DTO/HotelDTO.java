package com.example.hotel.Service.DTO;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HotelDTO {

    private String id;

    @NotBlank(message = "Hotel name cannot be empty")
    @Size(min = 3, message = "Hotel name must have at least 3 characters")
    private String name;

    @NotBlank(message = "Location is required")
    private String location;

    private String about;
}