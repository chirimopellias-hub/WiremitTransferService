-- (a) Pending transfers older than one hour, with sender and recipient names.
SELECT t.id, sender.name AS sender_name, recipient.name AS recipient_name,
       t.amount,t.fee,t.total,t.created_at
FROM transfers t
         JOIN customers sender ON sender.id=t.customer_id
         JOIN recipients r ON r.id=t.recipient_id AND r.owner_customer_id=t.customer_id
         JOIN customers recipient ON recipient.id=r.recipient_customer_id
WHERE t.status='PENDING' AND t.created_at < CURRENT_TIMESTAMP-INTERVAL '1 hour'
ORDER BY t.created_at;

-- (b) Current-month transfer totals and fees by customer, highest total first.
SELECT c.id,c.name,COALESCE(SUM(t.amount),0) AS amount_total,
       COALESCE(SUM(t.fee),0) AS fee_total,COUNT(t.id) AS transfer_count
FROM customers c LEFT JOIN transfers t ON t.customer_id=c.id
    AND t.created_at >= date_trunc('month',CURRENT_TIMESTAMP)
GROUP BY c.id,c.name ORDER BY amount_total DESC;

-- (c) Customers who have never sent a transfer.
SELECT c.id,c.name,c.phone FROM customers c
WHERE NOT EXISTS (SELECT 1 FROM transfers t WHERE t.customer_id=c.id);
