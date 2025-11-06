package com.example.hotelcodepdf.hotel.repository;

import com.example.hotelcodepdf.hotel.entity.HotelBooking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HotelBookingRepository extends JpaRepository<HotelBooking,Long> {

    List<HotelBooking> findByGuestName(String guestName);
    List<HotelBooking> findByStatus(boolean status);
}
