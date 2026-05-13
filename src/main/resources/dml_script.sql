-- =========================
-- INSERTAR CATEGORÍAS
-- =========================

INSERT INTO categories (name, description) VALUES
('Electrónica', 'Productos electrónicos'),
('Hogar', 'Artículos para el hogar y cocina'),
('Deportes', 'Equipamiento y accesorios deportivos'),
('Moda', 'Ropa y complementos'),
('Libros', 'Libros y material educativo');


-- =========================
-- INSERTAR PRODUCTOS
-- =========================

INSERT INTO products (name, description, base_price, discount, stock, category_id) VALUES
(
    'Auriculares Bluetooth',
    'Auriculares inalámbricos con cancelación de ruido',
    79.99,
    10,
    25,
    1
),
(
    'Smartwatch',
    'Reloj inteligente con monitor cardíaco',
    149.99,
    15,
    18,
    1
),
(
    'Cafetera Espresso',
    'Cafetera automática para café espresso',
    199.99,
    20,
    10,
    2
),
(
    'Sartén Antiadherente',
    'Sartén de aluminio antiadherente 28cm',
    34.50,
    5,
    40,
    2
),
(
    'Balón de Fútbol',
    'Balón oficial tamaño 5',
    29.99,
    0,
    30,
    3
),
(
    'Mancuernas 10kg',
    'Juego de mancuernas ajustables',
    89.99,
    12,
    15,
    3
),
(
    'Chaqueta Deportiva',
    'Chaqueta ligera impermeable',
    59.99,
    25,
    20,
    4
),
(
    'Zapatillas Running',
    'Zapatillas cómodas para correr',
    120.00,
    18,
    12,
    4
),
(
    'Clean Code',
    'Libro sobre buenas prácticas de programación',
    45.00,
    10,
    50,
    5
),
(
    'Spring Boot en Acción',
    'Guía completa de Spring Boot',
    55.00,
    8,
    35,
    5
);