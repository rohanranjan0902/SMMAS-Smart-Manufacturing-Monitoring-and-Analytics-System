import os
import time
import json
import random
import requests

BASE_URL = os.environ.get("BASE_URL", "http://localhost:8080")
EMAIL = os.environ.get("EMAIL", "admin@smmas.local")
PASSWORD = os.environ.get("PASSWORD", "admin123")
MACHINE_ID = os.environ.get("MACHINE_ID", "KILN-01")


def login():
    r = requests.post(f"{BASE_URL}/api/auth/login", json={"email": EMAIL, "password": PASSWORD})
    r.raise_for_status()
    return r.json()["token"]


def send_data(token):
    headers = {"Authorization": f"Bearer {token}"}
    payload = {
        "machine_id": MACHINE_ID,
        "temperature": round(random.uniform(950, 1200), 2),
        "pressure": round(random.uniform(2.5, 4.5), 2),
        "humidity": round(random.uniform(10, 50), 2),
        "vibration": round(random.uniform(0, 1), 3),
        "timestamp": time.strftime("%Y-%m-%dT%H:%M:%SZ", time.gmtime()),
    }
    r = requests.post(f"{BASE_URL}/api/sensors/data", headers=headers, json=payload)
    r.raise_for_status()
    print("Sent:", json.dumps(payload))


if __name__ == "__main__":
    token = login()
    while True:
        send_data(token)
        time.sleep(5)
