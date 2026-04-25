CREATE DATABASE IF NOT EXISTS BD_ASOCIACION_MERCADO;
USE BD_ASOCIACION_MERCADO;

-- 1. TABLA DE USUARIOS (Trabajadores de la Asociación)
-- Incluye DNI, Correo y Estado para control interno profesional.
CREATE TABLE usuarios (
    id_usuario INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    nombre_completo VARCHAR(100) NOT NULL,
    dni CHAR(8) UNIQUE NOT NULL,
    correo VARCHAR(100) UNIQUE,
    telefono VARCHAR(15),
    rol ENUM('ADMIN', 'TESORERO', 'RECEPCIONISTA') NOT NULL,
    activo BOOLEAN DEFAULT TRUE
);

-- 2. TABLA DE SOCIOS
-- Soporta Persona Natural (DNI) y Persona Jurídica (RUC).
CREATE TABLE socios (
    id_socio INT AUTO_INCREMENT PRIMARY KEY,
    dni CHAR(8) NOT NULL UNIQUE,
    ruc CHAR(11) UNIQUE, -- Opcional para socios formalizados
    nombre VARCHAR(50) NOT NULL,
    apellido VARCHAR(50) NOT NULL,
    telefono VARCHAR(15),
    correo VARCHAR(100),
    direccion VARCHAR(150),
    estado_solvencia BOOLEAN DEFAULT TRUE -- TRUE = Al día, FALSE = Moroso
);

-- 3. TABLA DE GIROS DE NEGOCIO
CREATE TABLE giros (
    id_giro INT AUTO_INCREMENT PRIMARY KEY,
    nombre_giro VARCHAR(50) NOT NULL
);

-- 4. TABLA DE PUESTOS
-- Incluye medidas y estado para gestión de inventario comercial.
CREATE TABLE puestos (
    id_puesto INT AUTO_INCREMENT PRIMARY KEY,
    numero_puesto VARCHAR(10) NOT NULL UNIQUE,
    pabellon VARCHAR(10) NOT NULL,
    medidas VARCHAR(20) DEFAULT '2x2m',
    estado_puesto ENUM('OCUPADO', 'VACANTE', 'MANTENIMIENTO') DEFAULT 'OCUPADO',
    id_socio_actual INT,
    id_giro INT,
    FOREIGN KEY (id_socio_actual) REFERENCES socios(id_socio),
    FOREIGN KEY (id_giro) REFERENCES giros(id_giro)
);

-- 5. TABLA DE SERVICIOS (Configuración de Costos)
CREATE TABLE servicios (
    id_servicio INT AUTO_INCREMENT PRIMARY KEY,
    nombre_servicio VARCHAR(50) NOT NULL,
    tipo_cobro ENUM('PRORRATEO', 'FIJO') NOT NULL,
    costo_total_externo DECIMAL(10,2), -- Monto total de la contrata (Seguridad/Limpieza)
    monto_fijo_puesto DECIMAL(10,2)    -- Solo si el cobro es individual
);

-- 6. TABLA DE CUOTAS/PAGOS (Gestión de Recibos)
-- Incluye método de pago y número de operación para reportes contables.
CREATE TABLE cuotas_pago (
    id_cuota INT AUTO_INCREMENT PRIMARY KEY,
    id_puesto INT NOT NULL,
    id_servicio INT NOT NULL,
    mes INT NOT NULL,
    anio INT NOT NULL,
    monto DECIMAL(10,2) NOT NULL,
    estado ENUM('PENDIENTE', 'PAGADO') DEFAULT 'PENDIENTE',
    fecha_pago DATETIME,
    metodo_pago ENUM('EFECTIVO', 'TRANSFERENCIA', 'YAPE/PLIN', 'TARJETA'),
    numero_operacion VARCHAR(50),
    FOREIGN KEY (id_puesto) REFERENCES puestos(id_puesto),
    FOREIGN KEY (id_servicio) REFERENCES servicios(id_servicio)
);

-- 7. TABLA DE TRANSFERENCIAS (Historial Legal)
-- Registra el costo del trámite y quién lo realizó (Audit Trail).
CREATE TABLE transferencias (
    id_transferencia INT AUTO_INCREMENT PRIMARY KEY,
    id_puesto INT NOT NULL,
    id_socio_saliente INT NOT NULL,
    id_socio_entrante INT NOT NULL,
    id_usuario_tramite INT NOT NULL,
    costo_transferencia DECIMAL(10,2) DEFAULT 0.00,
    fecha_tramite TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    observacion TEXT,
    FOREIGN KEY (id_puesto) REFERENCES puestos(id_puesto),
    FOREIGN KEY (id_socio_saliente) REFERENCES socios(id_socio),
    FOREIGN KEY (id_socio_entrante) REFERENCES socios(id_socio),
    FOREIGN KEY (id_usuario_tramite) REFERENCES usuarios(id_usuario)
);

-- DATOS DE PRUEBA (MOCK DATA)
INSERT INTO usuarios (username, password, nombre_completo, dni, rol) VALUES 
('admin', 'admin123', 'Alexis Ipanaque', '70001122', 'ADMIN'),
('ana_tesoro', '123', 'Ana Lopez', '70003344', 'TESORERO');
------------------------------------------
INSERT INTO usuarios (username, password, nombre_completo, dni, rol) VALUE
('Carlitos', 'jajaja', 'Carlos Carlin', '72525678', 'ADMIN');

INSERT INTO giros (nombre_giro) VALUES ('Abarrotes'), ('Ferretería'), ('Restaurante');

INSERT INTO socios (dni, ruc, nombre, apellido, correo) VALUES 
('11223344', '10112233445', 'Juan', 'Perez', 'juan.perez@email.com'),
('55667788', NULL, 'Miguel', 'Gomez', 'm.gomez@email.com');

INSERT INTO puestos (numero_puesto, pabellon, medidas, id_socio_actual, id_giro) VALUES 
('A-01', 'Pabellón A', '3x3m', 1, 1),
('B-05', 'Pabellón B', '2x2m', 2, 2);

INSERT INTO servicios (nombre_servicio, tipo_cobro, costo_total_externo) VALUES 
('Seguridad Mensual', 'PRORRATEO', 1200.00),
('Limpieza de Pasillos', 'PRORRATEO', 800.00);


select * from socios;
select * from puestos;
select * from usuarios

