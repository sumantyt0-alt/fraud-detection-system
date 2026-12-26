\# Fraud Detection System



XGBoost model served with FastAPI, a Spring Boot backend with H2, and a live dashboard.



!\[Dashboard](docs/dashboard.png)



\## Flow

Transaction -> Spring Boot -> FastAPI (model) -> decision -> H2 -> Dashboard



\## Results (test set)

| Model | Recall | Precision | PR-AUC |

|---|---|---|---|

| Logistic Regression | 0.92 | 0.06 | 0.72 |

| XGBoost | 0.80 | 0.92 | 0.84 |



\## Run

1\. In `ml-service`: `pip install -r requirements.txt`, then `uvicorn app:app`

2\. In `backend`: `mvnw.cmd spring-boot:run`

3\. Open http://127.0.0.1:8080



Dataset (not included): Kaggle `mlg-ulb/creditcardfraud`.

Place `creditcard.csv` in `ml-service` to train or simulate.

