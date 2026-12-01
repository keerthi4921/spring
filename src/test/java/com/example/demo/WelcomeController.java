package com.example.demo;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController 
public class WelcomeController {
    @GetMapping("/welcome")
    public String welcome(){
        return "Welcome to Spring Boot Development";
    }
    @GetMapping("/about")
    public String about() {
        return "I am Studying B-Tech 3rd year in the branch of COMPUTER SCIENCE ENGINEERING";
    }
    
    
}
