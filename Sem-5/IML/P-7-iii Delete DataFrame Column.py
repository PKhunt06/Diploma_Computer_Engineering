""" P-7-iii To Delete One Specific Column from the DataFrame """

import pandas as pd

data = {
    'Id': [1, 2, 3, 4],
    'Name': ['David', 'John', 'Peter', 'Adam'],
    'City': ['GTU', 'BHU', 'VNS', 'BMU']
}

df = pd.DataFrame(data)

print('After Dropping City column :-\n', df.drop('City', axis=1))
