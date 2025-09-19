package com.mpt.journal.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("title", "Система управления журналом");
        return "index";
    }

    @GetMapping("/home")
    public String homePage(Model model) {
        model.addAttribute("title", "Система управления журналом");
        return "index";
    }
}
