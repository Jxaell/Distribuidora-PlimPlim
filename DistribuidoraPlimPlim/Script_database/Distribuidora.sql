-- DROP DATABASE tienda_fx;
CREATE DATABASE distribuidora_fx;

USE distribuidora_fx;

CREATE TABLE producto (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    precio DECIMAL(10,2) NOT NULL,
    stock INT NOT NULL,
    garantia int,
    talla  VARCHAR(5),
    material  VARCHAR(15),
    id_tipo INT
);

CREATE TABLE tipo (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(20) NOT NULL
);

-- Llave foránea
ALTER TABLE producto ADD CONSTRAINT fk_producto_tipo FOREIGN KEY (id_tipo) REFERENCES tipo(id);