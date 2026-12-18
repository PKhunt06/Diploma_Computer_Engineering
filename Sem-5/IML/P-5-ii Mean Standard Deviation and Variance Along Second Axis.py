""" P-5-ii To Compute the Mean, Standard Deviation, and Variance of a Given Array Along the Second Axis """

import numpy as np

a = np.array([1, 2, 5, 6, 3])

print("Original array :-", a)

mean = np.mean(a)
print("Mean value :-", mean)

std = np.std(a)
print("Standard deviation value :-", std)

var = np.var(a)
print("Variance value :-", var)
