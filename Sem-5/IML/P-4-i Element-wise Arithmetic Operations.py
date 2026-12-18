""" P-4 Write a NumPy program to implement the following operations.
P-4-i To Add, Subtract, Multiply, and Divide Arguments Element-Wise """

import numpy as np

a = np.array([1, 2, 3, 4, 5])
b = np.array([6, 7, 8, 9, 10])

print("Original array :-", a, b)

addition = np.add(a, b)
subtraction = np.subtract(a, b)
multiplication = np.multiply(a, b)
division = np.divide(a, b)

print("Addition :-", addition)
print("Subtraction :-", subtraction)
print("Multiplication :-", multiplication)
print("Division :-", division)
