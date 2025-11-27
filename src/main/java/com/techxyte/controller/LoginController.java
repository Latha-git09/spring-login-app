package com.techxyte.controller;

import com.techxyte.dto.LoginDTO;
import com.techxyte.dto.UserDTO;
import com.techxyte.service.UserService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class LoginController {

    private final UserService userService;

    public LoginController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/login")
    public String showLoginForm(LoginDTO loginDTO, Model model, @ModelAttribute("successMessage") String successMessage) {
        // successMessage will automatically be available if set as a flash attribute in a redirect
        if (successMessage != null && !successMessage.isEmpty()) {
            model.addAttribute("successMessage", successMessage);
        }
        return "login";
    }

    

    @PostMapping("/login")
    public String loginUser(@ModelAttribute("loginDTO") @Valid LoginDTO loginDTO,
                            BindingResult bindingResult,
                            HttpSession session
                            ) {
        if (bindingResult.hasErrors()) {
            return "login"; // Show field validation errors
        }
        UserDTO user = userService.loginUser(loginDTO); // throws exception if invalid
        session.setAttribute("user", user);
        return "redirect:/dashboard";
    }


    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
