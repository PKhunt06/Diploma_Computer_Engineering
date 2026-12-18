""" Extra-P-2 Write a Python program to implement Group By aggregation in Pandas. """

import pandas as pd

data = pd.DataFrame({
    'Name': ['Ankit', 'Raj', 'John', 'Zara', 'Raj'],
    'Age': [21, 20, 25, 23, 20],
    'City': ['GTU', 'BHU', 'VNS', 'BMU', 'BHU']
})

print(data)

data.groupby('Name')

print(data.groupby('Name').groups)
