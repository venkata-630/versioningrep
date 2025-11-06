package com.example.hotelcodepdf.hotel.controller;

import com.example.hotelcodepdf.hotel.dto.BookingRequestDTO;
import com.example.hotelcodepdf.hotel.dto.LoginRequestDTO;
import com.example.hotelcodepdf.hotel.entity.HotelBooking;
import com.example.hotelcodepdf.hotel.pdf.PdfGenerator;
import com.example.hotelcodepdf.hotel.service.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayInputStream;

@RestController
@RequestMapping("/api/hotel")
@CrossOrigin(origins = "*")
public class HotelController {

    @Autowired
    private HotelService hotelService;

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequestDTO dto) {
        String msg = hotelService.login(dto);
        if ("Login Successful".equals(msg)) {
            return ResponseEntity.ok(msg);
        }
        return ResponseEntity.status(401).body(msg);
    }

    @PostMapping("/book")
    public ResponseEntity<BookingRequestDTO> bookHotel(@RequestBody BookingRequestDTO dto) {
        return ResponseEntity.ok(hotelService.createBooking(dto));
    }

    @GetMapping("/booking/{id}/pdf")
    public ResponseEntity<byte[]> downloadPDF(@PathVariable Long id) {
        HotelBooking booking = hotelService.getBookingById(id);
        if (booking == null) {
            return ResponseEntity.notFound().build();
        }

        ByteArrayInputStream bis = PdfGenerator.generateBookingPDF(booking);
        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Disposition", "attachment; filename=booking_" + id + ".pdf");

        return ResponseEntity.ok()
                .headers(headers)
                .contentType(MediaType.APPLICATION_PDF)
                .body(bis.readAllBytes());
    }

}
