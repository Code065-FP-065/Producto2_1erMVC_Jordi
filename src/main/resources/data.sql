SET FOREIGN_KEY_CHECKS = 0;
TRUNCATE TABLE alquiler;
TRUNCATE TABLE vehiculo;
TRUNCATE TABLE cliente;
SET FOREIGN_KEY_CHECKS = 1;

-- Clientes
INSERT INTO cliente (id, dni, nombre, apellidos, telefono, email) VALUES
 (1, '12345678A', 'María', 'García López', '+34 612 345 678', 'maria.garcia@email.com'),
 (2, '23456789B', 'Juan', 'Martínez Sánchez', '+34 623 456 789', 'juan.martinez@email.com'),
 (3, '34567890C', 'Ana', 'Rodríguez Pérez', '+34 634 567 890', 'ana.rodriguez@email.com'),
 (4, '45678901D', 'Carlos', 'López Fernández', '+34 645 678 901', 'carlos.lopez@email.com'),
 (5, '56789012E', 'Laura', 'González Ruiz', '+34 656 789 012', 'laura.gonzalez@email.com'),
 (6, '67890123F', 'Pedro', 'Hernández Jiménez', '+34 667 890 123', 'pedro.hernandez@email.com'),
 (7, '78901234G', 'Isabel', 'Díaz Moreno', '+34 678 901 234', 'isabel.diaz@email.com'),
 (8, '89012345H', 'Miguel', 'Muñoz Castro', '+34 689 012 345', 'miguel.munoz@email.com'),
 (9, '90123456I', 'Carmen', 'Sánchez Vargas', '+34 690 123 456', 'carmen.sanchez@email.com'),
 (10,'01234567J', 'David', 'Romero Ortiz', '+34 601 234 567', 'david.romero@email.com');

-- Vehículos (solo 5)
INSERT INTO vehiculo (id, matricula, marca, modelo, estado) VALUES
 (1, '1234ABC', 'Seat', 'Ibiza', 'DISPONIBLE'),
 (2, '5678DEF', 'Volkswagen', 'Golf', 'DISPONIBLE'),
 (3, '9012GHI', 'Ford', 'Focus', 'ALQUILADO'),
 (4, '3456JKL', 'Toyota', 'Corolla', 'EN_MANTENIMIENTO'),
 (5, '7890MNO', 'Peugeot', '3008', 'DISPONIBLE');

-- Alquileres
INSERT INTO alquiler (id, fecha_inicio, fecha_fin, precio_total, estado, dias, precio_dia_aplicado, cliente_id, vehiculo_id) VALUES
 (1, '2026-02-28', '2026-03-07', 280, 'EN_CURSO', 8, 35, 1, 3),
 (2, '2026-03-01', '2026-03-05', 225, 'EN_CURSO', 5, 45, 4, 2),
 (3, '2026-02-15', '2026-02-20', 175, 'FINALIZADO', 5, 35, 3, 1),
 (4, '2026-03-05', '2026-03-12', 455, 'PENDIENTE', 7, 65, 8, 5),
 (5, '2026-02-22', '2026-02-28', 350, 'FINALIZADO', 7, 50, 5, 4),
 (6, '2026-03-10', '2026-03-13', 300, 'PENDIENTE', 4, 75, 2, 3);
