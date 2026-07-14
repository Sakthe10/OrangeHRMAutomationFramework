# OrangeHRM Automation Framework

## 📌 Project Overview

This project is an automation testing framework developed using **Java, Selenium WebDriver, TestNG, Maven, and the Page Object Model (POM)**. It automates key functionalities of the OrangeHRM application and demonstrates industry-standard automation testing practices.

---

## 🚀 Features

- ✅ Login Automation
- ✅ Add Employee
- ✅ Search Employee
- ✅ Logout
- ✅ Screenshot Capture
- ✅ Reusable Page Object Model (POM)
- ✅ Maven Project Structure
- ✅ TestNG Test Execution

---

## 🛠️ Technologies Used

- Java
- Selenium WebDriver
- TestNG
- Maven
- Eclipse IDE
- Git & GitHub

---

## 📂 Project Structure

```
OrangeHRMAutomationFramework
│
├── screenshots
│
├── src
│   ├── main
│   │   └── java
│   │       └── com.sakthe
│   │           ├── base
│   │           ├── pages
│   │           └── utilities
│   │
│   └── test
│       └── java
│           └── com.sakthe.tests
│
├── pom.xml
├── testng.xml
└── README.md
```

---

## 🧪 Automated Test Cases

### ✅ Login Test
- Launch OrangeHRM application
- Login with valid credentials
- Verify Dashboard is displayed

### ✅ Add Employee Test
- Navigate to PIM
- Click Add Employee
- Enter employee details
- Save employee
- Capture screenshot

### ✅ Search Employee Test
- Navigate to Employee List
- Search employee by name
- Verify employee record is displayed
- Capture screenshot

### ✅ Logout Test
- Click Profile
- Click Logout
- Verify Login page is displayed
- Capture screenshot

---

## ▶️ How to Run the Project

1. Clone the repository

```bash
git clone https://github.com/Sakthe10/OrangeHRMAutomationFramework.git
```

2. Open the project in Eclipse.

3. Update Maven Dependencies.

4. Run any TestNG test or execute `testng.xml`.

---

## 📸 Sample Screenshots

The `screenshots` folder contains screenshots captured during successful test execution.

- Login
- Add Employee
- Search Employee
- Logout

---

## 📖 Design Pattern Used

- Page Object Model (POM)

This framework separates page locators and page actions from test scripts, making the code reusable, maintainable, and easy to understand.

---

## 🎯 Learning Outcomes

This project helped me gain practical experience in:

- Selenium WebDriver
- TestNG Framework
- Maven Project Management
- Page Object Model (POM)
- Explicit Waits
- Screenshot Capture
- Git & GitHub
- Automation Framework Design

---

## 👨‍💻 Author

**Sakthe KB**

GitHub: https://github.com/Sakthe10

---

## ⭐ Future Enhancements

- Data-Driven Testing
- Cross Browser Testing
- Extent Reports
- Log4j Logging
- Jenkins CI/CD Integration
