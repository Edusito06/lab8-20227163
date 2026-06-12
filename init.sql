CREATE DATABASE IF NOT EXISTS `equipos_db`;
USE `equipos_db`;

CREATE TABLE IF NOT EXISTS `equipos` (
  `id` INT AUTO_INCREMENT PRIMARY KEY,
  `nombre` VARCHAR(255) NOT NULL UNIQUE,
  `tag` VARCHAR(5) NOT NULL UNIQUE,
  `capitan` VARCHAR(255) NOT NULL,
  `cantidad_jugadores` INT NOT NULL,
  `juego` VARCHAR(255) NOT NULL,
  `pais` VARCHAR(255) NOT NULL,
  `correo` VARCHAR(255) NOT NULL,
  `telefono` VARCHAR(9) NOT NULL,
  `estado` BOOLEAN NOT NULL DEFAULT TRUE
);

INSERT INTO `equipos` (`nombre`, `tag`, `capitan`, `cantidad_jugadores`, `juego`, `pais`, `correo`, `telefono`) VALUES
('Team Liquid', 'TL', 'CoreJJ', 6, 'League of Legends', 'Estados Unidos', 'contact@teamliquid.com', '987654321'),
('Fnatic', 'FNC', 'Hylissang', 7, 'League of Legends', 'Reino Unido', 'info@fnatic.com', '912345678'),
('Cloud9', 'C9', 'Blaber', 5, 'Valorant', 'Estados Unidos', 'hello@cloud9.gg', '956789012'),
('G2 Esports', 'G2', 'Caps', 8, 'League of Legends', 'Alemania', 'contact@g2esports.com', '934567890'),
('LOUD', 'LOUD', 'aspas', 5, 'Valorant', 'Brasil', 'contacto@loud.gg', '923456789');
