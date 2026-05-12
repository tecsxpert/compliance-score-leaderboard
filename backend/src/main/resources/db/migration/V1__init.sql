CREATE TABLE IF NOT EXISTS users (
    id BIGSERIAL PRIMARY KEY,
    email VARCHAR(120) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS compliance_record (
    id BIGSERIAL PRIMARY KEY,
    company_name VARCHAR(140) NOT NULL,
    compliance_score INT NOT NULL CHECK (compliance_score >= 0 AND compliance_score <= 100),
    status VARCHAR(30) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_compliance_status ON compliance_record (status);

CREATE TABLE IF NOT EXISTS compliance_score (
    id BIGSERIAL PRIMARY KEY,
    employee_name VARCHAR(255) NOT NULL,
    score INT NOT NULL CHECK (score >= 0 AND score <= 100),
    department VARCHAR(255),
    status VARCHAR(50)
);
