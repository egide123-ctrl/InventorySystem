-- IMS Database Seed File
CREATE TABLE IF NOT EXISTS users (
    username VARCHAR(50) PRIMARY KEY,
    password VARCHAR(50)
);

-- Seeded SysAdmin Credentials
INSERT INTO users (username, password) VALUES ('24rp01840', '24rp00524');