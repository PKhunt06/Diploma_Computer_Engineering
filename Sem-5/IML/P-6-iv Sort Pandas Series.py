""" P-6-iv To Sort a Given Series """

import pandas as pd

s = pd.Series([1, 3, 5, 4, 8, 7])

print("Sorted series in Ascending order :-\n",
      s.sort_values(ascending=True))

print("Sorted series in Descending order :-\n",
      s.sort_values(ascending=False))
