""" P-5 Write a NumPy program to implement the following operations.
P-5-i To Find the Maximum and Minimum Value of a Given Flattened Array """

import numpy as np

a = np.array([[1, 2, 5],
              [6, 8, 10]])

print("Original array :-", a)

max = np.amax(a)
print("Maximum value :-", max)

min = np.amin(a)
print("Minimum value :-", min)
