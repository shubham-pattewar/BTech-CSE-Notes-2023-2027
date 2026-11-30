# Import necessary libraries
import numpy as np
import pandas as pd
import matplotlib.pyplot as plt
import seaborn as sns
from sklearn.model_selection import train_test_split
from sklearn.preprocessing import StandardScaler
from sklearn.neighbors import KNeighborsClassifier
from sklearn.metrics import accuracy_score, confusion_matrix, classification_report

# Create a sample customer dataset
data = {
    'CustomerID': range(1, 21),
    'Annual Income (k$)': [15, 16, 17, 18, 20, 25, 30, 35, 40, 45, 55, 60, 65, 70, 75, 80, 85, 90, 95, 100],
    'Spending Score (1-100)': [39, 81, 6, 77, 40, 76, 94, 3, 72, 14, 99, 15, 81, 6, 77, 40, 76, 94, 3, 72],
    'Category': ['Low', 'High', 'Low', 'High', 'Low', 'High', 'High', 'Low', 'High', 'Low',
                 'High', 'Low', 'High', 'Low', 'High', 'Low', 'High', 'High', 'Low', 'High']
}

df = pd.DataFrame(data)
print(df.head())

# Select features and target
X = df[['Annual Income (k$)', 'Spending Score (1-100)']]
y = df['Category']

# Split data
X_train, X_test, y_train, y_test = train_test_split(X, y, test_size=0.2, random_state=42)

# Feature scaling
scaler = StandardScaler()
X_train = scaler.fit_transform(X_train)
X_test = scaler.transform(X_test)

# Train KNN model
knn = KNeighborsClassifier(n_neighbors=3)
knn.fit(X_train, y_train)

# Predictions
y_pred = knn.predict(X_test)

# Evaluation
print("\nAccuracy:", accuracy_score(y_test, y_pred))
print("\nClassification Report:\n", classification_report(y_test, y_pred))

# Confusion matrix visualization
cm = confusion_matrix(y_test, y_pred)
sns.heatmap(cm, annot=True, fmt='d', cmap='Greens', xticklabels=['Low', 'High'], yticklabels=['Low', 'High'])
plt.title('Customer Segmentation - KNN Confusion Matrix')
plt.xlabel('Predicted')
plt.ylabel('Actual')
plt.show()

# Scatter plot of clusters
plt.figure(figsize=(7,5))
sns.scatterplot(x=df['Annual Income (k$)'], y=df['Spending Score (1-100)'], hue=df['Category'], s=100)
plt.title("Customer Segmentation using KNN")
plt.xlabel("Annual Income (k$)")
plt.ylabel("Spending Score (1-100)")
plt.show()
