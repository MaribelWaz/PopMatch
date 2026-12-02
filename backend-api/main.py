from fastapi import FastAPI, Depends, HTTPException, status
import sqlite3
import hashlib
from database import init_db, get_db
from schemas import UsuarioRegistro, UsuarioRespuesta, UsuarioLogin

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

@app.post("/auth/login", response_model=UsuarioRespuesta)
def iniciar_sesion(credenciales: UsuarioLogin, db: sqlite3.Connection = Depends(get_db)):
    password_encriptada = hash_password(credenciales.password)
    usuario = db.execute(
        """
        SELECT id, username, email, avatar_id, perfil_publico
        FROM usuarios
        WHERE email = ? AND password_hash = ?
        """,
        (credenciales.email.strip().lower(), password_encriptada)
    ).fetchone()

    if not usuario:
        raise HTTPException(
            status_code=status.HTTP_401_UNAUTHORIZED,
            detail="Credenciales incorrectas."
        )
    return UsuarioRespuesta(
        id=usuario["id"],
        username=usuario["username"],
        email=usuario["email"],
        avatar_id=usuario["avatar_id"],
        perfil_publico=bool(usuario["perfil_publico"])
    )