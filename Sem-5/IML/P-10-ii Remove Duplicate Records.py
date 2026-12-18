""" P-10-ii To Remove the Duplicates from the Given Dataset """

import pandas as pd

data = {
    'Name': ['Ankit', 'John', 'John', 'Zara', 'Ankit'],
    'Roll No': [1, 2, 2, 3, 1],
    'Marks': [85, 90, 90, 89, 85]
}

df = pd.DataFrame(data)

print('Original Data :-\n', df)

print('\nAfter dropping duplicate values :-\n', df.drop_duplicates())
