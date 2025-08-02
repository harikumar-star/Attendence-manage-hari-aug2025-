package com.attendence.exception;

import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

import jakarta.servlet.http.HttpServletResponse;

@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(UserNotFoundException.class)
	public String handleUserNotFoundException(UserNotFoundException ex, Model model, HttpServletResponse response) {
		response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
		int responseStatus = response.getStatus(); // code
		model.addAttribute("responsestatus", responseStatus);
		model.addAttribute("usererror", ex.getMessage());
		model.addAttribute("errorMessage", "UserNotFound in The Database.");
		return "error";
	}

	@ExceptionHandler(StudentAlreadyInDataBase.class)
	public String handleStudentAlreadyinDb(StudentAlreadyInDataBase ex, Model model, HttpServletResponse response) {
		response.setStatus(HttpServletResponse.SC_NOT_FOUND);
		int responseStatus = response.getStatus(); // code
		model.addAttribute("responsestatus", responseStatus);
		model.addAttribute("usererror", ex.getMessage());
		model.addAttribute("errorMessage", "Student Already Assigned We cant Assign Again in The Database.");
		return "error";

	}
}
