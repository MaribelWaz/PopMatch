
PRAGMA foreign_keys = ON;

CREATE TABLE IF NOT EXISTS usuarios(
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    username TEXT NOT NULL UNIQUE,
    email TEXT NOT NULL UNIQUE,
    password_hash TEXT NOT NULL,
    avatar_id INTEGER NOT NULL DEFAULT 1,
    perfil_publico INTEGER NOT NULL DEFAULT 1 CHECK (perfil_publico IN (0, 1)),
    fecha_registro TEXT NOT NULL DEFAULT (datetime('now'))
);

CREATE TABLE IF NOT EXISTS amistades(
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    id_solicitante INTEGER NOT NULL,
    id_receptor INTEGER NOT NULL,
    estado TEXT NOT NULL DEFAULT 'PENDIENTE' CHECK (estado IN ('PENDIENTE', 'ACEPTADA', 'RECHAZADA')),
    fecha TEXT NOT NULL DEFAULT (datetime('now')),
    FOREIGN KEY (id_solicitante) REFERENCES usuarios(id) ON DELETE CASCADE,
    FOREIGN KEY (id_receptor) REFERENCES usuarios(id) ON DELETE CASCADE,
    CHECK (id_solicitante <> id_receptor),
    UNIQUE (id_solicitante, id_receptor)
);

CREATE TABLE IF NOT EXISTS contenidos_cache(
    tmbd_id INTEGER PRIMARY KEY,
    tipo TEXT NOT NULL CHECK (tipo IN ('MOVIE', 'TV')),
    titulo TEXT NOT NULL,
    poster_url TEXT,
    generos TEXT,
    total_episodios INTEGER DEFAULT 1,
    duracion_media INTEGER DEFAULT 0
);

CREATE TABLE IF NOT EXISTS biblioteca_usuario(
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    id_usuario INTEGER NOT NULL,
    tmbd_id INTEGER NOT NULL,
    estado TEXT NOT NULL CHECK (estado IN ('QUIERO VER', 'VIENDO', 'COMPLETADA', 'ABANDONADA', 'DESCARTADA')),
    puntuacion INTEGER CHECK (puntuacion BETWEEN 1 AND 5),
    resena TEXT,
    fecha_actualizacion TEXT NOT NULL DEFAULT (datetime('now')),
    FOREIGN KEY (id_usuario) REFERENCES usuarios(id) ON DELETE CASCADE,
    FOREIGN KEY (tmbd_id) REFERENCES contenidos_cache(tmbd_id) ON DELETE CASCADE,
    UNIQUE (id_usuario, tmbd_id)
);

CREATE TABLE episodios_vistos (
    id_usuario INTEGER NOT NULL,
    tmdb_id INTEGER NOT NULL,
    temporada INTEGER NOT NULL CHECK (temporada >= 1),
    episodio INTEGER NOT NULL CHECK (episodio >= 1),
    fecha_visto TEXT NOT NULL DEFAULT (datetime('now')),
    PRIMARY KEY (id_usuario, tmdb_id, temporada, episodio),
    FOREIGN KEY (id_usuario) REFERENCES usuarios(id) ON DELETE CASCADE,
    FOREIGN KEY (tmdb_id) REFERENCES contenidos_cache(tmdb_id) ON DELETE CASCADE
);

CREATE TABLE matches (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    id_usuario_1 INTEGER NOT NULL,
    id_usuario_2 INTEGER NOT NULL,
    tmdb_id INTEGER NOT NULL,
    tipo_match TEXT NOT NULL CHECK (tipo_match IN ('QUIERO_VER', 'VIENDO_AHORA')),
    leido INTEGER NOT NULL DEFAULT 0 CHECK (leido IN (0, 1)),
    fecha TEXT NOT NULL DEFAULT (datetime('now')),
    FOREIGN KEY (id_usuario_1) REFERENCES usuarios(id) ON DELETE CASCADE,
    FOREIGN KEY (id_usuario_2) REFERENCES usuarios(id) ON DELETE CASCADE,
    FOREIGN KEY (tmdb_id) REFERENCES contenidos_cache(tmdb_id) ON DELETE CASCADE,
    CHECK (id_usuario_1 <> id_usuario_2),
    UNIQUE (id_usuario_1, id_usuario_2, tmdb_id, tipo_match)
);

