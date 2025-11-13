# Employee Payroll Management System 💼

A full-stack **Employee Payroll Management System** built using **Spring Boot**, **HTML**, **CSS**, **JavaScript**, and **MySQL**.  
This system allows administrators to manage employee records, payroll generation, and salary details efficiently through a simple and responsive web interface.

---

## 🚀 Features
- 👤 Add, edit, and delete employee records  
- 💰 Manage payroll data with automatic salary calculations  
- 🔍 Filter and search employees by salary or ID  
- 🧾 Generate and download payroll reports (PDF feature planned)  
- 🗄️ MySQL database integration  
- 🖥️ Simple and user-friendly frontend interface  

---

## 🛠️ Technologies Used
- **Backend:** Spring Boot (Java)
- **Frontend:** HTML5, CSS3, JavaScript
- **Database:** MySQL
- **Build Tool:** Maven

---

## ⚙️ Setup Instructions

### 1. Clone the Repository
```bash
git clone https://github.com/your-username/EmployeePayrollSystem.git
cd EmployeePayrollSystem/backend
### ⚙️ Database Configuration (MySQL)

Edit `src/main/resources/application.properties` to match your MySQL setup:

```properties
# Database Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/payroll_db?useSSL=false&allowPublicKeyRetrieval=true
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# Hibernate Configuration
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
spring.jpa.hibernate.ddl-auto=update

# Spring Debugging (optional)
server.error.include-message=always
server.error.include-stacktrace=always

# Disable Flyway if not used
spring.flyway.enabled=false
spring.security.csrf.enabled=false

mysql -u root -p payroll_db < ../sql/payroll_db.sql

mvn clean install
mvn spring-boot:run
