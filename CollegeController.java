
package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/college")
public class CollegeController {

    @GetMapping
    public String college() {
        return "ABC Engineering College";
    }

    @GetMapping("/department")
    public String department() {
        return "Computer Science and Engineering";
    }

    @GetMapping("/course")
    public String course() {
        return "B.Tech - Computer Science and Engineering";
    }
}
