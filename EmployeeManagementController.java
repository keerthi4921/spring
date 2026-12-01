
package com.example.demo;

import org.springframework.web.bind.annotation.*;

@RestController
public class EmployeeManagementController {

    @GetMapping("/employees")
    public String getAllEmployees() {
        return "Displaying all employees";
    }

    @GetMapping("/employees/{id}")
    public String getEmployeeById(@PathVariable int id) {
        return "Employee ID: " + id;
    }

    @PostMapping("/employees")
    public String addEmployee(@RequestBody String employee) {
        return "Employee added successfully: " + employee;
    }

    @PutMapping("/employees/{id}")
    public String updateSalary(
            @PathVariable int id,
            @RequestBody String salary) {

        return "Employee ID: " + id +
               ", Salary updated successfully: " + salary;
    }

    @DeleteMapping("/employees/{id}")
    public String deleteEmployee(@PathVariable int id) {
        return "Employee " + id + " deleted successfully";
    }
}
