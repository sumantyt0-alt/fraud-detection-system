import joblib
import pandas as pd
from fastapi import FastAPI, HTTPException

app = FastAPI()
model = joblib.load("model.joblib")
columns = list(model.feature_names_in_)

@app.post("/predict")
def predict(tx: dict[str, float]):
    missing = [c for c in columns if c not in tx]
    if missing:
        raise HTTPException(400, f"Missing fields: {missing}")
    score = float(model.predict_proba(pd.DataFrame([tx])[columns])[0, 1])
    return {"risk_score": score, "is_fraud": score >= 0.5}