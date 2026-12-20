# ADOLFO_FinalProject
# Derivative by First Principles Simulator

## Assigned project
**Student:** Zhea Elaine Adolfo  
**Project title:** Derivative by First Principles Simulator

## Project description
This beginner-friendly Java console program uses a quadratic polynomial:

f(x) = ax^2 + bx + c

It compares:
1. The difference quotient from first principles: [f(x + h) - f(x)] / h
2. The exact derivative using the power rule: f'(x) = 2ax + b

The program tests several step sizes (h) and displays the estimate and absolute error in a formatted table.

## Files
- `DerivativeSimulator.java` — domain/model class. It stores the coefficients privately, validates values, and performs the calculations.
- `DerivativeSimulatorApp.java` — driver class. It accepts user input, runs the step-size sweep, and displays the results.

## How to compile and run
Place both Java files in the same folder. Open a terminal in that folder and run:

```bash
javac DerivativeSimulator.java DerivativeSimulatorApp.java
java DerivativeSimulatorApp
```

## OOP requirements shown
- **Multi-class separation:** model class and driver class are in separate Java files.
- **Encapsulation:** polynomial coefficients and step size are private.
- **Constructors:** both default and parameterized constructors are included.
- **Validated mutators and accessors:** setters check values; getters provide safe access.
- **Behavioral methods:** function evaluation, difference quotient, exact derivative, absolute error, current-step calculation, and polynomial description.
- **Parametric sweep:** an array of h values is processed using a loop, and `printf` displays an aligned table.

## Formula verification
For f(x) = ax^2 + bx + c:

f(x + h) = a(x + h)^2 + b(x + h) + c

[f(x + h) - f(x)] / h
= [a(x + h)^2 + b(x + h) + c - (ax^2 + bx + c)] / h
= [2axh + ah^2 + bh] / h
= 2ax + ah + b

As h approaches 0, 2ax + ah + b approaches 2ax + b.

The exact derivative by the power rule is:

f'(x) = 2ax + b

Therefore, the first-principles estimate approaches the exact derivative as h approaches 0.

## AI assistance disclosure
AI assistance was used to help organize the Java class structure, comments, input/output flow, and formula explanation. The formulas were checked by expanding f(x + h), simplifying the difference quotient, and comparing its limit as h approaches 0 with the power-rule derivative. The student should compile, run, test different coefficients and x-values, and be prepared to explain and modify the code during the oral defense.

