""" P-12 Write a Python program using Scikit-learn to print the keys, number of rows and columns, feature names, and description of the given dataset. """

import pandas as pd
from sklearn.datasets import load_iris

iris = load_iris()

df = pd.DataFrame(iris.data, columns=iris.feature_names)

print("Keys :-\n", df.keys())

print("\nNumber of Rows & Columns :-\n", df.shape)

print("\nFeature Names :-\n", iris.feature_names)

print("\nDescription :-\n", iris.DESCR[:120], "...")
