package com.example.Booking.Service.Service;

import com.example.Booking.Service.DTO.BookingRequestDTO;
import com.example.Booking.Service.DTO.BookingResponseDTO;

public interface BookingService {
	BookingResponseDTO bookEvent(BookingRequestDTO request,String username);

}
