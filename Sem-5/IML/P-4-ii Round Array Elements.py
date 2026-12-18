""" P-4-ii To Round Elements of the Array to the Nearest Integer """

import numpy as np

a = np.array([1.6, 2.5, 3.3, 4.7, 5.2, 6.1])

print("Original array :-", a)

rounded = np.rint(a)

print("Rounded to nearest integer :-", rounded)
