""" P-3 Write a NumPy program to implement the following operations.
P-3-i To Split an Array of 14 Elements into 3 Arrays, Each with 2, 4, and 8 Elements in the Original Order """

import numpy as np

arr = np.arange(1, 15)

print("Original Array :-", arr)

arr1 = np.split(arr, [2, 6])

print("Array after split :-", arr1)
