package com.example.hotelcodepdf.hotel.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name=" hotelBooking")
public class HotelBooking {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String guestName;
    private String hotelName;
    private String roomType;
    private int days;
    private double totalAmount;
    private boolean status;
}
