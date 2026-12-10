INSERT INTO customers(id,name,phone,address,national_id,password) VALUES
                                                                      (1,'Tariro Moyo','+263771111111','Harare','SAMPLE-NID-001','$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy'),
                                                                      (2,'Kudakwashe Dube','+263772222222','Bulawayo','SAMPLE-NID-002','$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy'),
                                                                      (3,'Nyasha Ndlovu','+263773333333','Mutare','SAMPLE-NID-003','$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy');
INSERT INTO recipients(id,owner_customer_id,recipient_customer_id,active) VALUES
                                                                              (1,1,2,TRUE),(2,1,3,TRUE),(3,2,1,TRUE),(4,3,1,TRUE);
INSERT INTO transfers(id,customer_id,recipient_id,amount,fee,total,status,created_at) VALUES
                                                                                          (1,1,1,50.00,2.00,52.00,'PENDING',CURRENT_TIMESTAMP-INTERVAL '2 hours'),
                                                                                          (2,1,2,100.00,3.00,103.00,'PAID',CURRENT_TIMESTAMP-INTERVAL '10 days'),
                                                                                          (3,2,3,10.00,2.00,12.00,'PENDING',CURRENT_TIMESTAMP-INTERVAL '3 hours'),
                                                                                          (4,3,4,1000.00,30.00,1030.00,'PAID',CURRENT_TIMESTAMP-INTERVAL '1 day'),
                                                                                          (5,1,1,25.00,2.00,27.00,'FAILED',CURRENT_TIMESTAMP-INTERVAL '5 days'),
                                                                                          (6,1,2,200.00,6.00,206.00,'CANCELLED',CURRENT_TIMESTAMP-INTERVAL '20 days'),
                                                                                          (7,2,3,66.67,2.00,68.67,'PENDING',CURRENT_TIMESTAMP-INTERVAL '30 minutes'),
                                                                                          (8,2,3,150.00,4.50,154.50,'PAID',CURRENT_TIMESTAMP-INTERVAL '2 days'),
                                                                                          (9,3,4,75.00,2.25,77.25,'FAILED',CURRENT_TIMESTAMP-INTERVAL '8 days'),
                                                                                          (10,3,4,40.00,2.00,42.00,'PENDING',CURRENT_TIMESTAMP-INTERVAL '90 minutes');
SELECT setval(pg_get_serial_sequence('customers','id'),(SELECT MAX(id) FROM customers));
SELECT setval(pg_get_serial_sequence('recipients','id'),(SELECT MAX(id) FROM recipients));
SELECT setval(pg_get_serial_sequence('transfers','id'),(SELECT MAX(id) FROM transfers));
