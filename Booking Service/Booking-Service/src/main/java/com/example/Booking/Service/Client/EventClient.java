package com.example.Booking.Service.Client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.Booking.Service.DTO.EventResponseDTO;

@FeignClient(name="event-servcie")
public interface EventClient {
	//this interface for communication with booking service --> to events servce
	
	@GetMapping("/events/search")
	List<EventResponseDTO> searchEvent(@RequestParam("name") String name);

}
