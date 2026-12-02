from fastapi import FastAPI
from database import init_db

init_db()

app = FastAPI(title="PopMatch API", version="1.0.0")

@app.get("/")
def root():
    return {"mensaje": "PopMatch API operativa"}