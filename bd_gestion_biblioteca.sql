-- ============================================
-- Base de Datos: Sistema de Gestión de Biblioteca
-- Generado desde entidades JPA
-- ============================================

DROP DATABASE IF EXISTS bd_gestion_biblioteca;
CREATE DATABASE bd_gestion_biblioteca CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE bd_gestion_biblioteca;

-- ============================================
-- Tabla: usuarios
-- ============================================
CREATE TABLE usuarios (
    id_usuario INT AUTO_INCREMENT PRIMARY KEY,
    nombre_us VARCHAR(100) NOT NULL,
    apellidos_us VARCHAR(100) NOT NULL,
    dni_us INT NOT NULL UNIQUE,
    email_us VARCHAR(100) NOT NULL UNIQUE,
    telefono_us INT NOT NULL,
    rol_us VARCHAR(50) NOT NULL,
    prestamos_usu INT NOT NULL DEFAULT 0,
    estado_usu VARCHAR(50) NOT NULL DEFAULT 'Activo',
    INDEX idx_dni (dni_us),
    INDEX idx_email (email_us)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================
-- Tabla: libros
-- ============================================
CREATE TABLE libros (
    id_libro INT AUTO_INCREMENT PRIMARY KEY,
    isbn_libro VARCHAR(20) UNIQUE,
    titulo_libro VARCHAR(200) NOT NULL,
    autor_libro VARCHAR(100),
    categoria_libro VARCHAR(50),
    editorial_libro VARCHAR(100),
    stock_libro INT NOT NULL DEFAULT 0,
    estado_libro VARCHAR(50) DEFAULT 'Disponible',
    INDEX idx_isbn (isbn_libro),
    INDEX idx_categoria (categoria_libro)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================
-- Tabla: login
-- ============================================
CREATE TABLE login (
    id_login INT AUTO_INCREMENT PRIMARY KEY,
    usuario_login VARCHAR(50) NOT NULL UNIQUE,
    password_login VARCHAR(255) NOT NULL,
    estado_login VARCHAR(20) NOT NULL DEFAULT 'Activo',
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    ultimo_acceso TIMESTAMP NULL,
    INDEX idx_usuario (usuario_login)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================
-- Tabla: prestamos
-- ============================================
CREATE TABLE prestamos (
    id_prestamo INT AUTO_INCREMENT PRIMARY KEY,
    id_usuario INT NOT NULL,
    id_libro INT NOT NULL,
    fecha_prestamo DATE NOT NULL,
    fecha_devolucion DATE,
    estado_prestamo VARCHAR(50) NOT NULL DEFAULT 'Activo',
    
    FOREIGN KEY (id_usuario) REFERENCES usuarios(id_usuario)
        ON DELETE RESTRICT
        ON UPDATE CASCADE,
    FOREIGN KEY (id_libro) REFERENCES libros(id_libro)
        ON DELETE RESTRICT
        ON UPDATE CASCADE,
    
    INDEX idx_usuario (id_usuario),
    INDEX idx_libro (id_libro),
    INDEX idx_estado (estado_prestamo)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================
-- Datos de Prueba
-- ============================================

-- Usuarios de ejemplo
INSERT INTO usuarios (nombre_us, apellidos_us, dni_us, email_us, telefono_us, rol_us, prestamos_usu, estado_usu) VALUES
('Juan', 'Pérez García', 12345678, 'juan.perez@gmail.com', 987654321, 'Administrador', 0, 'Activo'),
('María', 'López Sánchez', 87654321, 'maria.lopez@gmail.com', 912345678, 'Usuario', 2, 'Activo'),
('Carlos', 'Rodríguez Torres', 45678912, 'carlos.rodriguez@gmail.com', 998877665, 'Usuario', 1, 'Activo');

-- Libros de ejemplo
INSERT INTO libros (isbn_libro, titulo_libro, autor_libro, categoria_libro, editorial_libro, stock_libro, estado_libro) VALUES
('978-84-376-0494-7', 'Cien Años de Soledad', 'Gabriel García Márquez', 'Novela', 'Editorial Sudamericana', 5, 'Disponible'),
('978-0-06-112008-4', 'To Kill a Mockingbird', 'Harper Lee', 'Novela', 'HarperCollins', 3, 'Disponible'),
('978-0-452-28423-4', '1984', 'George Orwell', 'Distopía', 'Signet Classics', 4, 'Disponible'),
('978-84-233-4768-5', 'El Principito', 'Antoine de Saint-Exupéry', 'Infantil', 'Salamandra', 8, 'Disponible'),
('978-0-7432-7356-5', 'The Da Vinci Code', 'Dan Brown', 'Thriller', 'Doubleday', 2, 'Disponible');

-- Login de ejemplo (password: admin123)
INSERT INTO login (usuario_login, password_login, estado_login) VALUES
('admin', 'admin123', 'Activo'),
('juan.perez', 'password123', 'Activo'),
('maria.lopez', 'pass456', 'Activo');

-- Préstamos de ejemplo
INSERT INTO prestamos (id_usuario, id_libro, fecha_prestamo, fecha_devolucion, estado_prestamo) VALUES
(2, 1, '2026-02-15', '2026-02-22', 'Activo'),
(2, 3, '2026-02-18', '2026-02-25', 'Activo'),
(3, 2, '2026-02-20', '2026-02-27', 'Activo');

-- ============================================
-- Vistas útiles
-- ============================================

-- Vista de préstamos activos con información completa
CREATE VIEW vista_prestamos_activos AS
SELECT 
    p.id_prestamo,
    u.nombre_us,
    u.apellidos_us,
    u.dni_us,
    l.titulo_libro,
    l.autor_libro,
    p.fecha_prestamo,
    p.fecha_devolucion,
    DATEDIFF(p.fecha_devolucion, CURDATE()) AS dias_restantes,
    p.estado_prestamo
FROM prestamos p
INNER JOIN usuarios u ON p.id_usuario = u.id_usuario
INNER JOIN libros l ON p.id_libro = l.id_libro
WHERE p.estado_prestamo = 'Activo';

-- Vista de libros disponibles
CREATE VIEW vista_libros_disponibles AS
SELECT 
    id_libro,
    isbn_libro,
    titulo_libro,
    autor_libro,
    categoria_libro,
    editorial_libro,
    stock_libro
FROM libros
WHERE estado_libro = 'Disponible' AND stock_libro > 0;

-- ============================================
-- Procedimientos Almacenados
-- ============================================

DELIMITER $$

-- Procedimiento para registrar un préstamo
CREATE PROCEDURE sp_registrar_prestamo(
    IN p_id_usuario INT,
    IN p_id_libro INT,
    IN p_dias_prestamo INT
)
BEGIN
    DECLARE v_stock INT;
    
    -- Verificar stock disponible
    SELECT stock_libro INTO v_stock FROM libros WHERE id_libro = p_id_libro;
    
    IF v_stock > 0 THEN
        -- Insertar préstamo
        INSERT INTO prestamos (id_usuario, id_libro, fecha_prestamo, fecha_devolucion, estado_prestamo)
        VALUES (p_id_usuario, p_id_libro, CURDATE(), DATE_ADD(CURDATE(), INTERVAL p_dias_prestamo DAY), 'Activo');
        
        -- Actualizar stock
        UPDATE libros SET stock_libro = stock_libro - 1 WHERE id_libro = p_id_libro;
        
        -- Actualizar contador de préstamos del usuario
        UPDATE usuarios SET prestamos_usu = prestamos_usu + 1 WHERE id_usuario = p_id_usuario;
    ELSE
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'No hay stock disponible';
    END IF;
END$$

-- Procedimiento para devolver un libro
CREATE PROCEDURE sp_devolver_libro(
    IN p_id_prestamo INT
)
BEGIN
    DECLARE v_id_libro INT;
    DECLARE v_id_usuario INT;
    
    -- Obtener datos del préstamo
    SELECT id_libro, id_usuario INTO v_id_libro, v_id_usuario
    FROM prestamos WHERE id_prestamo = p_id_prestamo;
    
    -- Marcar préstamo como devuelto
    UPDATE prestamos SET estado_prestamo = 'Devuelto' WHERE id_prestamo = p_id_prestamo;
    
    -- Incrementar stock
    UPDATE libros SET stock_libro = stock_libro + 1 WHERE id_libro = v_id_libro;
    
    -- Decrementar contador de préstamos del usuario
    UPDATE usuarios SET prestamos_usu = prestamos_usu - 1 WHERE id_usuario = v_id_usuario;
END$$

DELIMITER ;

-- ============================================
-- Triggers
-- ============================================

DELIMITER $$

-- Trigger para actualizar último acceso en login
CREATE TRIGGER tr_actualizar_ultimo_acceso
BEFORE UPDATE ON login
FOR EACH ROW
BEGIN
    SET NEW.ultimo_acceso = CURRENT_TIMESTAMP;
END$$

DELIMITER ;

-- ============================================
-- Fin del Script
-- ============================================

SELECT 'Base de datos creada exitosamente' AS mensaje;
