package com.employee.springapp;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/test")
public class TestErrorController {

	private static final Logger LOGGER = LoggerFactory.getLogger(TestErrorController.class);

	@PostMapping("/trigger-error")
	public void triggerError(HttpServletRequest request) {
		request.getHeader("X-Test-Context").trim();
	}

	@ExceptionHandler(NullPointerException.class)
	public ResponseEntity<ErrorResponse> handleTestTriggerException(NullPointerException exception) {
		LOGGER.error("Test endpoint triggered a runtime exception.", exception);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body(new ErrorResponse(exception.getClass().getSimpleName(), exception.getMessage()));
	}

	private record ErrorResponse(String exception, String message) {
	}
}
