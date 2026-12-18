""" P-2-iv To Create Another Shape from an Array Without Changing Its Data (3×2 to 2×3) """

import numpy as np

arr = np.array([[1, 2],
                [3, 4],
                [5, 6]])

print("3*2 Array :-")
print(arr)

reshaped_arr = arr.reshape(2, 3)

print("Reshaped array to 2*3 :-")
print(reshaped_arr)
