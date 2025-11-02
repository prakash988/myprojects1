/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dsa_sale ADD effective_leaser_customer_id Integer;
ALTER TABLE dsa_sale ADD effective_catalogue_price Numeric(10,2);
ALTER TABLE dsa_sale ADD effective_invoice_amount Numeric(10,2);

CREATE INDEX idx_dsa_sale_25 ON dsa_sale (effective_leaser_customer_id);

ALTER TABLE dsa_sale ADD CONSTRAINT rel_dsa_sale_25 FOREIGN KEY (effective_leaser_customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION;
