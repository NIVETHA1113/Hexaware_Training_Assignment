CREATE DATABASE retail_audit_db;
USE retail_audit_db;

CREATE TABLE product_price (
    product_id INT PRIMARY KEY AUTO_INCREMENT,
    product_name VARCHAR(100) NOT NULL,
    cost_price DECIMAL(10,2) NOT NULL,
    selling_price DECIMAL(10,2) NOT NULL
) ENGINE = InnoDB;

CREATE TABLE price_audit (
    audit_id INT PRIMARY KEY AUTO_INCREMENT,
    product_id INT NOT NULL,
    old_price DECIMAL(10,2),
    new_price DECIMAL(10,2),
    changed_by VARCHAR(288),
    changed_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (product_id)
        REFERENCES product_price(product_id)
) ENGINE = InnoDB;

INSERT INTO product_price
(product_name, cost_price, selling_price)
VALUES
('Laptop', 40000, 55000),
('Mobile', 15000, 22000),
('Headphones', 800, 1500),
('Keyboard', 500, 1000),
('Mouse', 300, 600),
('Monitor', 8000, 12000),
('Printer', 6000, 9000),
('Speaker', 1000, 2000),
('Tablet', 18000, 25000),
('Smartwatch', 2500, 4000);

SELECT * FROM product_price;
SELECT * FROM price_audit;

-- Task 1: Record product price changes automatically

DELIMITER //

CREATE TRIGGER trg_price_audit
AFTER UPDATE ON product_price
FOR EACH ROW
BEGIN
    IF OLD.selling_price <> NEW.selling_price THEN
        INSERT INTO price_audit
        (product_id, old_price, new_price, changed_by, changed_at)
        VALUES
        (NEW.product_id, OLD.selling_price,
         NEW.selling_price, USER(), NOW());
         -- NOW() will return the current date and time
    END IF;
END //

DELIMITER ;
SHOW TRIGGERS;
SELECT * FROM product_price
WHERE product_id = 1;


-- Task 2: Prevent selling prices below cost price using BEFORE Trigger

DELIMITER //

CREATE TRIGGER trg_validate_price
BEFORE UPDATE ON product_price
FOR EACH ROW
BEGIN
    IF NEW.selling_price < NEW.cost_price THEN
        SIGNAL SQLSTATE '45000'
        -- SIGNAL SQLSTATE '45000' raises a user-defined error
        SET MESSAGE_TEXT = 'Selling price cannot be below cost price';
    END IF;
END //

DELIMITER ;

-- Task 3A: Test single-row update

UPDATE product_price
SET selling_price = 23000
WHERE product_id = 2;

SELECT * FROM price_audit;

-- Task 3B: Test multi-row update

UPDATE product_price
SET selling_price = selling_price + 500
WHERE product_id IN (3, 4, 5);

SELECT * FROM product_price;

SELECT * FROM price_audit;
-- MySQL triggers are row-level triggers.
-- FOR EACH ROW executes the trigger once for every affected row.