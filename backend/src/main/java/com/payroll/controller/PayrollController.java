package com.payroll.controller;

import com.payroll.model.Payroll;
import com.payroll.service.PayrollService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payrolls")
@CrossOrigin(origins = "*") // Allow requests from any origin
public class PayrollController {
    @Autowired
    private PayrollService payrollService;

    // Add a new payroll record
    @PostMapping("/add")
    public Payroll addPayroll(@RequestBody Payroll payroll) {
        return payrollService.addPayroll(payroll);
    }

    // Get all payroll records
    @GetMapping("/all")
    public List<Payroll> getAllPayrolls() {
        return payrollService.getAllPayrolls();
    }

    // Get payroll record by ID
    @GetMapping("/{id}")
    public Payroll getPayrollById(@PathVariable Long id) {
        return payrollService.getPayrollById(id);
    }

    // Update a payroll record by ID
    @PutMapping("/update/{id}")
    public Payroll updatePayroll(@PathVariable Long id, @RequestBody Payroll payroll) {
        return payrollService.updatePayroll(id, payroll);
    }

    // Delete a payroll record by ID
    @DeleteMapping("/delete/{id}")
    public void deletePayroll(@PathVariable Long id) {
        payrollService.deletePayroll(id);
    }

    // Get payrolls with basic salary above a certain amount
    @GetMapping("/salary-above/{amount}")
    public List<Payroll> getPayrollsAboveSalary(@PathVariable Double amount) {
        return payrollService.getPayrollsAboveSalary(amount);
    }

    // Get payrolls with basic salary below a certain amount
    @GetMapping("/salary-below/{amount}")
    public List<Payroll> getPayrollsBelowSalary(@PathVariable Double amount) {
        return payrollService.getPayrollsBelowSalary(amount);
    }

    // Get payrolls with basic salary exactly equal to a certain amount
    @GetMapping("/salary-equal/{amount}")
    public List<Payroll> getPayrollsEqualSalary(@PathVariable Double amount) {
        return payrollService.getPayrollsEqualSalary(amount);
    }
}
