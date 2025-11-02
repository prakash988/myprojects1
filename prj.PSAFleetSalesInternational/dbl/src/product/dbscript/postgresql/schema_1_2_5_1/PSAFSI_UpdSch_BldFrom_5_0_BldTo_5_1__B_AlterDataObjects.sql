/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/


ALTER TABLE dcu_customer_report_document DROP CONSTRAINT Relationship2;


ALTER TABLE dcu_customer_report_document ADD customer_report_type Character(1) 
        CONSTRAINT customer_report_type_check CHECK (customer_report_type in ('C', 'L'));

ALTER TABLE dcu_customer_report_document ADD leaser_customer_id Integer;


begin transaction;

update dcu_customer_report_document
set customer_report_type = 'C';

commit;


ALTER TABLE dcu_customer_report_document ALTER COLUMN customer_report_type SET NOT NULL;

ALTER TABLE dcu_customer_report_document ADD 
  CONSTRAINT check_dcu_customer_report_document_1 CHECK ((customer_report_type = 'C' and leaser_customer_id is null) or
(customer_report_type = 'L' and leaser_customer_id is not null));

CREATE INDEX idx_dcu_customer_report_document_4 ON dcu_customer_report_document (leaser_customer_id);


ALTER TABLE dcu_customer_report_document ADD CONSTRAINT rel_dcu_customer_report_document_1 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer_report_document ADD CONSTRAINT rel_dcu_customer_report_document_4 FOREIGN KEY (leaser_customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

