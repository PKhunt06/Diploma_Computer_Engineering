""" P-6 Write a Pandas program to implement the following operations.
P-6-i To Convert a NumPy Array to a Pandas Series """

import pandas as pd
import numpy as np

a = np.array([1, 2, 3, 4, 5])

s = pd.Series(a)

print("Converted to Series :-\n", s)
