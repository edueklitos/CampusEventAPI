
/**
 * Course: CMSC 440 Full-Stack Web Development
 * Student: Carlos Eduardo Carbajal Garcia
 * Instructor: Florin Tudose
 * Date: 11/17/2026
 */


package edu.umgc.campuseventapivalidation.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.umgc.campuseventapivalidation.model.Event;
import edu.umgc.campuseventapivalidation.service.EventService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/events")
public class EventController {
	
	private final EventService service;
	
	
	public EventController(EventService service) {
		this.service = service;
	}
	

	// IMPLEMENTING CRUD OPERATIONS
	

	// GET all
	@GetMapping
	public ResponseEntity<List<Event>> getAllEvents() {
	    return ResponseEntity.ok(service.getAllEvents());
	}
	
	
	// GET by ID
	@GetMapping("/{id}")
	public ResponseEntity<Event> getEvent(@PathVariable Integer id) {
	 return service.getEventById(id)
	 .map(ResponseEntity::ok)
	 .orElse(ResponseEntity.notFound().build());
	}
	
	

	// POST Create
	@PostMapping
	public ResponseEntity<?> createEvent(@Valid @RequestBody Event event) {
		
		return ResponseEntity.status(201).body(service.createEvent(event));
	}
	
		
	
	
	// PUT Update
	@PutMapping("/{id}")
	public ResponseEntity<?> updateEvent(@PathVariable Integer id,
			@Valid @RequestBody Event event) {
		
		return service.updateEvent(id, event).map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}
	
	
	
	// DELETE
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteEvent(@PathVariable Integer id) {
	 if (service.deleteEvent(id)) {
		 return ResponseEntity.noContent().build();
	 }
	 
	 return ResponseEntity.notFound().build();
	}


	
	// SEARCH by location
	@GetMapping("/location/{location}")
	public ResponseEntity<List<Event>> getByLocation(@PathVariable String location) {
	    return ResponseEntity.ok(service.getEventsByLocation(location));
	}
	
	
}// EndOfEventController
	
