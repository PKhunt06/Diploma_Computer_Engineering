""" P-14 Write a Python program to implement a machine learning algorithm for the given dataset using an Unsupervised Learning Algorithm. """

import matplotlib.pyplot as plt
from sklearn.datasets import load_wine
from sklearn.cluster import KMeans
from sklearn.preprocessing import StandardScaler

data = load_wine()

X = StandardScaler().fit_transform(data.data)

kmeans = KMeans(n_clusters=3, random_state=0)

labels = kmeans.fit_predict(X)

centers = kmeans.cluster_centers_

plt.scatter(X[:, 0], X[:, 1], c=labels, cmap='plasma', s=60)

plt.scatter(
    centers[:, 0],
    centers[:, 1],
    c='black',
    marker='D',
    s=180,
    label='Centers'
)

plt.title("K-Means Clustering on Wine Dataset")
plt.xlabel("Feature 1 (scaled)")
plt.ylabel("Feature 2 (scaled)")
plt.legend()
plt.show()
