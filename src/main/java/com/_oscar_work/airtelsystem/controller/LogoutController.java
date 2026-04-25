package com._oscar_work.airtelsystem.controller;

import com._oscar_work.airtelsystem.model.Usermodel;
import com._oscar_work.airtelsystem.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.Optional;

@Controller
public class LogoutController {

    private final UserRepository userRepository;

    public LogoutController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String login(HttpSession session, Model model) {
        if (session.getAttribute("loggedInUser") != null) {
            return "redirect:/";
        }
        model.addAttribute("user", new Usermodel());
        return "login";
    }

    @PostMapping("/login")
    public String authenticate(@ModelAttribute Usermodel user, HttpSession session, Model model) {
        String username = user.getUsername() != null ? user.getUsername().trim() : "";
        Optional<Usermodel> optionalUser = userRepository.findFirstByUsername(username);

        if (optionalUser.isPresent()) {
            Usermodel existingUser = optionalUser.get();
            if (existingUser.getPassword() != null && existingUser.getPassword().equals(user.getPassword())) {
                session.setAttribute("loggedInUser", existingUser.getUsername());
                return "redirect:/";
            }
        }

        user.setUsername(username);
        model.addAttribute("user", user);
        model.addAttribute("error", "Invalid username or password");
        return "login";
    }
}
