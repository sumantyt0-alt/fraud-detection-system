import time, urllib.request
import pandas as pd

df = pd.read_csv("creditcard.csv")
mix = pd.concat([df[df.Class == 0].sample(25), df[df.Class == 1].sample(5)]).sample(frac=1)

for _, row in mix.drop(columns="Class").iterrows():
    req = urllib.request.Request(
        "http://127.0.0.1:8080/api/check",
        data=row.to_json().encode(),
        headers={"Content-Type": "application/json"},
    )
    print(urllib.request.urlopen(req).read().decode())
    time.sleep(1)