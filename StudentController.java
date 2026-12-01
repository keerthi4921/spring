
package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    @GetMapping("/student")
    public String student() {
        return "Student ID: 101, Name: Keerthi, Department: CSE";
    }

    @GetMapping("/student/name")
    public String studentName() {
        return "Keerthi";
    }

    @GetMapping("/student/department")
    public String department() {
        return "Computer Science and Engineering";
    }
}
