-- Script de creación de la base de datos y usuario para el proyecto
-- R3 – Mini-portal web de matrícula DAM con Hibernate (JPA)

CREATE DATABASE IF NOT EXISTS r3_matricula
  DEFAULT CHARACTER SET utf8mb4
  DEFAULT COLLATE utf8mb4_general_ci;

CREATE USER IF NOT EXISTS 'r3user'@'localhost' IDENTIFIED BY 'r3pass';

GRANT ALL PRIVILEGES ON r3_matricula.* TO 'r3user'@'localhost';
FLUSH PRIVILEGES;
