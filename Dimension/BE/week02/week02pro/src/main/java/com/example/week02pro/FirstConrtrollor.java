package com.example.week02pro;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

@Controller
public class FirstConrtrollor {
    @GetMapping("/mkdir")
    public String niceToMeetYou(Model model){
        model.addAttribute("username","현주");
        return "greetings";
    }
}
