// Switch Between Sections with Fade Effect
function showSection(sectionId) {
    document.querySelectorAll("section").forEach(section => {
        section.hidden = true;
        section.style.opacity = "0";
    });

    const activeSection = document.getElementById(sectionId);
    activeSection.hidden = false;

    setTimeout(() => {
        activeSection.style.opacity = "1";
    }, 10);
}

// Add Employee
document.getElementById("employeeForm").addEventListener("submit", function(event) {
    event.preventDefault();

    const name = document.getElementById("name").value;
    const department = document.getElementById("department").value;
    const salary = parseFloat(document.getElementById("salary").value);

    fetch("http://localhost:8080/employees/add", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ name, department, salary })
    }).then(response => response.json())
      .then(() => {
        alert("Employee Added!");
        loadEmployees();
    });
});

// Load Employees
function loadEmployees() {
    fetch("http://localhost:8080/employees/all")
        .then(response => response.json())
        .then(data => displayEmployees(data));
}

// Display Employees in Table
function displayEmployees(data) {
    // If data is not an array, wrap it in an array (if it's not null)
    if (!Array.isArray(data)) {
        data = data ? [data] : [];
    }
    
    const table = document.getElementById("employeeTable");
    table.innerHTML = `<tr><th>ID</th><th>Name</th><th>Department</th><th>Salary</th></tr>`;
    
    data.forEach(emp => {
        table.innerHTML += 
            `<tr>
                <td>${emp.id}</td>
                <td>${emp.name}</td>
                <td>${emp.department}</td>
                <td>${emp.salary}</td>
            </tr>`;
    });

    table.style.display = "none";  // Hide temporarily
    table.offsetHeight;  // Force reflow
    table.style.display = "table"; // Show again
}

// Update Employee
document.getElementById("updateEmployeeForm").addEventListener("submit", function(event) {
    event.preventDefault();

    const id = document.getElementById("updateId").value;
    const name = document.getElementById("updateName").value;
    const department = document.getElementById("updateDepartment").value;
    const salary = parseFloat(document.getElementById("updateSalary").value);

    fetch(`http://localhost:8080/employees/update/${id}`, {
        method: "PUT",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ name, department, salary })
    }).then(response => response.json())
      .then(() => {
        alert("Employee Updated!");
        loadEmployees();
    });
});

// Delete Employee
document.getElementById("deleteEmployeeForm").addEventListener("submit", function(event) {
    event.preventDefault();

    const id = document.getElementById("deleteId").value;

    fetch(`http://localhost:8080/employees/delete/${id}`, {
        method: "DELETE"
    }).then(() => {
        alert("Employee Deleted!");
        loadEmployees();
    });
});

// Filter Employees
document.getElementById("filterForm").addEventListener("submit", function(event) {
    event.preventDefault();

    const filterType = document.getElementById("filterType").value;
    const filterValue = document.getElementById("filterValue").value;
    let url = "http://localhost:8080/employees/";

    switch (filterType) {
        case "salaryLess":
            url += `salary-below/${filterValue}`;
            break;
        case "salaryEqual":
            url += `salary-equal/${filterValue}`;
            break;
        case "salaryAbove":
            url += `salary-above/${filterValue}`;
            break;
        case "department":
            url += `department/${filterValue}`;
            break;
        case "id":
            url += `${filterValue}`;
            break;
        case "name":
            url += `name/${filterValue}`;
            break;
        default:
            alert("Invalid filter selected.");
            return;
    }

    fetch(url)
        .then(response => response.json())
        .then(data => displayEmployees(data));
});

// Payroll Calculation (Updated to Include Employee ID)
document.getElementById("payrollForm").addEventListener("submit", function(event) {
    event.preventDefault();

    const basicSalary = parseFloat(document.getElementById("basicSalary").value);
    const deductions = parseFloat(document.getElementById("deductions").value);
    const employeeId = document.getElementById("employeeId").value; // New field

    fetch("http://localhost:8080/payrolls/add", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ 
            basicSalary, 
            deductions, 
            netSalary: basicSalary - deductions,
            employee: { id: employeeId }  // Include employee reference
        })
    }).then(response => response.json())
      .then(() => {
        alert("Payroll Added!");
        loadPayrolls();
    });
});

// Load Payrolls
function loadPayrolls() {
    fetch("http://localhost:8080/payrolls/all")
        .then(response => response.json())
        .then(data => displayPayrolls(data));
}

function displayPayrolls(data) {
    const payrollList = document.getElementById("payrollList");
    payrollList.innerHTML = "";  // Clear previous data

    data.forEach(payroll => {
        let li = document.createElement("li");
        li.textContent = `Employee ID: ${payroll.employeeId}, Basic: $${payroll.basicSalary}, Deductions: $${payroll.deductions}, Net: $${payroll.netSalary}`;
        payrollList.appendChild(li);
    });
}


// Initial Load
loadEmployees();
loadPayrolls();
