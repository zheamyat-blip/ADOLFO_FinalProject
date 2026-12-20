# ADOLFO_FinalProject
# Derivative by First Principles Simulator
# AI-Assistance Disclosure
ChatGPT was used as an AI assistance tool during the development of this project.

 * Assistance in drafting and improving the default and parameterized constructors, getters, setters, and calculation methods in DerivativeSimulator.java.

 * Assistance in implementing input validation, including checking for non-numeric, invalid, NaN, and infinite values.

 * Assistance in implementing the First Principles Definition of the Derivative and the exact derivative calculation using the power rule.

 * Assistance in organizing the parametric sweep using arrays and loops to calculate the difference quotient and absolute error for different step sizes.

 * Assistance in organizing user input, displaying mathematical results, and formatting the console output in ADOLFO_FinalProject.java.

 * Assistance in improving constructor validation by checking all input values before assigning them to the private attributes.

 * The final code was reviewed, tested, and understood to ensure that the implementation follows the required mathematical formulas and Object-Oriented Programming (OOP) principles.

Formulas Used
Quadratic Function

f(x) = ax² + bx + c

Function Evaluation at x+h

f(x+h) = a(x+h)² + b(x+h) + c

Difference Quotient

[f(x+h) - f(x)] / h

First Principles Definition of the Derivative

f'(x) = lim(h→0) [f(x+h) - f(x)] / h

Exact Derivative Using the Power Rule

f'(x) = 2ax + b

Absolute Error

Absolute Error = |Exact Derivative - Difference Quotient|

Where:

a = Coefficient of x²

b = Coefficient of x

c = Constant term

x = Given value of the variable

h = Small step size approaching zero

f(x) = Original function evaluated at x

f(x+h) = Function evaluated at x+h

f'(x) = Derivative of the function at x

Formula Verification
The formulas were checked using the First Principles Definition of the Derivative and manual calculations.

For verification, the following sample function and values were used:

Given:

a = 1

b = 0

c = 0

x = 3

h = 0.001

Function:

f(x) = x²

Step 1: Calculate the Original Function
f(x) = x²

f(3) = 3²

f(3) = 9

Step 2: Calculate the Function at x+h
f(x+h) = (x+h)²

f(3+0.001) = (3.001)²

f(3.001) = 9.006001

Step 3: Calculate the Difference Quotient
Difference Quotient = [f(x+h) - f(x)] / h

= (9.006001 - 9) / 0.001

= 0.006001 / 0.001

= 6.001

Step 4: Calculate the Exact Derivative
Using the First Principles Definition:

f'(x) = lim(h→0) [(x+h)² - x²] / h

= lim(h→0) [x² + 2xh + h² - x²] / h

= lim(h→0) [2xh + h²] / h

= lim(h→0) (2x + h)

= 2x

Substituting x = 3:

f'(3) = 2(3)

f'(3) = 6

Step 5: Calculate the Absolute Error
Absolute Error = |Exact Derivative - Difference Quotient|

= |6 - 6.001|

= 0.001

# Verification Result
The calculated derivative using the difference quotient with h = 0.001 is 6.001, which is approximately equal to the exact derivative of 6. The absolute error is 0.001.

The result demonstrates that as the step size (h) approaches zero, the difference quotient approaches the exact derivative. Small differences may occur because of numerical approximation and floating-point rounding.

The parametric sweep was also used to compare the difference quotient and absolute error at six different step sizes. The results demonstrate that the estimate generally becomes closer to the exact derivative as h decreases, although very small step sizes may introduce rounding effects.
