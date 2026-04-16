-- Base de datos examen2 - Julian Ramirez

CREATE DATABASE IF NOT EXISTS examen2_ramirez;
USE examen2_ramirez;

-- Tabla asegurado
CREATE TABLE IF NOT EXISTS asegurado (
    id      VARCHAR(50)  NOT NULL,
    nombre  VARCHAR(100) NOT NULL,
    PRIMARY KEY (id)
) ENGINE = InnoDB;

-- Tabla base de la herencia
CREATE TABLE IF NOT EXISTS seguro (
    numero       VARCHAR(20)  NOT NULL,
    fecha_exp    VARCHAR(20)  NOT NULL,
    estado       TINYINT(1)   NOT NULL DEFAULT 1,
    asegurado_id VARCHAR(50)  NOT NULL,
    PRIMARY KEY (numero),
    CONSTRAINT fk_seguro_asegurado
        FOREIGN KEY (asegurado_id) REFERENCES asegurado (id)
) ENGINE = InnoDB;

-- Tabla seguro de vida
CREATE TABLE IF NOT EXISTS seguro_vida (
    numero       VARCHAR(20)  NOT NULL,
    beneficiario VARCHAR(100) NOT NULL,
    PRIMARY KEY (numero),
    CONSTRAINT fk_vida_seguro
        FOREIGN KEY (numero) REFERENCES seguro (numero)
) ENGINE = InnoDB;

-- Tabla seguro de vehiculo
CREATE TABLE IF NOT EXISTS seguro_vehiculo (
    numero  VARCHAR(20)  NOT NULL,
    marca   VARCHAR(100) NOT NULL,
    PRIMARY KEY (numero),
    CONSTRAINT fk_vehiculo_seguro
        FOREIGN KEY (numero) REFERENCES seguro (numero)
) ENGINE = InnoDB;

-- Datos de prueba
INSERT INTO asegurado VALUES ('A001','Julian Ramirez'), ('A002','Maria Lopez');

INSERT INTO seguro VALUES
    ('SEG-001','2025-01-15',1,'A001'),
    ('SEG-002','2026-06-30',1,'A001'),
    ('SEG-003','2024-09-01',0,'A002'),
    ('SEG-004','2027-03-20',1,'A002');

INSERT INTO seguro_vida VALUES ('SEG-001','Ana Ramirez'), ('SEG-003','Carlos Lopez');
INSERT INTO seguro_vehiculo VALUES ('SEG-002','Toyota'), ('SEG-004','Mazda');
