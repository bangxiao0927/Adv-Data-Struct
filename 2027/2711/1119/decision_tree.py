from pathlib import Path

import matplotlib.pyplot as plt
import pandas as pd
from sklearn.tree import DecisionTreeClassifier, plot_tree


data = pd.read_csv(Path(__file__).with_name('sunny_data.csv'))
input_columns = ['sunny', 'warm', 'windy']
for column in input_columns:
    data[column] = data[column].map({'no': 1, 'yes': 0})
input_data = data[input_columns]
target_data = data['outcome']

dt = DecisionTreeClassifier(criterion='entropy', random_state=3)
dt.fit(input_data, target_data)

plt.figure(figsize=(40, 8))
plot_tree(dt, feature_names=input_columns, filled=True, rounded=True)
plt.show()

answers = []
for column in input_columns:
    answer = input(column + '? 0-yes 1-no: ').strip()
    while answer not in ('0', '1'):
        answer = input('Please enter 0 or 1: ').strip()
    answers.append(int(answer))

test_data = pd.DataFrame([answers], columns=input_columns)
prediction = dt.predict(test_data)
print('The prediction is:', prediction[0])
