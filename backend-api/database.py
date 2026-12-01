import sqlite3
import os

DB_PATH = "popmatch.db"
SCHEMA_PATH = "schema.sql"

def init_db():
    if not os.path.exists(DB_PATH):
        conn = sqlite3.connect(DB_PATH)
        with open(SCHEMA_PATH, "r", encoding="utf-8") as f:
            conn.executescript(f.read())
        conn.commit()
        conn.close()

def get_db():
    conn = sqlite3.connect(DB_PATH)
    conn.row_factory = sqlite3.Row
    conn.execute("PRAGMA foreing_keys = ON;")
    try:
        yield conn
    finally:
        conn.close()