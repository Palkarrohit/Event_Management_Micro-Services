package com.example.Booking.Service.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Booking.Service.DTO.BookingRequestDTO;
import com.example.Booking.Service.DTO.BookingResponseDTO;
import com.example.Booking.Service.Service.BookingService;

@RestController
@RequestMapping("/bookings")
public class BookingController {
	
	@Autowired
	private BookingService bookingService;
	
	public ResponseEntity<BookingResponseDTO> bookEvent(@RequestBody BookingRequestDTO request, Authentication authentication)
	{
		String username=authentication.getName();
		return ResponseEntity.ok(bookingService.bookEvent(request, username));
	}
	

}
