/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dcu_customer ADD customer_vat_ident Character varying(30);


CREATE UNIQUE INDEX uidx_dcu_customer_3 ON dcu_customer (market_id,customer_vat_ident)
WHERE customer_vat_ident is not null;