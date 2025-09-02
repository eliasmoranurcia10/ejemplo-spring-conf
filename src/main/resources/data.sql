CREATE TABLE IF NOT EXISTS empleado (
    id SERIAL PRIMARY KEY,
    nombres VARCHAR(100) NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    salario NUMERIC(10,2) NOT NULL
);

INSERT INTO empleado (nombres, apellidos, salario) VALUES
('Juan', 'Pérez', 2500.50),
('María', 'Gómez', 3200.00),
('Carlos', 'Ramírez', 2800.75),
('Ana', 'Torres', 4000.00),
('Luis', 'Fernández', 3500.25);