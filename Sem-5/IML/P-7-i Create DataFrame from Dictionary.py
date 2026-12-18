""" P-7 Write a Pandas program to implement the following operations.
P-7-i To Create a DataFrame from a Dictionary and Display It """

import pandas as pd

data = {
    'Name': ['Ankit', 'Raj', 'John', 'Zara'],
    'Age': [21, 20, 25, 23],
    'City': ['GTU', 'BHU', 'VNS', 'BMU']
}

df = pd.DataFrame(data)

print(df)
