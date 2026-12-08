
/**
 * Course: CMSC 440 Full-Stack Web Development
 * Student: Carlos Eduardo Carbajal Garcia
 * Instructor: Florin Tudose
 * Date: 11/17/2026
 */


package edu.umgc.campuseventapivalidation.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import edu.umgc.campuseventapivalidation.model.Event;
import edu.umgc.campuseventapivalidation.repository.EventRepository;

@Service
public class EventService {

	
	private final EventRepository repository; 
	

	public EventService(EventRepository repository) {// constructor receives an EventRepository
		this.repository = repository;
				
	}
	
	
	// CRUD operations
	
	// GET all
	public List<Event> getAllEvents(){
		return repository.findAll(); 
	
	}
	
	
	
	// GET by ID
	public Optional<Event> getEventById(Integer id) {
		return repository.findById(id);
		
	}
		
	
	// POST Create (with validation)
	public Event createEvent(Event event) {
		validate(event);
		
		// Check for duplicates on create
		if(repository.existsByNameIgnoreCaseAndLocationIgnoreCase(event.getName(), event.getLocation())) {
			throw new IllegalArgumentException("Duplicate event");
		
		} 
		
		return repository.save(event);
	}
	
	
	
	// PUT Update
	public Optional<Event> updateEvent(Integer id, Event updated) {
		validate(updated);
		
		return repository.findById(id).map(existing -> {
			// check if name or location changed 
			boolean nameChanged = !existing.getName().equalsIgnoreCase(updated.getName());
			boolean locationChanged = !existing.getLocation().equalsIgnoreCase(updated.getLocation());
			
			if((nameChanged || locationChanged) && repository.existsByNameIgnoreCaseAndLocationIgnoreCase(updated.getName(), 
					updated.getLocation())){
				throw new IllegalArgumentException("Duplicate event");
				
			}
			
			existing.setName(updated.getName());
			existing.setLocation(updated.getLocation());
			return repository.save(existing);
		});
	}
	
	
	
	// DELETE
	public boolean deleteEvent(Integer id) {
		if(!repository.existsById(id)) return false;
		
		repository.deleteById(id);
		
		return true;
	}
	
	
	
	// SEARCH
	public List<Event> getEventsByLocation(String location){
		return repository.findByLocationIgnoreCase(location);
	}
	
	
	
	// Centralize Validation
	private void validate(Event event) {
		if (event.getName() == null || event.getName().isBlank() ||
				event.getLocation() == null || event.getLocation().isBlank())
		{
			throw new IllegalArgumentException("Invalid event data");
			
		}
		
	}
	
	
	
	
	
}//EndOfEventService