package com.example.hotelcodepdf.hotel.pdf;

import com.example.hotelcodepdf.hotel.entity.HotelBooking;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
public class PdfGenerator {

    public static ByteArrayInputStream generateBookingPDF(HotelBooking booking) {
        Document doc = new Document(PageSize.A4, 40, 40, 40, 40);
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        try {
            PdfWriter.getInstance(doc, out);
            doc.open();

            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 20);
            Paragraph title = new Paragraph("🏨 Hotel Booking Confirmation\n\n", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            doc.add(title);

            Font normalFont = FontFactory.getFont(FontFactory.HELVETICA, 12);

            doc.add(new Paragraph("Guest Name: " + booking.getGuestName(), normalFont));
            doc.add(new Paragraph("Hotel Name: " + booking.getHotelName(), normalFont));
            doc.add(new Paragraph("Room Type: " + booking.getRoomType(), normalFont));
            doc.add(new Paragraph("Days Staying: " + booking.getDays(), normalFont));
            doc.add(new Paragraph("Total Amount: $" + booking.getTotalAmount(), normalFont));

            doc.add(new Paragraph("\nBooking Status: ✅ SUCCESS", normalFont));
            doc.add(new Paragraph("\nThank you for booking with us!", normalFont));

            doc.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return new ByteArrayInputStream(out.toByteArray());
    }
}
