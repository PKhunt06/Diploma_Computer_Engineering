""" P-9 Write a Pandas program to create plots of Open, High, Low, Close, Adjusted Closing Prices, and Volume of a given company between two specific dates. """

import pandas as pd
import matplotlib.pyplot as plt
import yfinance as yf

data = yf.download('AAPL', start='2025-08-01',
                   end='2025-08-10', auto_adjust=False)

plt.figure(figsize=(15, 8))

plt.subplot(3, 2, 1)
plt.plot(data['Open'])
plt.title('Open Price')
plt.xlabel('Date')
plt.ylabel('Price')

plt.subplot(3, 2, 2)
plt.plot(data['High'])
plt.title('High Price')
plt.xlabel('Date')
plt.ylabel('Price')

plt.subplot(3, 2, 3)
plt.plot(data['Low'])
plt.title('Low Price')
plt.xlabel('Date')
plt.ylabel('Price')

plt.subplot(3, 2, 4)
plt.plot(data['Close'])
plt.title('Close Price')
plt.xlabel('Date')
plt.ylabel('Price')

plt.subplot(3, 2, 5)
plt.plot(data['Adj Close'])
plt.title('Adjusted Close Price')
plt.xlabel('Date')
plt.ylabel('Price')

plt.subplot(3, 2, 6)
plt.plot(data['Volume'])
plt.title('Volume')
plt.xlabel('Date')
plt.ylabel('Volume')

plt.tight_layout()

plt.show()
