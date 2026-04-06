🔍 Selenium Automation Testing – DemoQA

This project is a basic automation testing practice built using Selenium WebDriver with Java. It focuses on testing different login and registration scenarios on the DemoQA website.

🚀 Project Overview

The goal of this project was to understand and practice:

Web automation using Selenium WebDriver
Writing test scenarios for login and registration
Validating user inputs and error handling
Organizing test cases and project structure

The tests are performed on:
👉 https://demoqa.com/login

🧪 Test Scenarios Covered
🔑 Login Functionality
Verify login with valid username and password
Attempt login with invalid credentials
Check system behavior when login fields are left empty
Validate whether the login action triggers correctly on button click
📝 Registration Navigation
Verify navigation from login page to registration page
Confirm successful redirection using URL validation
⚙️ Browser & Navigation Testing
Launch Chrome browser using WebDriver
Navigate to a given URL
Maximize browser window
Close browser session properly
🔍 Locator Strategy Testing
Identify elements using different locator strategies:
ID
Class Name
Link Text
Perform actions using located elements (click, input, navigation)

📂 Project Structure
Selenium/
│
├── src/
│   ├── main/java/
│   │   └── org.example/
│   │       └── Main.java
│   │
│   ├── test/java/
│   │   ├── chrometest.java
│   │   ├── logintest.java
│   │   ├── invalidlogin.java
│   │   ├── emptyfieldtest.java
│   │   ├── registertest.java
│   │   └── locatortest.java
│
├── screenshots/
│   └── (test execution screenshots)
│
├── Demoqatestcase.xlsx
├── pom.xml
└── README.md

🛠️ Technologies Used
Java
Selenium WebDriver
IntelliJ IDEA
Maven (for dependency management)

📸 Screenshots

Screenshots of test executions are saved in the screenshots/ folder.

📄 Test Cases

Detailed test cases are documented in:
📁 Demoqatestcase.xlsx

📚 What I Learned
Basics of Selenium WebDriver
Handling web elements using different locators
Writing simple automation scripts
Validating UI behavior through test scenarios
Structuring a small automation project
