-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 17-12-2026 a las 03:01:35
-- Versión del servidor: 10.11.19-MariaDB
-- Versión de PHP: 8.5.13

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `distribuidora_fx`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `producto`
--

CREATE TABLE `producto` (
  `id` int(11) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `precio` decimal(10,2) NOT NULL,
  `cantidad` int(11) NOT NULL,
  `tipo_piso` varchar(50) DEFAULT NULL,
  `ml_producto` int(11) DEFAULT NULL,
  `unidades_por_paquete` int(11) DEFAULT NULL,
  `desechable` tinyint(1) DEFAULT NULL,
  `ml` int(11) DEFAULT NULL,
  `tipo_cuidado` varchar(50) DEFAULT NULL,
  `id_tipo` int(11) DEFAULT NULL,
  `rut_proveedor` varchar(12) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `producto`
--

INSERT INTO `producto` (`id`, `nombre`, `precio`, `cantidad`, `tipo_piso`, `ml_producto`, `unidades_por_paquete`, `desechable`, `ml`, `tipo_cuidado`, `id_tipo`, `rut_proveedor`) VALUES
(1, 'Cloro', 1500.00, 50, 'Ceramica', 1000, NULL, NULL, NULL, NULL, 1, '11.111.111-1'),
(2, 'Limpiador madera', 3500.00, 30, 'Madera', 750, NULL, NULL, NULL, NULL, 1, '11.111.111-1'),
(3, 'Desinfectante', 2500.00, 15, 'Multiuso', 500, NULL, NULL, NULL, NULL, 1, '11.111.111-1'),
(4, 'Papel higienico', 4000.00, 50, NULL, NULL, 12, 1, NULL, NULL, 2, '22.222.222-2'),
(5, 'Toallas higienicas', 2500.00, 40, NULL, NULL, 10, 1, NULL, NULL, 2, '22.222.222-2'),
(6, 'Mascarillas', 3000.00, 20, NULL, NULL, 10, 1, NULL, NULL, 2, '22.222.222-2'),
(7, 'Shampoo', 4000.00, 50, NULL, NULL, NULL, NULL, 400, 'Capilar', 3, '33.333.333-3'),
(8, 'Jabon liquido', 2000.00, 30, NULL, NULL, NULL, NULL, 500, 'Corporal', 3, '33.333.333-3'),
(9, 'Acondicionador', 3500.00, 15, NULL, NULL, NULL, NULL, 400, 'Capilar', 3, '33.333.333-3');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `proveedor`
--

CREATE TABLE `proveedor` (
  `rut` varchar(12) NOT NULL,
  `nombre` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `proveedor`
--

INSERT INTO `proveedor` (`rut`, `nombre`) VALUES
('11.111.111-1', 'Limpieza Total'),
('22.222.222-2', 'Higiene Integral'),
('33.333.333-3', 'Belleza y Cuidado');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `tipo`
--

CREATE TABLE `tipo` (
  `id` int(11) NOT NULL,
  `nombre` varchar(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `tipo`
--

INSERT INTO `tipo` (`id`, `nombre`) VALUES
(1, 'Saneante'),
(2, 'Salud'),
(3, 'CuidadoPersonal');

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `producto`
--
ALTER TABLE `producto`
  ADD PRIMARY KEY (`id`),
  ADD KEY `fk_producto_tipo` (`id_tipo`),
  ADD KEY `fk_producto_proveedor` (`rut_proveedor`);

--
-- Indices de la tabla `proveedor`
--
ALTER TABLE `proveedor`
  ADD PRIMARY KEY (`rut`);

--
-- Indices de la tabla `tipo`
--
ALTER TABLE `tipo`
  ADD PRIMARY KEY (`id`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `producto`
--
ALTER TABLE `producto`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=10;

--
-- AUTO_INCREMENT de la tabla `tipo`
--
ALTER TABLE `tipo`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `producto`
--
ALTER TABLE `producto`
  ADD CONSTRAINT `fk_producto_proveedor` FOREIGN KEY (`rut_proveedor`) REFERENCES `proveedor` (`rut`),
  ADD CONSTRAINT `fk_producto_tipo` FOREIGN KEY (`id_tipo`) REFERENCES `tipo` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
