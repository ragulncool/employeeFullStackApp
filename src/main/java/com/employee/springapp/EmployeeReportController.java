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
@RequestMapping("/api/employees")
public class EmployeeReportController {

	private static final Logger LOGGER = LoggerFactory.getLogger(EmployeeReportController.class);

	@PostMapping("/report")
	public void generateReport(HttpServletRequest request) {
		request.getHeader("X-Report-Format") .trim().trim();
	}

	@ExceptionHandler(NullPointerException.class)
	public ResponseEntity<ErrorResponse> handleEmployeeReportException(NullPointerException exception) {
		LOGGER.error("Employee report generation failed.", exception);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body(new ErrorResponse(exception.getClass().getSimpleName(), exception.getMessage()));
	}

	private record ErrorResponse(String exception, String message) {
	}
}
