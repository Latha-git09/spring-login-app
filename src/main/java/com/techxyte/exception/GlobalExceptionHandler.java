package com.techxyte.exception;
import com.techxyte.dto.LoginDTO;
import com.techxyte.dto.RegisterDTO;

import org.springframework.dao.DataAccessException;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import jakarta.persistence.EntityNotFoundException;

@ControllerAdvice
public class GlobalExceptionHandler {


	@ExceptionHandler(UserAlreadyExistsException.class)
	public String handleUserAlreadyExists(UserAlreadyExistsException ex, Model model) {
	    model.addAttribute("registerDTO", new RegisterDTO());
	    model.addAttribute("emailError", ex.getMessage());
	    return "register";
	}

    
	

	 @ExceptionHandler(UserNotFoundException.class)
	 public String handleUserNotFound(UserNotFoundException ex, Model model) {
	     model.addAttribute("loginDTO", new LoginDTO()); // add back dto
	     model.addAttribute("errorMessage", ex.getMessage());
	     return "login";
	 }

    @ExceptionHandler(InvalidLoginException.class)
    public String handleInvalidLogin(InvalidLoginException ex, Model model) {
        model.addAttribute("errorMessage", ex.getMessage());
        return "login";  
    }

    @ExceptionHandler(DataAccessException.class)
    public String handleDatabaseExceptions(DataAccessException ex, Model model) {
        model.addAttribute("errorMessage", "Database error occurred. Please contact support.");
        
        return "error"; 
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public String handleEntityNotFound(EntityNotFoundException ex, Model model) {
        model.addAttribute("errorMessage", "Requested data not found.");
        return "error"; 
    }

    @ExceptionHandler(Exception.class)
    public String handleGeneralExceptions(Exception ex, Model model) {
        model.addAttribute("errorMessage", "An unexpected error occurred. Please try again later.");
        
        return "error"; 
    }
    @ExceptionHandler(InvalidPasswordException.class)
    public String handleInvalidPassword(InvalidPasswordException ex, Model model) {
        model.addAttribute("registerDTO", new RegisterDTO());
        model.addAttribute("passwordError", ex.getMessage());
        return "register";
    }

}
   