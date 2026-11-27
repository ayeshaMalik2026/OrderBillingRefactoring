# Order Billing Refactoring

## Software Construction and Development – Assignment 02

**Project:** Order Billing Refactoring  
**Language:** Java  
**JDK:** 21  
**Build Tool:** Maven  
**Testing Framework:** JUnit 5  
**IDE:** Apache NetBeans

## 1. Project Overview

This project focuses on refactoring a legacy Order Billing System to improve its code quality, readability, maintainability, and extensibility.

The original system contained several code smells and violated important SOLID principles. The code was refactored into smaller, focused classes using object-oriented design principles and design patterns.

## 2. Objectives

- Identify and analyze code smells in legacy code.
- Identify violations of SOLID principles.
- Refactor large methods into smaller classes.
- Apply the Strategy Design Pattern for payment processing.
- Use interfaces for notification and repository services.
- Improve code organization and maintainability.
- Verify functionality using JUnit 5 tests.

## 3. Technologies Used

- Java 21
- Apache NetBeans
- Maven
- JUnit 5
- Git
- GitHub

## 4. Main Features

- Order validation
- Discount calculation
- Tax calculation
- Credit card payment processing
- EasyPaisa payment processing
- Cash on Delivery
- Email notification simulation
- SMS notification simulation
- File-based order storage

## 5. Project Structure

```text
OrderBillingRefactoring
│
├── pom.xml
├── .gitignore
├── README.md
├── CodeSmellsAndSOLID.md
│
└── src
    ├── main
    │   └── java
    │       └── com.uet.legacy
    │           ├── OrderBillingEngine.java
    │           ├── OrderService.java
    │           ├── PaymentStrategy.java
    │           ├── PaymentStrategyFactory.java
    │           ├── CreditCardPayment.java
    │           ├── EasyPaisaPayment.java
    │           ├── CashOnDeliveryPayment.java
    │           ├── DiscountCalculator.java
    │           ├── TaxCalculator.java
    │           ├── NotificationService.java
    │           ├── EmailNotification.java
    │           ├── SMSNotification.java
    │           ├── OrderRepository.java
    │           └── FileOrderRepository.java
    │
    └── test
        └── java
            └── com.uet.legacy
                ├── OrderBillingEngineTest.java
                ├── OrderServiceTest.java
                ├── DiscountCalculatorTest.java
                └── TaxCalculatorTest.java
```

## 6. Design Patterns and Principles

### Strategy Pattern
The Strategy Pattern was used to separate payment methods into individual classes.

### Single Responsibility Principle (SRP)
Responsibilities were divided into focused classes such as DiscountCalculator and TaxCalculator.

### Dependency Inversion Principle (DIP)
Interfaces were introduced for notification and order repository services.

### Repository Abstraction
OrderRepository provides an abstraction for saving order information.

## 7. Testing

JUnit 5 was used to test the original and refactored code.

The project includes **37 unit tests** covering:

- Original order billing functionality
- Refactored order service
- Invalid order data
- Discount calculations
- Tax calculations

All tests passed successfully during project verification.

## 8. How to Run the Project

1. Install JDK 21.
2. Install Apache NetBeans.
3. Clone or download this repository.
4. Open the project in NetBeans as a Maven project.
5. Allow Maven to download the required dependencies.
6. Run the tests using:

```bash
mvn test
```

## 9. GitHub Repository

https://github.com/ayeshaMalik2026/OrderBillingRefactoring

## 10. Conclusion

The Order Billing System was refactored to improve its structure, readability, and maintainability. The project demonstrates the practical application of SOLID principles, the Strategy Design Pattern, repository abstraction, and unit testing.

---

**Course:** Software Construction and Development  
**Assignment:** Assignment 02 – Refactoring Legacy Code  
**Department:** Software Engineering  
**University:** UET Peshawar – Abbottabad Campus
