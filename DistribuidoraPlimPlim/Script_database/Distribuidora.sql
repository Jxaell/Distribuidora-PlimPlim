CREATE DATABASE IF NOT EXISTS distribuidora_fx;

USE distribuidora_fx;

CREATE TABLE IF NOT EXISTS tipo (
                                    id INT PRIMARY KEY AUTO_INCREMENT,
                                    nombre VARCHAR(20) NOT NULL
);

CREATE TABLE IF NOT EXISTS proveedor (
                                         rut VARCHAR(12) PRIMARY KEY,
                                         nombre VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS producto (
                                        id INT PRIMARY KEY AUTO_INCREMENT,
                                        nombre VARCHAR(100) NOT NULL,
                                        precio DECIMAL(10,2) NOT NULL,
                                        cantidad INT NOT NULL,
                                        tipo_piso VARCHAR(50),
                                        ml_producto INT,
                                        unidades_por_paquete INT,
                                        desechable TINYINT(1),
                                        ml INT,
                                        tipo_cuidado VARCHAR(50),
                                        id_tipo INT NOT NULL,
                                        rut_proveedor VARCHAR(12) NOT NULL
);

ALTER TABLE producto ADD CONSTRAINT fk_producto_tipo
    FOREIGN KEY (id_tipo) REFERENCES tipo(id);

ALTER TABLE producto ADD CONSTRAINT fk_producto_proveedor
    FOREIGN KEY (rut_proveedor) REFERENCES proveedor(rut);

INSERT INTO tipo (id, nombre) VALUES
                                  (1, 'Saneante'),
                                  (2, 'Salud'),
                                  (3, 'CuidadoPersonal');