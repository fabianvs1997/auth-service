CREATE TABLE users (
    id            UUID         PRIMARY KEY,
    email         VARCHAR(255) NOT NULL,
    password_hash VARCHAR(100) NOT NULL,
    role          VARCHAR(20)  NOT NULL,
    created_at    TIMESTAMPTZ  NOT NULL DEFAULT now(),
    CONSTRAINT ck_users_role CHECK (role IN ('USER'))
);

-- Unicidad sin distinguir mayúsculas: evita registrar "Ana@x.com" y "ana@x.com" como cuentas distintas.
CREATE UNIQUE INDEX uk_users_email_lower ON users (LOWER(email));
