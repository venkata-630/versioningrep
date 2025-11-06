package com.example.hotelcodepdf.hotel.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor

public class BookingRequestDTO {

    private String guestName;
    private  String hotelName;
    private  String roomType;
    private  int days;



    public BookingRequestDTO(Long id, String guestName, String hotelName, String roomType, int days, double totalAmount, String sucess) {

    }
}
