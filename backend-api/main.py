from fastapi import FastAPI, Depends, HTTPException, status
import sqlite3
import hashlib
from database import init_db, get_db
from schemas import UsuarioRegistro, UsuarioRespuesta

init_db()

app = FastAPI(title="PopMatch API", version="1.0.0")

def hash_password(password: str) -> str:
    return hashlib.sha256(password.encode("utf-8")).hexdigest()

@app.get("/")
def root():
    return {"mensaje": "PopMatch API operativa"}

@app.post("/auth/registro", response_model=UsuarioRespuesta, status_code=status.HTTP_201_CREATED)
def registrar_usuario(datos: UsuarioRegistro, db: sqlite3.Connection = Depends(get_db)):
    password_encriptada = hash_password(datos.password)
    try:
        cursor = db.execute(
            """
            INSERT INTO usuarios (username, email, password_hash, avatar_id)
            VALUES (?, ?, ?, ?)
            """,
            (datos.username.strip(), datos.email.strip().lower(), password_encriptada, datos.avatar_id)
        )
        db.commit()
        nuevo_id = cursor.lastrowid
        return UsuarioRespuesta(
            id=nuevo_id,
            username=datos.username.strip(),
            email= datos.email.strip().lower(),
            avatar_id=datos.avatar_id,
            perfil_publico=True
        )
    except sqlite3.IntegrityError:
        raise HTTPException(
            status_code=status.HTTP_400_BAD_REQUEST,
            detail="El nombre de usuario o el correo electrónico ya están registrados. Vaya a Inicio de sesión."
        )
