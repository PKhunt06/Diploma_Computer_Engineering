""" P-7-ii To Sort the DataFrame First by 'Name' in Ascending Order """

import pandas as pd

data = {
    'Id': [1, 2, 3, 4],
    'Name': ['David', 'John', 'Peter', 'Adam']
}

df = pd.DataFrame(data)

df = df.sort_values(by='Name')

print('After Sorting :-\n', df)
