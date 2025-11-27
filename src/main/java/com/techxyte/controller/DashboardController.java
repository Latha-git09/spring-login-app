package com.techxyte.controller;

import com.techxyte.dto.UserDTO;
import com.techxyte.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import jakarta.servlet.http.HttpSession;
import java.util.List;

@Controller
public class DashboardController {

    private final UserService userService;

    
    public DashboardController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        UserDTO user = (UserDTO) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        model.addAttribute("user", user);
        List<UserDTO> users = userService.getAllUserDTOs();
        model.addAttribute("users", users);

        return "dashboard";
    }
}
