package fr.cci.tpjava.back.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Centralized exception handling for the REST API.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

	/**
	 * Handles forbidden order status transitions.
	 */
	@ExceptionHandler(WrongOrderStatusException.class)
	public ResponseEntity<String> handleWrongOrderStatusException(WrongOrderStatusException ex) {
		// Return HTTP 400 Bad Request with the functional error message.
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
	}
}


