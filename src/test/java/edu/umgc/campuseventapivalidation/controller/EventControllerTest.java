package edu.umgc.campuseventapivalidation.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;


// This class tests endpoints with MockMvc

@SpringBootTest
@Transactional
@AutoConfigureMockMvc
class EventControllerTest {
	
	
	
	@Autowired
	private MockMvc mockMvc;

	
	// Test all events, returns 200 ok
	@Test
	void testGetAllEvents() throws Exception {
		mockMvc.perform(get("/api/events"))
		.andExpect(status().isOk())
		.andExpect(jsonPath("$").isArray());
		}
	
	
	// Test valid data returns, 201 created
	@Test
	void testCreateEventWithValidData() throws Exception {
		String json = """
				{
				"name": "MockMvc Event",
				"location": "Room Z"
				}
				""";
		mockMvc.perform(post("/api/events")
				.contentType(MediaType.APPLICATION_JSON)
				.content(json))
		.andExpect(status().isCreated())
		.andExpect(jsonPath("$.name").value("MockMvc Event"))
		.andExpect(jsonPath("$.location").value("Room Z"));
		}
	    
	
	
	// Test invalid data returns, 400 Bad request
	@Test
	void testCreateEventWithInvalidData() throws Exception {
		String json = """
				{
				"name": "",
				"location": ""
				}
				""";
		mockMvc.perform(post("/api/events")
				.contentType(MediaType.APPLICATION_JSON)
				.content(json))
		.andExpect(status().isBadRequest())
		.andExpect(jsonPath("$.status").value(400))
		.andExpect(jsonPath("$.errors[0]").exists());
		}
	
	
	
	// Test duplicate data return, 400 Bad requests
	@Test
	void testCreateDuplicateEvent() throws Exception {
		String json = """
				{
				"name": "Duplicate Event",
				"location": "Hall D"
				}
				""";
		mockMvc.perform(post("/api/events")
				.contentType(MediaType.APPLICATION_JSON)
				.content(json))
		.andExpect(status().isCreated());
		mockMvc.perform(post("/api/events")
				.contentType(MediaType.APPLICATION_JSON)
				.content(json))
		.andExpect(status().isBadRequest())
		.andExpect(jsonPath("$.errors[0]").value("Duplicate event"));
		}
	
	
	
	// Test nonexisting record returns 404 Nor found
	@Test
	void testGetEventByIdNotFound() throws Exception {
		mockMvc.perform(get("/api/events/99999"))
		.andExpect(status().isNotFound());
		}
	

}
