CREATE DATABASE addressbook;
USE addressbook;

CREATE TABLE contactos (
idDireccion INT AUTO_INCREMENT PRIMARY KEY,
nombre VARCHAR (20) NOT NULL,
apellidos VARCHAR (35) NOT NULL,
email VARCHAR (30) NOT NULL,
telefono VARCHAR (15) NOT NULL
);

SELECT * FROM contactos;
