
/**
 * Course: CMSC 440 Full-Stack Web Development
 * Student: Carlos Eduardo Carbajal Garcia
 * Instructor: Florin Tudose
 * Date: 12/1/2026
 */


package edu.umgc.campuseventapivalidation.controller;



import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import edu.umgc.campuseventapivalidation.service.EventService;


@Controller
@RequestMapping("/events")
public class EventViewController {

	
	private final EventService service;
	
	
	
	public EventViewController(EventService service) {
		this.service = service;
	}
	

	// Serve HTML pages
	@GetMapping("/view")
	public String viewEvents(Model model) {
		model.addAttribute("events", service.getAllEvents());
		
		return "events"; 
	}
	
	
	
	
	// Process form input 
	@PostMapping("/add")
	public String addEvent(@RequestParam String name, @RequestParam String location, Model model) {
		try {
			service.createEvent(new edu.umgc.campuseventapivalidation.model.Event(name, location));
			return "redirect:/events/view";
			} catch (Exception e) {
				model.addAttribute("error", e.getMessage());
				model.addAttribute("events", service.getAllEvents());
				return "events";
				}
		}

	
	
	// Delete event
	@PostMapping("/delete/{id}")
	public String deleteEvent(@PathVariable Integer id) {
		service.deleteEvent(id);
		return "redirect:/events/view";
	}

	
	
	
}// EndOfEventViewController
