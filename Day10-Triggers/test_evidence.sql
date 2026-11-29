USE retail_audit_db;

-- Test the AFTER UPDATE trigger
UPDATE product_price
SET selling_price = 68000
WHERE product_id = 1;

-- Verify the updated product
SELECT * FROM product_price
WHERE product_id = 1;

-- Verify the audit record
SELECT * FROM price_audit;

-- testing BEFORE Trigger with correct value
UPDATE product_price
SET selling_price = 60000
WHERE product_id = 1;

-- testing BEFORE trigger with incorrect value
UPDATE product_price
SET selling_price = 35000
WHERE product_id = 1;

