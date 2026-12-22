INSERT INTO customers (name, email, phone) VALUES
('Ravi', 'ravi@mail.com', '9999999999'),
('Rajesh', 'rajesh@mail.com', '8888888888'),
('Ananya', 'ananya@mail.com', '7777777777'),
('Meera', 'meera@mail.com', '6666666666');


INSERT INTO accounts (customer_id, account_number, type, balance) VALUES
(1, 'ACC1001', 'SAVINGS', 15000.00),
(1, 'ACC1002', 'CURRENT', 5000.00),
(2, 'ACC2001', 'SAVINGS', 8000.00),
(3, 'ACC3001', 'SAVINGS', 0.00);

INSERT INTO transactions (account_id, type, amount) VALUES
(1, 'DEPOSIT', 20000.00),
(1, 'WITHDRAWAL', 5000.00),
(2, 'DEPOSIT', 5000.00),
(3, 'DEPOSIT', 10000.00),
(3, 'WITHDRAWAL', 2000.00);


