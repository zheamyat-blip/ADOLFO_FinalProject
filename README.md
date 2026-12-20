# ADOLFO_FinalProject
Derivative by First Principles Simulator – AI-Assistance Disclosure

ChatGPT was used as an AI assistance tool during the development of this project.

Assistance in drafting and improving the default and parameterized constructors, getters, setters, and calculation methods in DerivativeSimulator.java.
Assistance in implementing input validation, including checking for non-numeric, invalid, and unsupported input values.
Assistance in implementing the derivative calculation using the First Principles Definition of the Derivative.
Assistance in organizing mathematical calculations using variables and methods to evaluate the function at a given value of x.
Assistance in implementing the calculation of f(x), f(x+h), and the difference quotient.
Assistance in organizing user input, displaying derivative results, and formatting the console output in ADOLFO_FinalProject.java.
Assistance in improving constructor validation by checking all input values before assigning them to the private attributes.
The final code was reviewed, tested, and understood to ensure that the implementation follows the correct mathematical formulas and Object-Oriented Programming (OOP) principles.
Formulas Used

1. First Principles Definition of the Derivative

text
f'(x) = lim(h→0) [f(x+h) - f(x)] / h


2. Difference Quotient

text
[f(x+h) - f(x)] / h


3. Function Evaluation

text
f(x)


4. Function Evaluation at x+h

text
f(x+h)


5. Derivative Approximation

text
f'(x) ≈ [f(x+h) - f(x)] / h

Where:
f(x) = Original function evaluated at x
f(x+h) = Function evaluated at x+h
x = Given value of the variable
h = Small increment approaching zero
f'(x) = Derivative of the function at x
Formula Verification

The formulas were checked using the First Principles Definition of the Derivative and manual calculations.

For verification, the following sample function and values were used:

Given:

text
f(x) = x²
x = 3
h = 0.001

Step 1: Calculate the Original Function
text
f(x) = x²
f(3) = 3²
f(3) = 9

Step 2: Calculate the Function at x+h
text
f(x+h) = (x+h)²
f(3+0.001) = (3.001)²
f(3.001) = 9.006001

Step 3: Calculate the Difference Quotient
text
[f(x+h) - f(x)] / h

= (9.006001 - 9) / 0.001

= 0.006001 / 0.001

= 6.001

Step 4: Determine the Exact Derivative Using First Principles
text
f'(x) = lim(h→0) [(x+h)² - x²] / h

= lim(h→0) [x² + 2xh + h² - x²] / h

= lim(h→0) [2xh + h²] / h

= lim(h→0) (2x + h)

= 2x


Substituting x = 3:

text
f'(3) = 2(3)

f'(3) = 6

Verification Result

The calculated derivative using the difference quotient with h = 0.001 is 6.001, which is approximately equal to the exact derivative of 6 obtained using the First Principles Definition.

The small difference is due to the value of h, which is an approximation approaching zero. As the value of h becomes smaller, the calculated derivative approaches the exact derivative.

The result confirms that the Derivative by First Principles Simulator correctly applies the mathematical definition of a derivative.

The program was also tested using different function inputs and values of x to verify the accuracy of the calculations and the proper implementation of the mathematical formulas and OOP principles.
