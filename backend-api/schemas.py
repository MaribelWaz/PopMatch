from pydantic import BaseModel

class UsuarioRegistro(BaseModel):
    username: str
    email: str
    password: str
    avatar_id: int = 1

class UsuarioLogin(BaseModel):
    email: str
    password: str

class UsuarioRespuesta(BaseModel):
    id: int
    username: str
    email: str
    avatar_id: int
    perfil_publico: bool