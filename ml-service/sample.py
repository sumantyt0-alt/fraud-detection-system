import pandas as pd

df = pd.read_csv("creditcard.csv")
row = df[df["Class"] == 1].drop(columns="Class").iloc[0]
row.to_json("sample.json")