CREATE TABLE IF NOT EXISTS master_tenants (
                                              id SERIAL PRIMARY KEY,
                                              schema_name VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
    );