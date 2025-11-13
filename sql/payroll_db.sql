CREATE DATABASE payroll_db;
USE payroll_db;

CREATE TABLE employees (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    department VARCHAR(255) NOT NULL,
    salary DOUBLE NOT NULL
);

CREATE TABLE payrolls (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    basic_salary DOUBLE NOT NULL,
    deductions DOUBLE NOT NULL,
    net_salary DOUBLE NOT NULL,
    employee_id BIGINT NOT NULL,  
    FOREIGN KEY (employee_id) REFERENCES employees(id) ON DELETE CASCADE
);
