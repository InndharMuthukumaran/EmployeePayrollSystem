package com.payroll.service;

import com.payroll.model.Employee;
import com.payroll.model.Payroll;
import com.payroll.repository.EmployeeRepository;
import com.payroll.repository.PayrollRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PayrollService {
    @Autowired
    private PayrollRepository payrollRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    // Add a new payroll entry
    public Payroll addPayroll(Payroll payroll) {
        Optional<Employee> employeeOpt = employeeRepository.findById(payroll.getEmployee().getId());

        if (employeeOpt.isPresent()) {
            payroll.setEmployee(employeeOpt.get()); // Set the actual employee reference
            payroll.setNetSalary(payroll.getBasicSalary() - payroll.getDeductions());
            return payrollRepository.save(payroll);
        } else {
            throw new RuntimeException("Employee not found with ID: " + payroll.getEmployee().getId());
        }
    }

    // Retrieve all payroll records
    public List<Payroll> getAllPayrolls() {
        return payrollRepository.findAll();
    }

    // Retrieve a payroll record by ID
    public Payroll getPayrollById(Long id) {
        return payrollRepository.findById(id).orElse(null);
    }

    // Update an existing payroll entry
    public Payroll updatePayroll(Long id, Payroll updatedPayroll) {
        return payrollRepository.findById(id).map(payroll -> {
            payroll.setBasicSalary(updatedPayroll.getBasicSalary());
            payroll.setDeductions(updatedPayroll.getDeductions());
            payroll.setNetSalary(updatedPayroll.getBasicSalary() - updatedPayroll.getDeductions());
            return payrollRepository.save(payroll);
        }).orElse(null);
    }

    // Delete a payroll record
    public void deletePayroll(Long id) {
        payrollRepository.deleteById(id);
    }

    // Retrieve payroll records where basic salary is above a certain amount
    public List<Payroll> getPayrollsAboveSalary(Double amount) {
        return payrollRepository.findByBasicSalaryGreaterThan(amount);
    }

    // Retrieve payroll records where basic salary is below a certain amount
    public List<Payroll> getPayrollsBelowSalary(Double amount) {
        return payrollRepository.findByBasicSalaryLessThan(amount);
    }

    // Retrieve payroll records where basic salary is equal to a certain amount
    public List<Payroll> getPayrollsEqualSalary(Double amount) {
        return payrollRepository.findByBasicSalary(amount);
    }
}
