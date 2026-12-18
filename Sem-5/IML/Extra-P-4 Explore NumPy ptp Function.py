""" Extra-P-4 Explore the ptp() function of NumPy. """

import numpy as np

arr = np.array([
    [4, 2, 6],
    [3, 8, 7]
])

print(np.ptp(arr))

print(np.ptp(arr, axis=0))

print(np.ptp(arr, axis=1))
