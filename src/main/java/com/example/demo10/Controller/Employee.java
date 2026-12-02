package com.example.demo10.Controller;
import org.springframework.web.bind.annotation.*;
@RestController
public class Employee {
    @GetMapping("/employees")
    public String getAllEmployees() {
        return "Displaying all employees";
    }
    @GetMapping("/employees/{id}")
    public String getEmployee(@PathVariable int id) {
        return "Employee ID: " + id;
    }
    @PostMapping("/employees")
    public String addEmployee(@RequestBody String employee) {
        return "Employee added successfully: " + employee;
    }
    @PutMapping("/employees/{id}")
    public String updateEmployee(@PathVariable int id,@RequestParam double salary) {
        return "Employee id:"+id+",Salary updated"+ salary;
    }
    @DeleteMapping("/employees/{id}")
    public String deleteEmployee(@PathVariable int id) {
        return "Employee id:"+ id;
    }
}
