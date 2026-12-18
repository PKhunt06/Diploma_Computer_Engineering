""" Extra-P-3 Plot a scatter graph of the Diabetes dataset using the Scikit-learn library. """

import matplotlib.pyplot as plt
from sklearn.datasets import load_diabetes

data = load_diabetes()

X = data.data
feature_names = data.feature_names

x_index = 2
y_index = 3

plt.scatter(
    X[:, x_index],
    X[:, y_index],
    c='blue',
    edgecolor='k',
    alpha=0.7
)

plt.xlabel(feature_names[x_index])
plt.ylabel(feature_names[y_index])
plt.title('Scatter plot of Diabetes Dataset features')

plt.show()
