
/**
 * Course: CMSC 440 Full-Stack Web Development
 * Student: Carlos Eduardo Carbajal Garcia
 * Instructor: Florin Tudose
 * Date: 11/17/2026
 */


package edu.umgc.campuseventapivalidation.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Event {
	
	
	@Id 
	@GeneratedValue(strategy = GenerationType.IDENTITY) 
	private Integer id;
	
	
	@NotBlank(message = "Name must not be empty")
	private String name;

	@NotBlank(message = "Location must not be empty")
	private String location;
	
	
	public Event() { // default constructor
		
	}
	
	public Event(String name, String location) {
		this.name = name;
		this.location = location;
	}

	
	// getters and setters
	
	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	
	
	
	

}