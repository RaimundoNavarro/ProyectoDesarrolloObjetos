-- =========================================
-- PROYECTO FOTOLUMEN
-- Creación de la base de datos
-- =========================================

CREATE DATABASE IF NOT EXISTS fotolumen
CHARACTER SET utf8mb4;

USE fotolumen;

CREATE USER 'fotolumen_app'@'localhost'
    IDENTIFIED BY 'duoc2026';

GRANT SELECT, INSERT, UPDATE, DELETE
    ON fotolumen.*
    TO 'fotolumen_app'@'localhost';

SHOW GRANTS FOR 'fotolumen_app'@'localhost';


-- =========================================
-- TABLA CLIENTE
-- =========================================

CREATE TABLE IF NOT EXISTS cliente (
    codigo VARCHAR(8) PRIMARY KEY,
    nombre VARCHAR(120) NOT NULL,
    correo VARCHAR(254) NOT NULL,

    CHECK (codigo REGEXP '^ENT-[0-9]{4}$')

);


-- =========================================
-- TABLA RESERVA
-- =========================================

CREATE TABLE IF NOT EXISTS reserva (
    codigo VARCHAR(8) PRIMARY KEY,
    descripcion TEXT NOT NULL,
    cant_sesiones INT NOT NULL,
    estado VARCHAR(20) NOT NULL DEFAULT 'Pendiente',
    codigo_cliente VARCHAR(8) NOT NULL,
    tipo VARCHAR(20) NOT NULL,

    -- Atributos de Retrato
    personas INT,
    fondo VARCHAR(20),

    -- Atributos de Producto
    escala VARCHAR(20),
    edicion VARCHAR(20),

    -- Relación con Cliente
    FOREIGN KEY (codigo_cliente)
    REFERENCES cliente(codigo),

    -- Validaciones generales
    CHECK (codigo REGEXP '^FOT-[0-9]{4}$'),

    CHECK (cant_sesiones BETWEEN 1 AND 100),

    CHECK (estado IN (
           'Pendiente',
           'En proceso',
           'Finalizada'
                     )),

    CHECK (tipo IN ('Retrato', 'Producto')),

    -- Validaciones específicas
    CHECK ((
        tipo = 'Retrato'
        AND personas IS NOT NULL
        AND personas BETWEEN 1 AND 500
        AND fondo IS NOT NULL
        AND fondo IN ('simple', 'especial')
        AND escala IS NULL
        AND edicion IS NULL
        ) OR (
        tipo = 'Producto'
        AND escala IS NOT NULL
        AND escala IN ('pequeña', 'grande')
        AND edicion IS NOT NULL
        AND edicion IN ('basica', 'avanzada')
        AND personas IS NULL
        AND fondo IS NULL
        )
    )


);

SELECT DATABASE();

SHOW CREATE TABLE cliente;

SHOW CREATE TABLE reserva;