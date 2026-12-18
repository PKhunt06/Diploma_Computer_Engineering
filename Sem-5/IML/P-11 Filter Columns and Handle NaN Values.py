""" P-11 Write a Pandas program to filter all columns where all entries are present, check which rows and columns have NaN values, 
and finally drop rows with any NaN values from the given dataset. """

import pandas as pd
import numpy as np

data = pd.DataFrame({
    'Name': ['Ankit', np.nan, 'John', 'Zara'],
    'Roll No': [1, 2, np.nan, 4],
    'Marks': [85, 90, 89, np.nan]
})

print("Original Data :-\n", data)

print("\nCheck where values are missing :-\n", data.isnull())

print("\nCheck where values are not missing :-\n", data.notnull())

print("\nColumns with all entries present :-\n", data.notnull().all())

print("\nRows containing NaN values :-\n", data.isnull().any(axis=1))

print("\nColumns containing NaN values :-\n", data.isnull().any())

print("\nData after dropping rows with NaN values :-\n", data.dropna())
