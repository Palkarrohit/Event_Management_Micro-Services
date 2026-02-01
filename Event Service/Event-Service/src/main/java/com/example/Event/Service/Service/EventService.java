package com.example.Event.Service.Service;

import java.util.List;

import com.example.Event.Service.DTO.EventRequestDTO;
import com.example.Event.Service.DTO.EventResponseDTO;

public interface EventService {
	
	EventResponseDTO createEvent(EventRequestDTO request);

	List<EventResponseDTO> searchEvent(String name);
	
	void deleteEvent(Long id);
}
