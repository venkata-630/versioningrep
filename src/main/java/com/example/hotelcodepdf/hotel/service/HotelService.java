package com.example.hotelcodepdf.hotel.service;

import com.example.hotelcodepdf.hotel.dto.BookingRequestDTO;
import com.example.hotelcodepdf.hotel.dto.LoginRequestDTO;
import com.example.hotelcodepdf.hotel.entity.HotelBooking;
import com.example.hotelcodepdf.hotel.repository.HotelBookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class HotelService {
@Autowired
    private HotelBookingRepository bookingRepository;

    public  String login(LoginRequestDTO dto) {
        if ("user".equals(dto.getUsername()) && "pass".equals(dto.getPassword())) {
            return "Login Successful";
        }

        return "Invalid credentials";
    }

    public BookingRequestDTO createBooking (BookingRequestDTO dto){
        HotelBooking booking = new HotelBooking();
        booking.setGuestName(dto.getGuestName());
        booking.setHotelName(dto.getHotelName());
        booking.setRoomType(dto.getRoomType());
        booking.setDays(dto.getDays());
        booking.setTotalAmount(dto.getDays() * 2500);
        booking.setStatus(true);

        HotelBooking saved =bookingRepository.save(booking);
         return  new BookingRequestDTO(
                 saved.getId(),
                 saved.getGuestName(),
                 saved.getHotelName(),
                 saved.getRoomType(),
                 saved.getDays(),
                 saved.getTotalAmount(),
                 "SUCESS"
         );
    }

    public HotelBooking getBookingById(Long id) {
        Optional<HotelBooking> booking = bookingRepository.findById(id);
        return booking.orElse(null);
    }

}
