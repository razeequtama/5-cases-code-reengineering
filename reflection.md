# Code Refactoring Reflection

## Overview

This project involved refactoring five legacy code cases: **Webshop, Library, Payroll, Booking, and Grader**. Throughout the process, we explored how poor code structure affects software maintainability and how refactoring techniques and design patterns can improve code quality without changing existing behavior.

By identifying and addressing code smells such as God Classes, Long Methods, nested conditionals, duplicated code, and magic numbers, we learned the importance of separating responsibilities, reducing complexity, and writing modular, maintainable code.

## Key Learnings

### 1. Improving Code Structure and Reducing Complexity

One of the most significant outcomes of this project was the reduction in Cyclomatic Complexity across several methods. For example:

- `Payroll.pay()` decreased from **10 to 1**.
- `Booking.book()` decreased from **15 to 2**.

These improvements were achieved by breaking down complicated conditional logic into smaller, more focused components using techniques such as Extract Class, Extract Method, Strategy Pattern, and Polymorphism.

We learned that methods with fewer responsibilities are easier to understand, test, debug, and maintain.

### 2. Understanding the Trade-offs of Refactoring

Refactoring does not always mean reducing every metric. In some cases, the number of classes and Coupling Between Objects (CBO) increased because responsibilities were distributed among multiple objects.

For example, the Webshop case increased from 3 to 6 types. Although this introduced more collaborators, it also improved separation of concerns and cohesion.

This taught us that software quality cannot be measured by a single metric. A reasonable increase in coupling can be worthwhile when it results in a cleaner architecture and more maintainable code.

We also learned that refactoring should consider compatibility. In the Library case, we retained the existing `int` representation for days to avoid unnecessary compatibility issues.

### 3. Applying Design Patterns and Refactoring Techniques

Across the five cases, we applied several techniques to address different code smells:

- **Extract Class:** Separated responsibilities from God Classes into smaller, more focused classes.
- **Extract Method:** Divided long methods into smaller methods with clearer purposes.
- **Strategy Pattern:** Encapsulated interchangeable business rules and behaviors.
- **Polymorphism:** Replaced complicated conditional logic with specialized implementations.
- **Replace Conditional with Polymorphism:** Reduced nested and repetitive `if-else` statements.

These techniques helped us understand the importance of high cohesion, clear responsibilities, and the Open/Closed Principle.

### 4. Building Confidence Through Testing and TDD

Testing played an essential role throughout the project. We started with 5 characterization tests to capture the existing behavior of the legacy systems before making changes.

After refactoring, we maintained a total of 10 passing test suites, providing confidence that the original functionality remained intact.

We also applied Test-Driven Development (TDD) when implementing five new features:

1. **Webshop:** Added fallback shipping provider functionality.
2. **Library:** Implemented a maximum fine limit.
3. **Payroll:** Added support for a new north tax region.
4. **Booking:** Implemented buffer cleanup functionality.
5. **Grader:** Added support for numeric questions.

This process demonstrated how a well-structured codebase and reliable automated tests make adding new features safer and reduce the risk of introducing regressions.

## Challenges and Trade-offs

One of the main challenges was improving the structure of legacy code while preserving its existing behavior. Some methods contained deeply nested conditions or multiple responsibilities, making them difficult to modify safely.

Separating these responsibilities sometimes increased the number of classes and dependencies. However, we realized that this was a reasonable trade-off compared to maintaining large, tightly coupled classes.

Another important lesson was that refactoring should not be performed blindly. Characterization tests helped us understand the original behavior before changing the implementation, while automated tests helped verify that the changes did not break existing functionality.

## Individual Reflections

### Rafa

Working on the five refactoring cases helped me directly understand how code structure affects system maintainability. Breaking down complex conditional logic and God Classes into separate classes and policies reduced Cyclomatic Complexity significantly.

Although some metrics, such as CBO, increased, I learned that this trade-off can be worthwhile when it improves code organization and testability. Having characterization tests and passing test suites also gave me more confidence when implementing new features without breaking existing functionality.

### Raziq

Observing the changes in code metrics before and after refactoring gave me a better understanding of the relationship between code structure and maintainability.

The significant reduction in Cyclomatic Complexity demonstrated how Strategy, Polymorphism, and Extract Class can make complicated program flows easier to understand and test. I also learned that software engineering involves trade-offs: increasing the number of collaborators can be healthier than maintaining a rigid God Class.

With automated tests as a safety net, implementing new features became a much more confident and manageable process.

### Anggoro

Analyzing and refactoring the five cases helped me recognize the importance of writing high-quality code. I initially identified several recurring code smells, including God Classes, Long Methods, nested conditionals, duplicated code, and magic numbers.

Through techniques such as Extract Class, Extract Method, Strategy Pattern, and Polymorphism, I learned how to separate responsibilities and reduce unnecessary complexity.

The most valuable lesson was understanding the Open/Closed Principle through TDD. Adding new functionality without heavily modifying existing logic showed me the importance of designing software that is modular, extensible, and easy to maintain.

### Falah

Working on the five refactoring cases made me realize that code that appears to work correctly can still contain hidden problems. God Classes, Long Methods, and deeply nested conditional statements can make even small changes risky.

Separating responsibilities initially increased the number of classes, but it ultimately made the code cleaner and reduced complexity.

The most memorable part was implementing new features using TDD. Because we had already improved the structure and protected existing behavior with characterization tests, adding features such as fallback shipping, maximum fine limits, and numeric questions became much easier without significantly changing the main logic.

## Conclusion

Overall, this project taught us that refactoring is not simply about making code shorter or reducing metrics. It is about improving the internal structure of software so that it becomes easier to understand, test, extend, and maintain.

Through the five cases, we gained practical experience with refactoring techniques, design patterns, automated testing, and Test-Driven Development. We also learned that good software design involves making thoughtful trade-offs rather than optimizing every metric independently.

Most importantly, we now understand the value of writing code that can accommodate future changes without requiring major modifications to existing functionality. These lessons will guide us toward developing more modular, reliable, and maintainable software in future projects.