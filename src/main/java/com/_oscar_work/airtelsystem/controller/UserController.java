package com._oscar_work.airtelsystem.controller;

import com._oscar_work.airtelsystem.model.Usermodel;
import com._oscar_work.airtelsystem.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/users")
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping
    public String listUsers(Model model) {
        model.addAttribute("users", userRepository.findAll());
        return "users/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("user", new Usermodel());
        return "users/form";
    }

    @PostMapping("/save")
    public String saveUser(@ModelAttribute Usermodel usermodel) {
        userRepository.save(usermodel);
        return "redirect:/users";
    }
}
