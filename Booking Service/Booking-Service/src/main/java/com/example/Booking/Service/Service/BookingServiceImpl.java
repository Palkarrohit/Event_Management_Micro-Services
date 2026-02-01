package com.example.Booking.Service.Service;

import java.lang.System.Logger;
import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.validator.internal.util.logging.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Booking.Service.Client.EventClient;
import com.example.Booking.Service.DTO.BookingRequestDTO;
import com.example.Booking.Service.DTO.BookingResponseDTO;
import com.example.Booking.Service.DTO.EventResponseDTO;
import com.example.Booking.Service.Entity.BookingEntity;
import com.example.Booking.Service.repository.BookingRepository;

import jakarta.transaction.Transactional;

@Service
public class BookingServiceImpl implements BookingService {

	@Autowired
	private BookingRepository bookingRepository;
	
	@Autowired
	private EventClient eventClient;
	
	private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(BookingServiceImpl.class);
         
			
	@Transactional
	@Override
	public BookingResponseDTO bookEvent(BookingRequestDTO request, String username) {
		List<EventResponseDTO> events=eventClient.searchEvent(request.getEventName());
		
		if(events.isEmpty())
		{
			throw new RuntimeException("Event not found !");
		}
		
		EventResponseDTO event=events.get(0);
		
		bookingRepository.lockByEventName(event.getEventName());
		
		if(event.getAvailableSeats()<request.getSeatCount())
		{
			throw new RuntimeException("Not enough seats available");
		}
		
		BookingEntity booking=new BookingEntity();
		booking.setUsername(username);
		booking.setEventName(event.getEventName());
		booking.setSeatCount(request.getSeatCount());
		booking.setBookingDate(LocalDateTime.now());
		
		BookingEntity saved=bookingRepository.save(booking);
		
		log.info("BOOKING SUCCESS | user={} | event={} | seats={} | date={}",
                username,
                event.getEventName(),
                request.getSeatCount(),
                saved.getBookingDate());
		BookingResponseDTO response =new BookingResponseDTO();
		response.setEventName(event.getEventName());
		response.setBookingId(saved.getId());
		response.setUsername(username);
		response.setBookingDate(saved.getBookingDate());
		response.setBookingDate(saved.getBookingDate());
		
		return response;
	}

}
