/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dcu_customer_report_document_item ADD bonus_id Integer;

ALTER TABLE dcu_customer_report_document_item DROP CONSTRAINT check_dcu_customer_report_document_item_1;

ALTER TABLE dcu_customer_report_document_item ADD CONSTRAINT check_dcu_customer_report_document_item_1 CHECK ((customer_report_part = 'C' and protocol_id is null and bonus_id is null) or
(customer_report_part = 'P' and protocol_id is not null and bonus_id is null) or
(customer_report_part = 'B' and protocol_id is null and bonus_id is not null));

CREATE INDEX idx_dcu_customer_report_document_item_3 ON dcu_customer_report_document_item (bonus_id);

ALTER TABLE dcu_customer_report_document_item ADD CONSTRAINT rel_dcu_customer_report_document_item_3 FOREIGN KEY (bonus_id) REFERENCES dbo_bonus (bonus_id) ON DELETE NO ACTION ON UPDATE NO ACTION;
