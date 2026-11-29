import re
from pathlib import Path

import joblib
from fastapi import FastAPI
from pydantic import BaseModel

BASE = Path(__file__).parent
model = joblib.load(BASE / "model.pkl")
vectorizer = joblib.load(BASE / "vectorizer.pkl")

app = FastAPI(title="Fake News Detector")

class Article(BaseModel):
    text: str

def clean(t):
    t = t.lower()
    t = re.sub(r"http\S+", " ", t)
    t = re.sub(r"[^a-z\s]", " ", t)
    return re.sub(r"\s+", " ", t).strip()

@app.get("/")
def home():
    return {"status": "running"}

@app.post("/predict")
def predict(article: Article):
    vec = vectorizer.transform([clean(article.text)])
    proba = model.predict_proba(vec)[0]
    label = int(proba.argmax())
    return {
        "label": "fake" if label == 1 else "real",
        "confidence": round(float(proba[label]), 4),
    }
