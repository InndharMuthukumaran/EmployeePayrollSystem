package com.payroll.service;

import com.payroll.model.Employee;
import com.payroll.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepository repository;

    // Add Employee
    public Employee addEmployee(Employee employee) {
        return repository.save(employee);
    }

    // Get All Employees
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    // Update Employee
    public Employee updateEmployee(Long id, Employee newEmployee) {
        return repository.findById(id).map(emp -> {
            if (newEmployee.getName() != null) emp.setName(newEmployee.getName());
            if (newEmployee.getDepartment() != null) emp.setDepartment(newEmployee.getDepartment());
            if (newEmployee.getSalary() != null) {
                emp.setSalary(newEmployee.getSalary());
            }
            return repository.save(emp);
        }).orElse(null);
    }

    // Delete Employee
    public void deleteEmployee(Long id) {
        repository.deleteById(id);
    }

    // Get Employee by ID
    public Employee getEmployeeById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // Get Employees by Name
    public List<Employee> getEmployeesByName(String name) {
        return repository.findByName(name);
    }

    // Get Employees by Department
    public List<Employee> getEmployeesByDepartment(String department) {
        return repository.findByDepartment(department);
    }

    // Get Employees with Salary Greater Than a Certain Amount
    public List<Employee> getEmployeesWithSalaryAbove(double salary) {
        return repository.findBySalaryGreaterThan(salary);
    }

    // Get Employees with Salary Less Than a Certain Amount
    public List<Employee> getEmployeesWithSalaryBelow(double salary) {
        return repository.findBySalaryLessThan(salary);
    }

    // Get Employees with Salary Equal to a Certain Amount
    public List<Employee> getEmployeesWithSalaryEqual(double salary) {
        return repository.findBySalary(salary);
    }
}
