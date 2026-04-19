-- Setup script for product-service database
-- Run this with: psql -U postgres -f setup-database.sql

-- Create the database
CREATE DATABASE product_db;

-- Create the user 'sa' with password 'sa'
CREATE USER sa WITH PASSWORD 'sa';

-- Grant all privileges on the database to the user
GRANT ALL PRIVILEGES ON DATABASE product_db TO sa;

-- Connect to the database (Note: You may need to run the rest in a separate session)
\c product_db

-- Grant privileges on schema (PostgreSQL 15+)
GRANT ALL ON SCHEMA public TO sa;
GRANT ALL PRIVILEGES ON ALL TABLES IN SCHEMA public TO sa;
GRANT ALL PRIVILEGES ON ALL SEQUENCES IN SCHEMA public TO sa;

-- Grant default privileges for future objects
ALTER DEFAULT PRIVILEGES IN SCHEMA public GRANT ALL ON TABLES TO sa;
ALTER DEFAULT PRIVILEGES IN SCHEMA public GRANT ALL ON SEQUENCES TO sa;

-- Verify setup
\du sa
\l product_db
