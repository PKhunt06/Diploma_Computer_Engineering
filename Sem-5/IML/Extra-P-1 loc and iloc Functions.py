""" Extra-P-1 Write a Python program which describes the usage of loc() and iloc() functions. """

import pandas as pd

df = pd.DataFrame({
    'Name': ['Ankit', 'Raj', 'John', 'Zara'],
    'Age': [21, 20, 25, 23],
    'City': ['GTU', 'BHU', 'VNS', 'BMU']
}, index=['a', 'b', 'c', 'd'])

print('Original DataFrame:-\n', df, '\n')

print('Using LOC :-\n', df.loc['a':'b'], '\n')

print('Using ILOC :-\n', df.iloc[1], '\n')
