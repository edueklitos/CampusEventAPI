
/**
 * Course: CMSC 440 Full-Stack Web Development
 * Student: Carlos Eduardo Carbajal Garcia
 * Instructor: Florin Tudose
 * Date: 11/17/2026
 */


package edu.umgc.campuseventapivalidation.handlers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import edu.umgc.campuseventapivalidation.exceptions.ErrorResponse;


@ControllerAdvice
public class GlobalExceptionHandler {
	
	
	// ExceptionHandler --> identifies which exception this method handles
	@ExceptionHandler(MethodArgumentNotValidException.class) 
	public ResponseEntity<ErrorResponse> handleValidationErrors(MethodArgumentNotValidException ex) { 
		List<String> errors = ex.getBindingResult() 
				.getFieldErrors()  
				.stream()			
				.map(error -> error.getField() + ": " + error.getDefaultMessage())					
				.toList();	
		
		ErrorResponse response = new ErrorResponse(400, errors);
		
		return ResponseEntity.badRequest().body(response);
		
	}
	
	
	

	// Returns structured JSON response for business rules violations
	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<ErrorResponse> handleIllegalArgument(
	        IllegalArgumentException ex) {

	    ErrorResponse response = new ErrorResponse(
	            400, List.of(ex.getMessage()));

	    return ResponseEntity.badRequest().body(response);
	}
	
	
	
	
	
	

}//EndOfGlobalExceptionHandler
