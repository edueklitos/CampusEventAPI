package edu.umgc.campuseventapivalidation.repository;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import edu.umgc.campuseventapivalidation.model.Event;


// This class test the Repository functionality

@Transactional
@SpringBootTest
class EventIntegrationTest {
	
	
	@Autowired
	private EventRepository repository;
	
	
	// Test saving an event, persists it correctly
	@Test
    void testSaveAndFindAll() {
		Event event = new Event("Integration Event", "Room B");
		repository.save(event);
		
		List<Event> events = repository.findAll();
		
		assertAll(
				() -> assertFalse(events.isEmpty()),
				() -> assertTrue(events.stream().anyMatch(e -> 
				e.getName().equals("Integration Event")))
				);
		}
	
	
	
	// Test retrieving all events, returns stored data
	@Test
	void testGellAllEvents() {
		repository.save(new Event("Fall Career Fair", "Room A"));
		repository.save(new Event("Spring Boot Workshop", "Room B"));
		
		List<Event> events = repository.findAll();
		
		assertAll(
				() -> assertFalse(events.isEmpty()),
				() -> assertTrue(events.size() >= 2),
				() -> assertTrue(events.stream().anyMatch(e -> "Fall Career Fair".equals(e.getName())))
				);
		}
	

	
	// Test searching by location, return expected results
    @Test
    void testFindByLocationIgnoreCase() {
    	repository.save(new Event("Fall Career Fair", "Room C"));
    	repository.save(new Event("Spring Boot Workshop", "room c"));
    	List<Event> results = repository.findByLocationIgnoreCase("ROOM C");
    	assertEquals(2, results.size());
    	}
    
	
    
	// Test updating an event, persists the new data
    @Test
    void testUpdateEventPersistence() {
    	Event event = repository.save(new Event("Original Name", "Room A"));
    	event.setName("Updated Name");
    	repository.save(event);
    	Event updated = repository.findById(event.getId()).orElseThrow();
    	assertEquals("Updated Name", updated.getName());
    	}
	


}