-- DATOS DE PRUEBA 
-- 1. Usuarios (Laura y Carlos tienen perfil público; Sofía lo tiene privado)
INSERT INTO usuarios (id, username, email, password_hash, avatar_id, perfil_publico) VALUES
(1, 'maribel', 'maribel@popmatch.app', 'hash_demo_1234', 1, 1),
(2, 'laura',   'laura@popmatch.app',   'hash_demo_1234', 2, 1),
(3, 'carlos',  'carlos@popmatch.app',  'hash_demo_1234', 3, 1),
(4, 'sofia',   'sofia@popmatch.app',   'hash_demo_1234', 4, 0);

-- 2. Amistades (Maribel es amiga de Laura y Carlos; tiene solicitud pendiente de Sofía)
INSERT INTO amistades (id_solicitante, id_receptor, estado) VALUES
(1, 2, 'ACEPTADA'),
(3, 1, 'ACEPTADA'),
(4, 1, 'PENDIENTE');

-- 3. Contenidos cacheados de TMDB (IDs reales de TMDB)
INSERT INTO contenidos_cache (tmdb_id, tipo, titulo, poster_url, generos, total_episodios, duracion_media) VALUES
(693134, 'MOVIE', 'Dune: Parte Dos', '/8b8R8l88Qje9dn9OE8PY05Nxl1X.jpg', 'Ciencia ficción, Aventura', 1, 166),
(157336, 'MOVIE', 'Interstellar', '/gEU2QniE6E77NI6lCU6MxlNBvIx.jpg', 'Aventura, Drama, Ciencia ficción', 1, 169),
(66732,  'TV',    'Stranger Things', '/49WJfeN0moxb9IPfGn8AIqMGskD.jpg', 'Drama, Misterio, Ciencia ficción', 34, 55),
(95396,  'TV',    'Severance', '/lFf6LLrQjYldcZItzOkGmMMigP7.jpg', 'Drama, Misterio, Ciencia ficción', 19, 50),
(100088, 'TV',    'The Last of Us', '/uKvVjHNqB5VmOrdxqAt2F7J78ED.jpg', 'Drama', 9, 58);

-- 4. Biblioteca de usuarios
INSERT INTO biblioteca_usuario (id_usuario, tmdb_id, estado, puntuacion, resena) VALUES
-- Maribel (id = 1)
(1, 157336, 'QUIERO_VER', NULL, NULL),
(1, 66732,  'QUIERO_VER', NULL, NULL),
(1, 95396,  'VIENDO',     NULL, NULL),
(1, 100088, 'COMPLETADA', 5, 'Obra maestra de adaptación, espectacular de principio a fin.'),
-- Laura (id = 2)
(2, 157336, 'QUIERO_VER', NULL, NULL),
(2, 66732,  'QUIERO_VER', NULL, NULL),
(2, 693134, 'COMPLETADA', 5, 'Visualmente increíble.'),
-- Carlos (id = 3)
(3, 95396,  'VIENDO',     NULL, NULL),
(3, 693134, 'QUIERO_VER', NULL, NULL),
-- Sofía (id = 4)
(4, 100088, 'VIENDO',     NULL, NULL);

-- 5. Episodios vistos (Progreso en Severance para Maribel y Carlos)
INSERT INTO episodios_vistos (id_usuario, tmdb_id, temporada, episodio) VALUES
(1, 95396, 1, 1),
(1, 95396, 1, 2),
(1, 95396, 1, 3),
(3, 95396, 1, 1),
(3, 95396, 1, 2);

-- 6. Matches generados entre amigos
INSERT INTO matches (id_usuario_1, id_usuario_2, tmdb_id, tipo_match, leido) VALUES
(1, 2, 157336, 'QUIERO_VER', 0),   -- Maribel y Laura quieren ver Interstellar (Sin leer)
(1, 2, 66732,  'QUIERO_VER', 1),   -- Maribel y Laura quieren ver Stranger Things
(1, 3, 95396,  'VIENDO_AHORA', 1); -- Maribel y Carlos están viendo Severance