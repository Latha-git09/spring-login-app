package com.techxyte.controller;

import com.techxyte.dto.RegisterDTO;
import com.techxyte.service.UserService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


@Controller
public class RegisterController {

    private final UserService userService;

    public RegisterController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("registerDTO", new RegisterDTO());
        return "register";
    }


    @PostMapping("/register")
    public String registerUser(@ModelAttribute("registerDTO") @Valid RegisterDTO registerDTO,
                               BindingResult bindingResult,
                               RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "register";  // Validation errors
        }

        userService.registerUser(registerDTO); // may throw UserAlreadyExistsException
        
        // Add flash attribute for one-time display after redirect
        redirectAttributes.addFlashAttribute("successMessage", "Registration successful! Please login.");
        
        return "redirect:/login"; 
    }

}