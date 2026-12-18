""" P-6-iii To Create the Mean and Standard Deviation of the Data of a Given Series """

import pandas as pd

s = pd.Series([1, 2, 3, 4, 5])

print("Mean :-", s.mean())
print("Standard Deviation :-", s.std())
