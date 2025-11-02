/*
  Alter database objects

  (c) 2020 Baader Computer, Roman Kunovsky

*/


ALTER TABLE dcu_customer ADD last_protocol_id Integer;


CREATE INDEX idx_dcu_customer_16 ON dcu_customer (last_protocol_id);


ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_16 FOREIGN KEY (last_protocol_id) REFERENCES dpr_protocol (protocol_id) ON DELETE NO ACTION ON UPDATE NO ACTION;
