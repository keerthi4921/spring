
package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Student1Controller {

    @GetMapping("/student/{id}")
    public String getStudentById(@PathVariable int id) {
        return "Student ID: " + id;
    }
}
