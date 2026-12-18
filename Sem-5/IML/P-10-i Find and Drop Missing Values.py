""" P-10 Write a Pandas program to implement the following operations.
P-10-i To Find and Drop the Missing Values from the Given Dataset """

import pandas as pd
import numpy as np

data = {
    'Name': ['Ankit', np.nan, 'John', 'Zara'],
    'Roll No': [1, 2, np.nan, 4],
    'Marks': [85, 90, 89, np.nan]
}

df = pd.DataFrame(data)

print('Original Data :-\n', df)

print('\nAfter dropping missing values :-\n', df.dropna())
