-- This is data.sql - It inserts initial data into H2 database

-- First, clear existing data
DELETE FROM user_roles;
DELETE FROM role_permissions;
DELETE FROM users;
DELETE FROM roles;
DELETE FROM permissions;

-- Reset sequences for H2
ALTER SEQUENCE permissions_id_seq RESTART WITH 1;
ALTER SEQUENCE roles_id_seq RESTART WITH 1;
ALTER SEQUENCE users_id_seq RESTART WITH 1;

-- Insert Permissions
INSERT INTO permissions (name, description) VALUES 
('USER_READ', 'Can read user information'),
('USER_WRITE', 'Can create and update users'),
('USER_DELETE', 'Can delete users'),
('ROLE_READ', 'Can read role information'),
('ROLE_WRITE', 'Can create and update roles'),
('ROLE_DELETE', 'Can delete roles');

-- Insert Roles
INSERT INTO roles (name, description) VALUES 
('ADMIN', 'Administrator with full access'),
('USER', 'Regular user with basic access');

-- Insert Users (Password: password123)
INSERT INTO users (username, email, password, first_name, last_name, enabled, created_at, updated_at) 
VALUES ('admin', 'admin@rbac.com', 'password123', 'System', 'Admin', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Assign ADMIN role to admin user
INSERT INTO user_roles (user_id, role_id) 
SELECT u.id, r.id FROM users u, roles r 
WHERE u.username = 'admin' AND r.name = 'ADMIN';

-- Assign all permissions to ADMIN role
INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id, p.id FROM roles r, permissions p 
WHERE r.name = 'ADMIN';