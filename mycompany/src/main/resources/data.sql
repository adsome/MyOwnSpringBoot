-- Explicitly drop the table if it exists to ensure a clean start for testing
-- This is useful when using ddl-auto=update or create
DROP TABLE IF EXISTS Employees;

-- Create the Employees table ONLY IF IT DOES NOT ALREADY EXIST.
-- This prevents startup failure if the table is already present.
CREATE TABLE IF NOT EXISTS Employees (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(255) NOT NULL UNIQUE,
    email VARCHAR(255)
);

-- Insert statements for the Employees table (User entity)

INSERT INTO Employees (username, email) VALUES
('alice_dev', 'alice@company.com');

INSERT INTO Employees (username, email) VALUES
('bob_tester', 'bob@company.com');

INSERT INTO Employees (username, email) VALUES
('charlie_pm', 'charlie@company.com');