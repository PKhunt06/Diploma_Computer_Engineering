""" P-6-ii To Convert the First Column of a DataFrame into a Series """

import pandas as pd

df = pd.DataFrame([[1, 'a'],
                   [2, 'b'],
                   [3, 'c']])

f_column = df[0]

print("1st column as Series :-\n", f_column)
