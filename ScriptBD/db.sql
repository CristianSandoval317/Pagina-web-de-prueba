-- Eliminar y crear la base de datos
DROP DATABASE IF EXISTS larse;
CREATE DATABASE larse CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE larse;

-- 1. Tabla de usuarios
CREATE TABLE usuarios (
    id_usuario INT AUTO_INCREMENT PRIMARY KEY,
    email VARCHAR(100) NOT NULL UNIQUE,
    linkedin VARCHAR(150) NOT NULL UNIQUE,
    contrasena_hash VARCHAR(255) NOT NULL,
    nombres VARCHAR(100) NOT NULL,
    ap_paterno VARCHAR(100) NOT NULL,
    ap_materno VARCHAR(100),
    use_tip ENUM('ADMIN','READ','EDIT') NOT NULL DEFAULT 'READ',
    tipo ENUM('INVESTIGADOR','FUNDADOR','ESTUDIANTE','ACADEMICO') NOT NULL DEFAULT 'ESTUDIANTE',
    telefono VARCHAR(20),
    especialidades TEXT,
    biografia TEXT,
    formacion TEXT,
    activo BOOLEAN NOT NULL DEFAULT TRUE,
    fecha_registro DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    INDEX (tipo, activo)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tabla proyectos
CREATE TABLE proyectos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(200) NOT NULL,
    categoria VARCHAR(100) NOT NULL,
    descripcion_corta VARCHAR(255),
    descripcion_larga TEXT,
    objetivo TEXT,
    tecnologias JSON NULL,           
    equipo JSON NULL,                
    logros JSON NULL,                
    desafios JSON NULL,              
    duracion VARCHAR(50),
    estado ENUM('PLANIFICACION','EN_DESARROLLO','FASE_DE_PRUEBAS','FINALIZADO','IMPL_COMERCIAL') DEFAULT 'EN_DESARROLLO',
    porcentaje_avance DECIMAL(5,2) DEFAULT 0.00,
    imagen_principal VARCHAR(255),
    pdf_url VARCHAR(255),
    fecha_publicacion DATE DEFAULT CURDATE(),
    autor_id INT,
    FOREIGN KEY (autor_id) REFERENCES usuarios(id_usuario) ON DELETE SET NULL ON UPDATE CASCADE,
    INDEX (autor_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tabla imagenes_proyecto
CREATE TABLE imagenes_proyecto (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    proyecto_id BIGINT NOT NULL,
    url_imagen VARCHAR(255) NOT NULL,
    alt_text VARCHAR(255),
    caption VARCHAR(255),
    FOREIGN KEY (proyecto_id) REFERENCES proyectos(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;


-- 4. Tabla de formación academica
CREATE TABLE educacion (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_usuario INT NOT NULL,
    grado VARCHAR(150),
    institucion VARCHAR(200),
    anio INT,
    FOREIGN KEY (id_usuario) REFERENCES usuarios(id_usuario) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 5. Tabla de especialidades separadas
CREATE TABLE especialidades (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_usuario INT NOT NULL,
    especialidad VARCHAR(150) NOT NULL,
    FOREIGN KEY (id_usuario) REFERENCES usuarios(id_usuario) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 6. Tabla de Eventos
CREATE TABLE eventos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(200) NOT NULL,
    descripcion_corta VARCHAR(255),
    descripcion_larga TEXT,
    evento ENUM('VISITA', 'CONFERENCIA') DEFAULT 'VISITA',
    fecha_eventos DATE,
    imagen_principal VARCHAR(255)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 6. Tabla de Eventos Imagenes
CREATE TABLE eventos_imagenes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    eventos_id BIGINT NOT NULL,
    url_imagen VARCHAR(255) NOT NULL,
    descripcion VARCHAR(255),
    FOREIGN KEY (eventos_id) REFERENCES eventos(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;


-- 7. Crear usuario con permisos
DROP USER IF EXISTS 'userinvest'@'localhost';
CREATE USER 'userinvest'@'localhost' IDENTIFIED BY 'Segura123#';
GRANT ALL PRIVILEGES ON larse.* TO 'userinvest'@'localhost';
FLUSH PRIVILEGES;

      -- Agregar columnas faltantes a usuarios
ALTER TABLE usuarios
    ADD COLUMN aprobado BOOLEAN NOT NULL DEFAULT FALSE,
    ADD COLUMN foto_url VARCHAR(255) NULL;

-- Agregar columnas faltantes a proyectos
ALTER TABLE proyectos
    ADD COLUMN estado_aprobacion VARCHAR(20) NOT NULL DEFAULT 'BORRADOR',
    ADD COLUMN fecha_actualizacion DATETIME NULL;

-- Crear tabla para cambios de perfil pendientes
CREATE TABLE cambios_perfil_pendientes (
                                           id INT AUTO_INCREMENT PRIMARY KEY,
                                           id_usuario INT NOT NULL,
                                           nombres VARCHAR(100),
                                           ap_paterno VARCHAR(100),
                                           ap_materno VARCHAR(100),
                                           telefono VARCHAR(20),
                                           biografia TEXT,
                                           formacion TEXT,
                                           especialidades TEXT,
                                           foto_url VARCHAR(255),
                                           fecha_solicitud DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                           estado VARCHAR(20) NOT NULL DEFAULT 'PENDIENTE',
                                           FOREIGN KEY (id_usuario) REFERENCES usuarios(id_usuario) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tabla colaboradores de proyecto (ESTUDIANTE asignado)
CREATE TABLE proyecto_colaboradores (
                                        proyecto_id BIGINT NOT NULL,
                                        usuario_id INT NOT NULL,
                                        PRIMARY KEY (proyecto_id, usuario_id),
                                        FOREIGN KEY (proyecto_id) REFERENCES proyectos(id) ON DELETE CASCADE,
                                        FOREIGN KEY (usuario_id) REFERENCES usuarios(id_usuario) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;