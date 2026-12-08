package edu.umgc.campuseventapivalidation.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import edu.umgc.campuseventapivalidation.model.Event;

// This class tests the Service Layer functionality

@SpringBootTest
@Transactional
class EventServiceTest {
	
	@Autowired
	private EventService service;

	
	// Test creating a valid event
	@Test
	void testCreateEventWithValidData() {
		Event event = new Event("Fall Career Fair", "Room A");
		Event saved = service.createEvent(event);
		assertAll(
				() -> assertNotNull(saved.getId()),
				() -> assertEquals("Fall Career Fair", saved.getName()),
				() -> assertEquals("Room A", saved.getLocation())
				);
		}


	// Test creating an invalid event, throws an exception
    @Test
    void testCreateEventWithInvalidData() {
    	Event invalidEvent = new Event("", "");
    	IllegalArgumentException exception = assertThrows(
    			IllegalArgumentException.class,
    			() -> service.createEvent(invalidEvent)
    			);
    	assertEquals("Invalid event data", exception.getMessage());
    	}
	
	
	// Test creating a duplicate event, throws an exception
    @Test
    void testCreateDuplicateEvent() {
    	Event first = new Event("Fall Career Fair", "Room A");
    	Event duplicate = new Event("Fall Career Fair", "Room A");
    	service.createEvent(first);
    	IllegalArgumentException exception = assertThrows(
    			IllegalArgumentException.class,
    			() -> service.createEvent(duplicate)
    			);
    	assertEquals("Duplicate event", exception.getMessage());
    	}
	
	
	// Test deleting an existing event, removes it successfully
    @Test
    void testDeleteExistingEvent() {
    	Event event = new Event("Delete Me", "Room A");
    	Event saved = service.createEvent(event);
    	boolean deleted = service.deleteEvent(saved.getId());
    	assertAll(
    			() -> assertTrue(deleted),
    			() -> assertTrue(service.getEventById(saved.getId()).isEmpty())
    			);
    	}



}
