""" P-13 Write a Python program to implement the K-Nearest Neighbour (KNN) supervised machine learning algorithm for the given dataset. """

from sklearn.neighbors import KNeighborsClassifier
from sklearn.model_selection import train_test_split
from sklearn.datasets import load_iris

iris = load_iris()

X = iris.data
y = iris.target

X_train, X_test, y_train, y_test = train_test_split(
    X, y, test_size=0.2, random_state=42
)

knn = KNeighborsClassifier(n_neighbors=7)

knn.fit(X_train, y_train)

print("Predicted :-", knn.predict(X_test))
