package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.repo.Repositories;

@Controller
public class Mycontroller {

    @Autowired
    private Repositories repo;

    // Login page dikhane ke liye
    @GetMapping("/login")
    public String showLoginPage(Model model) {
        model.addAttribute("entity", new Entity_class());
        return "login";
    }

    // Login form submit hone ke baad validation
    @PostMapping("/login")
    public String loginSubmit(@ModelAttribute("entity") Entity_class entity, Model model) {
        Entity_class user = repo.findByNameAndPassword(entity.getName(), entity.getPassword());

        if (user != null) {
            model.addAttribute("username", user.getName());
            return "success"; // success.html page dikhao
        } else {
            model.addAttribute("error", "Invalid username or password!");
            return "login";
        }
    }
}
