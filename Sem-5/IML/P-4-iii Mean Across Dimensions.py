""" P-4-iii To Calculate Mean Across Dimensions in a 2D NumPy Array """

import numpy as np

a = np.array([[1, 2],
              [3, 4]])

print("Original array :-")
print(a)

b = np.mean(a, axis=0)
print("Mean of each column :-", b)

c = np.mean(a, axis=1)
print("Mean of each row :-", c)
