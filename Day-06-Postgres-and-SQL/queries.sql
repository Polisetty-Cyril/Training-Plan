SELECT c.name, a.account_number, a.type, a.balance
FROM customers c
JOIN accounts a ON a.customer_id = c.id;