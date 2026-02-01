package com.example.Event.Service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.Event.Service.DTO.EventRequestDTO;
import com.example.Event.Service.DTO.EventResponseDTO;
import com.example.Event.Service.Service.EventService;
import com.netflix.discovery.converters.Auto;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/events")
public class EventController {
	
	@Autowired
	private EventService eventService;
	
	@PostMapping
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<EventResponseDTO> createEvent(@Valid @RequestBody EventRequestDTO request)
	{
		return ResponseEntity.ok(eventService.createEvent(request));
	}
	 @DeleteMapping("/{id}")
	    @PreAuthorize("hasRole('ADMIN')")
	    public void deleteEvent(@PathVariable Long id) {
	        eventService.deleteEvent(id);
	    }

	    @GetMapping("/search")
	    public List<EventResponseDTO> searchEvent(
	            @RequestParam String name) {
	        return eventService.searchEvent(name);
	    }
	

}
