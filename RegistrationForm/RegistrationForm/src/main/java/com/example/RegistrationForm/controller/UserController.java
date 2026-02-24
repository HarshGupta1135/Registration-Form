package com.example.RegistrationForm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.ui.Model;
import com.example.RegistrationForm.entity.UserDetails;
import com.example.RegistrationForm.repository.UserRepository;

import jakarta.servlet.http.HttpSession;

@Controller
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("user", new UserDetails());
        return "index";
    }


    @PostMapping("/register")
    public String register(@ModelAttribute UserDetails u,HttpSession session) {
        System.out.println(u);

        userRepository.save(u);
        session.setAttribute("message", "User Registered Successfully..");
        return "redirect:/";
    }

}

