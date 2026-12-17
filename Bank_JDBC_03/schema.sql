USE jap92;

CREATE TABLE IF NOT EXISTS bank_accounts (
    account_number INT PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    password VARCHAR(100) NOT NULL,
    balance DOUBLE NOT NULL DEFAULT 0.0
);

CREATE TABLE IF NOT EXISTS bank_transactions (
    id INT AUTO_INCREMENT PRIMARY KEY,
    sender_account INT NOT NULL,
    receiver_account INT NOT NULL,
    amount DOUBLE NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (sender_account) REFERENCES bank_accounts(account_number),
    FOREIGN KEY (receiver_account) REFERENCES bank_accounts(account_number)
);
