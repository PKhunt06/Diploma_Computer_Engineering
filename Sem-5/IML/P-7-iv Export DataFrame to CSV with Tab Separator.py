""" P-7-iv To Write a DataFrame to a CSV File Using Tab Separator """

import pandas as pd

data = {
    'Id': [1, 2, 3, 4],
    'Name': ['David', 'John', 'Peter', 'Adam'],
    'City': ['GTU', 'BHU', 'VNS', 'BMU']
}

df = pd.DataFrame(data)

print('Original DataFrame :-\n', df)

df.to_csv('data.csv', sep='\t')

newdf = pd.read_csv('data.csv')

print('After reading csv file :-\n', newdf)
