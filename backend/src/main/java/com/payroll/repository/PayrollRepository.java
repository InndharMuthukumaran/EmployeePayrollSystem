package com.payroll.repository;

import com.payroll.model.Payroll;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PayrollRepository extends JpaRepository<Payroll, Long> {
    
    // Find payroll records where basic salary is greater than a specified amount
    List<Payroll> findByBasicSalaryGreaterThan(Double amount);

    // Find payroll records where basic salary is less than a specified amount
    List<Payroll> findByBasicSalaryLessThan(Double amount);

    // Find payroll records where basic salary is exactly a specified amount
    List<Payroll> findByBasicSalary(Double amount);

    // Find payroll records where net salary is greater than a specified amount
    List<Payroll> findByNetSalaryGreaterThan(Double amount);
}
