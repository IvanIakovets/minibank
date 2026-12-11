CREATE SCHEMA IF NOT EXISTS account_schema;

CREATE TABLE IF NOT EXISTS account_schema.accounts (
    id BIGSERIAL PRIMARY KEY,
    account_number VARCHAR(20) NOT NULL UNIQUE,
    user_id BIGINT NOT NULL,
    balance DECIMAL(19, 2) DEFAULT 0.00,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
    );

CREATE INDEX IF NOT EXISTS idx_accounts_user_id ON account_schema.accounts(user_id);
CREATE INDEX IF NOT EXISTS idx_accounts_account_number ON account_schema.accounts(account_number);