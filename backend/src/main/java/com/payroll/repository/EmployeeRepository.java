package com.payroll.repository;

import com.payroll.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    // Find employees by name
    List<Employee> findByName(String name);

    // Find employees by department
    List<Employee> findByDepartment(String department);

    // Find employees with salary greater than a specified amount
    List<Employee> findBySalaryGreaterThan(Double salary);

    // Find employees with salary less than a specified amount
    List<Employee> findBySalaryLessThan(Double salary);

    // Find employees with salary equal to a specified amount
    List<Employee> findBySalary(Double salary);
}
