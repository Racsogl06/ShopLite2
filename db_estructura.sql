
-- Schema and seed for ShopLite
CREATE TABLE IF NOT EXISTS users(
    id SERIAL PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(200) NOT NULL,
    role VARCHAR(10) NOT NULL
);

CREATE TABLE IF NOT EXISTS products(
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    description TEXT NOT NULL,
    price NUMERIC(10,2) NOT NULL
);

INSERT INTO users(username,password,role) VALUES
    ('admin','admin123','ADMIN')
ON CONFLICT (username) DO NOTHING;

INSERT INTO users(username,password,role) VALUES
    ('user','user123','USER')
ON CONFLICT (username) DO NOTHING;

INSERT INTO products(name,description,price) VALUES
('Teclado mecánico','Teclado con switches rojos',599.99),
('Mouse gamer','Mouse óptico 16000 DPI',299.50),
('Monitor 24"','IPS 144Hz',1899.00)
ON CONFLICT DO NOTHING;
