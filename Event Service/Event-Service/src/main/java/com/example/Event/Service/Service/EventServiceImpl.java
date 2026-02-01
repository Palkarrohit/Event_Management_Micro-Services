package com.example.Event.Service.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Event.Service.DTO.EventRequestDTO;
import com.example.Event.Service.DTO.EventResponseDTO;
import com.example.Event.Service.entity.EventEntity;
import com.example.Event.Service.repo.EventRepository;

import jakarta.transaction.Transactional;

@Service
public class EventServiceImpl implements EventService {
	
	@Autowired
	EventRepository eventRepository;

	private EventResponseDTO mapToResponse(EventEntity event)
	{
		EventResponseDTO response =new EventResponseDTO();
		response.setId(event.getId());
		response.setEventName(event.getEventName());
		response.setAvailableSeats(event.getAvailableSeats());
		response.setEventDate(event.getEventDate());
        return response;
		
	}
	
	
	@Override
	public EventResponseDTO createEvent(EventRequestDTO request) {
		EventEntity event= new EventEntity();
		event.setEventName(request.getEventName());
		event.setTotalSeats(request.getTotalSeats());
		event.setAvailableSeats(request.getTotalSeats());
		event.setEventDate(request.getEventDate());
		
		EventEntity savedEventEntity=eventRepository.save(event);
		
		return mapToResponse(savedEventEntity);
	}

	@Override
	public List<EventResponseDTO> searchEvent(String name) {
		
		return eventRepository.findByEventNameIgnoreCaseContaining(name)
				.stream().map(this::mapToResponse).collect(Collectors.toList());
	}

	@Override
	@Transactional
	public void deleteEvent(Long id) {
		eventRepository.deleteById(id);
		
	}

}
