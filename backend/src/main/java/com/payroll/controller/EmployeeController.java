package com.payroll.controller;

import com.payroll.model.Employee;
import com.payroll.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
@CrossOrigin(origins = "*") // Allow requests from any origin
public class EmployeeController {
    @Autowired
    private EmployeeService service;

    // Add Employee
    @PostMapping("/add")
    public Employee addEmployee(@RequestBody Employee employee) {
        return service.addEmployee(employee);
    }

    // Get All Employees
    @GetMapping("/all")
    public List<Employee> getEmployees() {
        return service.getAllEmployees();
    }

    // Update Employee
    @PutMapping("/update/{id}")
    public Employee updateEmployee(@PathVariable Long id, @RequestBody Employee employee) {
        return service.updateEmployee(id, employee);
    }

    // Delete Employee
    @DeleteMapping("/delete/{id}")
    public void deleteEmployee(@PathVariable Long id) {
        service.deleteEmployee(id);
    }

    // Get Employee by ID
    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable Long id) {
        return service.getEmployeeById(id);
    }

    // Get Employees by Name
    @GetMapping("/name/{name}")
    public List<Employee> getEmployeesByName(@PathVariable String name) {
        return service.getEmployeesByName(name);
    }

    // Get Employees by Department
    @GetMapping("/department/{department}")
    public List<Employee> getEmployeesByDepartment(@PathVariable String department) {
        return service.getEmployeesByDepartment(department);
    }

    // Get Employees with Salary Greater Than a Certain Amount
    @GetMapping("/salary-above/{salary}")
    public List<Employee> getEmployeesWithSalaryAbove(@PathVariable double salary) {
        return service.getEmployeesWithSalaryAbove(salary);
    }

    // Get Employees with Salary Less Than a Certain Amount
    @GetMapping("/salary-below/{salary}")
    public List<Employee> getEmployeesWithSalaryBelow(@PathVariable double salary) {
        return service.getEmployeesWithSalaryBelow(salary);
    }

    // Get Employees with Salary Equal to a Certain Amount
    @GetMapping("/salary-equal/{salary}")
    public List<Employee> getEmployeesWithSalaryEqual(@PathVariable double salary) {
        return service.getEmployeesWithSalaryEqual(salary);
    }
}
