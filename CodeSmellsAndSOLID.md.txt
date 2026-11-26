# Assignment 02: Refactoring Legacy Code

## Task 2: Bad Code Smells and SOLID Violations Audit

**Course:** Software Construction & Development

**Project:** Order Billing Refactoring

---

# Part A: Code Smells

The original `OrderBillingEngine.java` contains the following code smells:

| No. | Code Smell | Location | Problem | Proposed Solution |
|---|---|---|---|---|
| 1 | Long Method | Lines 8–56 | The processOrder() method performs many different tasks, making it difficult to understand. | Divide the method into smaller methods and separate classes. |
| 2 | Magic Numbers | Lines 21–30 | Discount percentages and tax rates are directly written in the code. | Use named constants for discount and tax values. |
| 3 | Nested Conditional Logic | Lines 20–46 | Many if-else conditions make payment and discount logic complicated. | Apply the Strategy Pattern and separate the conditions into different classes. |
| 4 | Direct File I/O | Lines 47–50 | The main billing class directly writes order information into a file. | Create a separate OrderRepository class for file operations. |
| 5 | Tight Coupling | Lines 50–55 | The main class directly handles email and SMS notifications. | Create a NotificationService interface and separate notification classes. |
| 6 | Primitive Obsession | Lines 19–30 and 32–33 | Strings and numbers are used to represent important business concepts such as customer type and payment method. | Use suitable types such as enums and dedicated classes. |

---

# Part B: SOLID Principle Violations

## 1. Single Responsibility Principle (SRP)

**Meaning:** A class should have only one main responsibility.

**Problem:** The OrderBillingEngine class performs many different tasks, including input validation, discount calculation, tax calculation, payment processing, file saving, and notifications.

**Solution:** Divide these responsibilities into separate classes, such as DiscountCalculator, TaxCalculator, OrderRepository, and NotificationService.

## 2. Open/Closed Principle (OCP)

**Meaning:** Software should be open for extension but closed for modification.

**Problem:** The existing payment code uses multiple if-else conditions. If we want to add a new payment method, such as JazzCash, we must modify the existing code.

**Solution:** Use the PaymentStrategy interface and create separate classes for each payment method. New payment methods can then be added without modifying existing payment classes.

## 3. Dependency Inversion Principle (DIP)

**Meaning:** High-level classes should depend on abstractions rather than concrete implementations.

**Problem:** OrderBillingEngine directly depends on FileWriter and directly handles notification operations.

**Solution:** Create interfaces such as OrderRepository and NotificationService. The main service should use these abstractions instead of directly depending on implementation details.

---

# Conclusion

The original OrderBillingEngine contains several code smells and violates important SOLID principles. These problems make the program difficult to understand, maintain, and extend.

To solve these problems, the code will be refactored into smaller and focused classes. The Strategy Pattern and SOLID principles will be applied to make the software more organized, flexible, and maintainable.