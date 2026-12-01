package com.employee.springapp;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/employees")
public class EmployeeReportController {

	@PostMapping("/report")
	public ResponseEntity<?> generateReport(HttpServletRequest request) {
		String reportFormat = request.getHeader("X-Report-Format");
		if (reportFormat == null || reportFormat.isBlank()) {
			return ResponseEntity.badRequest()
					.body(new ErrorResponse("Bad Request", "X-Report-Format header is required."));
		}
		return ResponseEntity.ok().build();
	}

	private record ErrorResponse(String exception, String message) {
	}
}
