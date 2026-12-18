""" P-8 Write a Pandas program to create a line plot of the opening and closing stock prices of a given company between two specific dates. """

import pandas as pd
import matplotlib.pyplot as plt
import yfinance as yf

data = yf.download('AAPL', start='2025-08-01', end='2025-08-10')

plt.figure(figsize=(9, 6))

plt.plot(data['Open'], label='Open')
plt.plot(data['Close'], label='Close')

plt.legend()

plt.show()
