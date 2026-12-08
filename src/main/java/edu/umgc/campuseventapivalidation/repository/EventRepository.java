
/**
 * Course: CMSC 440 Full-Stack Web Development
 * Student: Carlos Eduardo Carbajal Garcia
 * Instructor: Florin Tudose
 * Date: 11/17/2026
 */


package edu.umgc.campuseventapivalidation.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.umgc.campuseventapivalidation.model.Event;

public interface EventRepository extends JpaRepository<Event, Integer>{

	List<Event> findByLocationIgnoreCase(String location);

	boolean existsByNameIgnoreCaseAndLocationIgnoreCase(String name, String location);

	
}
