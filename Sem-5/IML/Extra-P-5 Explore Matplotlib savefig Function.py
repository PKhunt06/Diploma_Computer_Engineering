""" Extra-P-5 Explore the savefig() function of the Matplotlib library. """

import matplotlib.pyplot as plt
import numpy as np

x = [2, 1, 5, 4, 10]
y = [3, 0, 1, 5, 9]

plt.plot(x, y)

plt.title('Line Chart')

plt.savefig('Line Chart.png')

plt.show()
