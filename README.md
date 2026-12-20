# ADOLFO_FinalProject
Derivative by First Principles Simulator AI-Assistance Disclosure
ChatGPT was used as an AI assistance tool during the development of this project.

Assistance in drafting and improving the default and parameterized constructors, getters, setters, and calculation methods in DerivativeSimulator.java.

Assistance in implementing input validation, including checking for non-numeric, invalid, and unsupported input values.

Assistance in implementing the derivative calculation using the First Principles Definition of the Derivative.

Assistance in organizing the mathematical calculations using variables and methods to evaluate the function at a given value of 
x
x.

Assistance in implementing the calculation of 
f
(
x
)
f(x), 
f
(
x
+
h
)
f(x+h), and the difference quotient.

Assistance in organizing user input, displaying derivative results, and formatting the console output in ADOLFO_FinalProject.java.

Assistance in improving constructor validation by checking all input values before assigning them to the private attributes.

The final code was reviewed, tested, and understood to ensure that the implementation follows the correct mathematical formulas and Object-Oriented Programming (OOP) principles.

Formulas Used
First Principles Definition of the Derivative

f
′
(
x
)
=
lim
⁡
h
→
0
f
(
x
+
h
)
−
f
(
x
)
h
f 
′
 (x)= 
h→0
lim
​
  
h
f(x+h)−f(x)
​
 
Difference Quotient

f
(
x
+
h
)
−
f
(
x
)
h
h
f(x+h)−f(x)
​
 
Function Evaluation

f
(
x
)
f(x)
Function Evaluation at 
x
+
h
x+h

f
(
x
+
h
)
f(x+h)
Derivative Approximation

f
′
(
x
)
≈
f
(
x
+
h
)
−
f
(
x
)
h
f 
′
 (x)≈ 
h
f(x+h)−f(x)
​
 
Where:

f
(
x
)
f(x) = Original function evaluated at 
x
x

f
(
x
+
h
)
f(x+h) = Function evaluated at 
x
+
h
x+h

x
x = Given value of the variable

h
h = Small increment approaching zero

f
′
(
x
)
f 
′
 (x) = Derivative of the function at 
x
x

Formula Verification
The formulas were checked using the First Principles Definition of the Derivative and manual calculations.

For verification, the following sample function and values were used:

Given:

f
(
x
)
=
x
2
f(x)=x 
2
 
x
=
3
,
h
=
0.001
x=3,h=0.001
Step 1: Calculate the Original Function

f
(
x
)
=
x
2
f(x)=x 
2
 
f
(
3
)
=
3
2
f(3)=3 
2
 
f
(
3
)
=
9
f(3)=9
Step 2: Calculate the Function at 
x
+
h
x+h

f
(
x
+
h
)
=
(
x
+
h
)
2
f(x+h)=(x+h) 
2
 
f
(
3
+
0.001
)
=
(
3.001
)
2
f(3+0.001)=(3.001) 
2
 
f
(
3.001
)
=
9.006001
f(3.001)=9.006001
Step 3: Calculate the Difference Quotient

f
(
x
+
h
)
−
f
(
x
)
h
h
f(x+h)−f(x)
​
 
=
9.006001
−
9
0.001
= 
0.001
9.006001−9
​
 
=
0.006001
0.001
= 
0.001
0.006001
​
 
=
6.001
=6.001
Step 4: Determine the Derivative

Using the First Principles Definition:

f
′
(
x
)
=
lim
⁡
h
→
0
(
x
+
h
)
2
−
x
2
h
f 
′
 (x)= 
h→0
lim
​
  
h
(x+h) 
2
 −x 
2
 
​
 
Expanding:

f
′
(
x
)
=
lim
⁡
h
→
0
x
2
+
2
x
h
+
h
2
−
x
2
h
f 
′
 (x)= 
h→0
lim
​
  
h
x 
2
 +2xh+h 
2
 −x 
2
 
​
 
Simplifying:

f
′
(
x
)
=
lim
⁡
h
→
0
(
2
x
+
h
)
f 
′
 (x)= 
h→0
lim
​
 (2x+h)
Taking the limit:

f
′
(
x
)
=
2
x
f 
′
 (x)=2x
Substituting 
x
=
3
x=3:

f
′
(
3
)
=
2
(
3
)
f 
′
 (3)=2(3)
f
′
(
3
)
=
6
f 
′
 (3)=6

Verification Result
The calculated derivative using the difference quotient with 
h
=
0.001
h=0.001 is 6.001, which is approximately equal to the exact derivative of 6 obtained using the First Principles Definition.

The small difference is due to the value of 
h
h, which is an approximation approaching zero. As the value of 
h
h becomes smaller, the calculated derivative approaches the exact derivative.

The result confirms that the Derivative by First Principles Simulator correctly applies the mathematical definition of a derivative. The program was also tested using different function inputs and values of 
x
x to verify the accuracy of the calculations and the proper implementation of the mathematical formulas and OOP principles.
