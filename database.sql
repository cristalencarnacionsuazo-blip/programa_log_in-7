-- Crear base de datos
CREATE DATABASE IF NOT EXISTS login_db;
USE login_db;

-- Crear tabla de usuarios
CREATE TABLE IF NOT EXISTS usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    usuario VARCHAR(50) UNIQUE NOT NULL,
    contrasena VARCHAR(255) NOT NULL,
    email VARCHAR(100),
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Insertar usuarios de ejemplo
INSERT INTO usuarios (usuario, contrasena, email) VALUES
('admin', 'admin123', 'admin@example.com'),
('usuario1', 'pass123', 'usuario1@example.com'),
('juan', 'juan456', 'juan@example.com');

-- Ver usuarios
SELECT * FROM usuarios;
