# 🔍 Selenium Automation Testing – DemoQA

This project is a basic automation testing practice built using **Selenium WebDriver with Java**. It focuses on testing different login and registration scenarios on the DemoQA website.

---

## 🚀 Project Overview

The goal of this project was to understand and practice:

- Web automation using Selenium WebDriver  
- Writing test scenarios for login and registration  
- Validating user inputs and error handling  
- Organizing test cases and project structure  

**Tested URL:**  
👉 https://demoqa.com/login  

---

## 🧪 Test Scenarios Covered

### 🔑 Login Functionality
- Verify login with valid username and password  
- Attempt login with invalid credentials  
- Check system behavior when login fields are left empty  
- Validate login action on button click  

### 📝 Registration Navigation
- Verify navigation from login page to registration page  
- Confirm successful redirection using URL validation  

### ⚙️ Browser & Navigation Testing
- Launch Chrome browser using WebDriver  
- Navigate to a given URL  
- Maximize browser window  
- Close browser session properly  

### 🔍 Locator Strategy Testing
- Identify elements using:
  - ID  
  - Class Name  
  - Link Text  
- Perform actions such as click, input, and navigation  

### 🌐 Basic UI Validation
- Check if elements are displayed on the page  
- Validate page load behavior using element presence  

---

## 📂 Project Structure

```

│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── org/
│   │           └── example/
│   │               └── Main.java
│   │
│   └── test/
│       └── java/
│           ├── chrometest.java
│           ├── logintest.java
│           ├── invalidlogin.java
│           ├── emptyfieldtest.java
│           ├── registertest.java
│           └── locatortest.java
│
├── screenshots/
│   └── (test execution screenshots)
│
├── Demoqatestcase.xlsx
├── pom.xml
└── README.md
```
---

## 🛠️ Technologies Used

- Java  
- Selenium WebDriver  
- IntelliJ IDEA  
- Maven (Dependency Management)  

---

## 📸 Screenshots

Screenshots of test executions are saved in the `screenshots/` folder.

---

## 📄 Test Cases

Detailed test cases are documented in:  
📁 `Demoqatestcase.xlsx`

---

## 📚 What I Learned

- Basics of Selenium WebDriver  
- Handling web elements using different locators  
- Writing simple automation scripts  
- Validating UI behavior through test scenarios  
- Structuring a small automation project  

---

## ⚠️ Notes

- This is a practice project focused on learning automation basics  
- Tests are executed individually (no framework like TestNG/JUnit used yet)  

---

## 🔮 Future Improvements

- Add TestNG or JUnit  
- Implement Page Object Model (POM)  
- Add reporting (Extent Reports / Allure)  
- Enable cross-browser testing  
