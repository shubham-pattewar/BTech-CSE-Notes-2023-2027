# Import libraries
import pandas as pd
import numpy as np
from sklearn.model_selection import train_test_split
from sklearn.feature_extraction.text import TfidfVectorizer
from sklearn.neighbors import KNeighborsClassifier
from sklearn.metrics import accuracy_score, classification_report, confusion_matrix
import seaborn as sns
import matplotlib.pyplot as plt

# -----------------------------
# 1️⃣ Load Dataset
# -----------------------------
# You can use any spam dataset, here’s a sample mini dataset:
data = {
    'message': [
        'Free entry in 2 a weekly competition to win tickets!',
        'Hey, how are you doing today?',
        'Congratulations, you have won a $1000 Walmart gift card. Claim now!',
        'Are you free this evening?',
        'URGENT! You’ve won a free vacation. Reply YES to claim!',
        'I’ll call you later after work.',
        'You have been selected for a free lottery entry!',
        'Can we meet tomorrow at the café?',
        'Win cash prizes by replying to this message!',
        'Good morning, have a great day!'
    ],
    'label': ['spam', 'ham', 'spam', 'ham', 'spam', 'ham', 'spam', 'ham', 'spam', 'ham']
}

df = pd.DataFrame(data)
print("Sample Data:\n", df.head(), "\n")

# -----------------------------
# 2️⃣ Data Preprocessing
# -----------------------------
# Convert labels to numerical format
df['label'] = df['label'].map({'ham': 0, 'spam': 1})

# Split features and labels
X = df['message']
y = df['label']

# Convert text into numerical vectors using TF-IDF
vectorizer = TfidfVectorizer(stop_words='english')
X_tfidf = vectorizer.fit_transform(X)

# -----------------------------
# 3️⃣ Train-Test Split
# -----------------------------
X_train, X_test, y_train, y_test = train_test_split(X_tfidf, y, test_size=0.3, random_state=42)

# -----------------------------
# 4️⃣ KNN Model Training
# -----------------------------
knn = KNeighborsClassifier(n_neighbors=3)
knn.fit(X_train, y_train)

# -----------------------------
# 5️⃣ Predictions and Evaluation
# -----------------------------
y_pred = knn.predict(X_test)

print("Accuracy:", accuracy_score(y_test, y_pred))
print("\nClassification Report:\n", classification_report(y_test, y_pred, target_names=['Ham', 'Spam']))

# Confusion Matrix
cm = confusion_matrix(y_test, y_pred)
sns.heatmap(cm, annot=True, cmap="Blues", fmt="d", xticklabels=['Ham', 'Spam'], yticklabels=['Ham', 'Spam'])
plt.title("Spam Message Detection - KNN Confusion Matrix")
plt.xlabel("Predicted Label")
plt.ylabel("True Label")
plt.show()

# -----------------------------
# 6️⃣ Try with Custom Input
# -----------------------------
def predict_message(msg):
    msg_tfidf = vectorizer.transform([msg])
    pred = knn.predict(msg_tfidf)[0]
    return "Spam 🚫" if pred == 1 else "Not Spam ✅"

# Test a few messages
print("\nCustom Tests:")
print("1:", predict_message("Congratulations! You won free tickets to Goa!"))
print("2:", predict_message("Hey, are you coming to college tomorrow?"))
print("3:", predict_message("Reply YES to claim your $500 cash prize!"))
