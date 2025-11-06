package com.example.hotelcodepdf.hotel.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookingResponseDTO {
    private  Long bookingId;
    private  String guestName;
    private  String hotelName;
    private String roomType;
    private int days;
    private  double totalAmount;
    private  boolean status;

}
