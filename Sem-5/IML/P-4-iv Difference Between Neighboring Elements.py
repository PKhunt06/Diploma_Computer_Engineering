""" P-4-iv To Calculate the Difference Between Neighboring Elements, Element-Wise, of a Given Array """

import numpy as np

a = np.array([1, 3, 4, 6, 10, 20])

print("Original array :-", a)

difference = np.diff(a)

print("Difference between elements :-", difference)
