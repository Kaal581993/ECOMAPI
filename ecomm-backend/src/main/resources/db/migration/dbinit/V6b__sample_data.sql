-- ===================================================
-- Filename: V3__sample_data.sql
-- Location: src/main/resources/db/migration/
-- Author: Viral Prajapati
-- Date: 2025-09-03
-- Description:
--   Inserts sample products and a test customer user.
-- ===================================================

-- Insert sample user
INSERT INTO Users (username, email, password, name, created_by)
VALUES ('customer1', 'customer1@example.com', 'encryptedPass', 'John Doe', 'system');

-- Assign ROLE_CUSTOMER
INSERT INTO User_Role (user_id, role_id)
SELECT u.id, r.id FROM Users u, Roles r WHERE u.username = 'customer1' AND r.name = 'ROLE_CUSTOMER';

-- Insert sample products
INSERT INTO Products (name, description, price, stock)
VALUES ('Imitation Necklace', 'Gold-plated imitation necklace', 999.99, 50);

INSERT INTO Products (name, description, price, stock)
VALUES ('Silver Bracelet', 'Elegant silver plated bracelet', 499.99, 30);

INSERT INTO Products (name, description, price, stock)                          
VALUES ('Diamond Ring', 'Sparkling diamond ring', 1999.99, 20); 
INSERT INTO Products (name, description, price, stock)              
VALUES ('Pearl Earrings', 'Classic pearl earrings', 299.99, 40);    
INSERT INTO Products (name, description, price, stock)      
VALUES ('Platinum Pendant', 'Stylish platinum pendant', 1499.99, 15);   