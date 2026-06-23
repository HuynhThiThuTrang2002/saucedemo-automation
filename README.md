# 🚀 SauceDemo Automation Framework

## 📌 Project Overview

This project is an end-to-end automation testing framework developed for the SauceDemo e-commerce application using Java, Selenium WebDriver, and TestNG.

The framework is designed following industry-standard practices such as Page Object Model (POM), reusable components, data-driven testing, and test execution reporting.

---

## 🎯 Objectives

* Automate critical business flows of an e-commerce application
* Apply Page Object Model (POM) design pattern
* Build a maintainable and scalable automation framework
* Improve test execution efficiency and reliability
* Demonstrate automation testing skills and framework design knowledge

---

## 🛠 Technology Stack

| Technology         | Purpose                  |
| ------------------ | ------------------------ |
| Java               | Programming Language     |
| Selenium WebDriver | Browser Automation       |
| TestNG             | Test Framework           |
| Maven              | Dependency Management    |
| Git & GitHub       | Version Control          |
| Page Object Model  | Framework Design Pattern |

---

## 🏗 Framework Architecture

```text
src/test/java
│
├── pages
│   ├── BasePage
│   ├── LoginPage
│   ├── ProductPage
│   ├── CartPage
│   ├── CheckoutPage
│   └── ConfirmationPage
│
├── tests
│   ├── LoginTest
│   ├── ProductTest
│   ├── CartTest
│   └── CheckoutTest
│
├── utils
│   ├── DriverManager
│   └── ConfigReader
│
├── listeners
│   └── TestListener
│
└── resources
    └── config.properties
```

---

## ✨ Framework Features

### Page Object Model (POM)

* Separate UI elements from test logic
* Easier maintenance
* Better code reusability
* Improved scalability

### BasePage

Common reusable methods:

* click()
* sendKeys()
* getText()
* Explicit Wait handling

### BaseTest

Responsible for:

* Browser setup
* Browser teardown
* Test initialization

### DriverManager

Supports browser management and future multi-browser execution.

### DataProvider

Supports data-driven testing by executing the same test with multiple datasets.

### TestNG Listener

Automatically captures screenshots when a test fails to assist debugging.

---

## ✅ Automated Test Scenarios

### Login

* Login with valid credentials
* Login with locked user
* Verify login success
* Verify error messages

### Product

* Display product list
* Add product to cart
* Verify cart quantity

### Cart

* Verify selected product appears in cart

### Checkout

* Complete checkout process
* Verify order confirmation message

---

## 🔄 Test Flow Example

```text
Login
 ↓
Product Page
 ↓
Add Product To Cart
 ↓
Cart Page
 ↓
Checkout Information
 ↓
Order Confirmation
```

---

## 📈 Key Concepts Applied

* Object-Oriented Programming (OOP)
* Inheritance
* Encapsulation
* Constructor Injection
* Page Object Model
* Explicit Wait
* Data-Driven Testing
* Listener Pattern

---

## 📷 Failure Handling

When a test fails:

* Screenshot is captured automatically
* Failure information is logged
* Easier root cause analysis

---

## 🚀 Future Improvements

Planned enhancements:

* Multi-browser execution (Chrome, Firefox, Edge)
* Parallel execution with TestNG
* Extent Report integration
* Jenkins CI/CD integration
* External test data management (Excel/JSON)
* Cross-browser testing support

---

## 👩‍💻 Author

Huynh Thi Thu Trang

Manual Tester transitioning to Automation Testing.

Experienced in:

* Manual Testing
* Test Case Design
* Bug Reporting
* Azure DevOps
* Selenium WebDriver
* TestNG
* Java

---

## 📬 Contact

GitHub: https://github.com/HuynhThiThuTrang2002

Email: httt5050@gmail.com
