/*
  Alter database objects

  (c) 2023 Baader Computer, Simon Kohout

*/

ALTER TABLE dcu_customer ADD COLUMN preferred_language_id Integer;

CREATE INDEX idx_dcu_customer_24 ON dcu_customer (preferred_language_id);

ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_24 FOREIGN KEY (preferred_language_id) REFERENCES lsy_language (language_id) ON DELETE NO ACTION ON UPDATE NO ACTION;

