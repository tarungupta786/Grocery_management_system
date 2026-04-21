-- ============================================================
--  Grocery Management System — MySQL Schema
--  Run this file once to set up your database
-- ============================================================

CREATE DATABASE IF NOT EXISTS grocery_db;
USE grocery_db;

-- ── Categories ─────────────────────────────────────────────
CREATE TABLE IF NOT EXISTS categories (
    id   INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE
);

INSERT IGNORE INTO categories (name) VALUES
    ('Dairy'), ('Produce'), ('Grains'), ('Beverages'), ('Snacks'), ('Other');

-- ── Suppliers ──────────────────────────────────────────────
CREATE TABLE IF NOT EXISTS suppliers (
    id    INT AUTO_INCREMENT PRIMARY KEY,
    name  VARCHAR(150) NOT NULL,
    phone VARCHAR(20),
    email VARCHAR(100)
);

INSERT IGNORE INTO suppliers (name) VALUES
    ('Amul'), ('India Gate'), ('Local Market'),
    ('Patanjali'), ('Nestle'), ('Tata'), ('Ashirwad'),
    ('Mother Dairy'), ('PepsiCo'), ('Bisleri');

-- ── Grocery Items ──────────────────────────────────────────
CREATE TABLE IF NOT EXISTS grocery_items (
    id              INT AUTO_INCREMENT PRIMARY KEY,
    name            VARCHAR(150) NOT NULL,
    category_id     INT NOT NULL,
    supplier_id     INT,
    quantity        DOUBLE  NOT NULL DEFAULT 0,
    unit            VARCHAR(20) NOT NULL,
    price_per_unit  DECIMAL(10,2) NOT NULL,
    min_stock_level DOUBLE  NOT NULL DEFAULT 5,
    image_url       VARCHAR(500),
    expiry_date     DATE,
    created_at      TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (category_id) REFERENCES categories(id),
    FOREIGN KEY (supplier_id) REFERENCES suppliers(id)
);

-- ── Sample Data ────────────────────────────────────────────
INSERT IGNORE INTO grocery_items
    (name, category_id, supplier_id, quantity, unit, price_per_unit, min_stock_level, expiry_date)
VALUES
    ('Amul Milk',       1, 1,  50, 'L',       58.00, 10, '2026-03-25'),
    ('Basmati Rice',    3, 2,   8, 'kg',      120.00, 15, '2026-12-01'),
    ('Tomatoes',        2, 3,   3, 'kg',       40.00,  5, '2026-03-22'),
    ('Paneer',          1, 1,   0, 'kg',      320.00,  5, '2026-03-21'),
    ('Tata Tea',        4, 6,  12, 'packets', 180.00,  5, '2027-06-01'),
    ('Wheat Flour',     3, 7,  25, 'kg',       55.00, 10, '2026-09-15'),
    ('Lays Chips',      5, 9,   4, 'packets',  20.00, 10, '2026-05-30'),
    ('Onions',          2, 3,  15, 'kg',       30.00,  5, '2026-04-10'),
    ('Curd',            1, 8,  20, 'L',        45.00,  8, '2026-03-23'),
    ('Maggi Noodles',   5, 5,  30, 'packets',  14.00, 20, '2027-01-01'),
    ('Mineral Water',   4, 10,  6, 'L',        20.00, 12, '2027-12-01'),
    ('Mustard Oil',     6, 4,   8, 'L',       175.00,  3, '2026-11-01');

-- ── Bills ──────────────────────────────────────────────────
CREATE TABLE IF NOT EXISTS bills (
    id           INT AUTO_INCREMENT PRIMARY KEY,
    total_amount DECIMAL(10,2) NOT NULL,
    created_at   TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ── Bill Items ─────────────────────────────────────────────
CREATE TABLE IF NOT EXISTS bill_items (
    id         INT AUTO_INCREMENT PRIMARY KEY,
    bill_id    INT NOT NULL,
    item_id    INT NOT NULL,
    quantity   DOUBLE NOT NULL,
    unit_price DECIMAL(10,2) NOT NULL,
    subtotal   DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (bill_id) REFERENCES bills(id),
    FOREIGN KEY (item_id) REFERENCES grocery_items(id)
);

-- ── Useful Views ───────────────────────────────────────────
CREATE OR REPLACE VIEW low_stock_view AS
SELECT gi.id, gi.name, c.name AS category, gi.quantity,
       gi.unit, gi.min_stock_level, gi.price_per_unit, gi.expiry_date
FROM   grocery_items gi
JOIN   categories c ON gi.category_id = c.id
WHERE  gi.quantity < gi.min_stock_level;

CREATE OR REPLACE VIEW inventory_summary AS
SELECT c.name AS category,
       COUNT(gi.id) AS total_items,
       SUM(gi.quantity * gi.price_per_unit) AS total_value
FROM   grocery_items gi
JOIN   categories c ON gi.category_id = c.id
GROUP  BY c.name;
