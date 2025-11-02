/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/



CREATE SEQUENCE s_dcu_customer_report_document
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dcu_customer_report_document_item
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


CREATE TABLE dcu_customer_report_document(
 customer_report_document_id Integer NOT NULL,
 customer_id Integer NOT NULL,
 document_id Integer NOT NULL,
 comment Text,
 created_by Integer NOT NULL,
 created_at Timestamp(3) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dcu_customer_report_document_1 ON dcu_customer_report_document (customer_id)
;

CREATE INDEX idx_dcu_customer_report_document_2 ON dcu_customer_report_document (document_id)
;

CREATE INDEX idx_dcu_customer_report_document_3 ON dcu_customer_report_document (created_by)
;

ALTER TABLE dcu_customer_report_document ADD CONSTRAINT pk_dcu_customer_report_document PRIMARY KEY (customer_report_document_id)
;

ALTER TABLE dcu_customer_report_document ADD CONSTRAINT ak_dcu_customer_report_document_1 UNIQUE (customer_id,document_id)
;

CREATE TRIGGER ti_dcu_customer_report_document
  BEFORE INSERT
  ON dcu_customer_report_document
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dcu_customer_report_document
  BEFORE UPDATE
  ON dcu_customer_report_document
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dcu_customer_report_document_item(
 customer_report_document_item_id Integer NOT NULL,
 customer_report_document_id Integer NOT NULL,
 customer_report_part Character(1) NOT NULL
        CONSTRAINT customer_report_part_check CHECK (customer_report_part in ('B', 'C', 'P')),
 protocol_id Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dcu_customer_report_document_item_1 CHECK ((customer_report_part = 'P' and protocol_id is not null) or
(customer_report_part <> 'P' and protocol_id is null))
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dcu_customer_report_document_item_1 ON dcu_customer_report_document_item (customer_report_document_id)
;

CREATE INDEX idx_dcu_customer_report_document_item_2 ON dcu_customer_report_document_item (protocol_id)
;

CREATE UNIQUE INDEX uidx_dcu_customer_report_document_item_1 ON dcu_customer_report_document_item (customer_report_document_id,customer_report_part,protocol_id)
;

ALTER TABLE dcu_customer_report_document_item ADD CONSTRAINT pk_dcu_customer_report_document_item PRIMARY KEY (customer_report_document_item_id)
;

CREATE TRIGGER ti_dcu_customer_report_document_item
  BEFORE INSERT
  ON dcu_customer_report_document_item
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dcu_customer_report_document_item
  BEFORE UPDATE
  ON dcu_customer_report_document_item
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

ALTER TABLE dcu_customer_report_document ADD CONSTRAINT Relationship2 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer_report_document ADD CONSTRAINT rel_dcu_customer_report_document_2 FOREIGN KEY (document_id) REFERENCES dre_document (document_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer_report_document ADD CONSTRAINT rel_dcu_customer_report_document_3 FOREIGN KEY (created_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer_report_document_item ADD CONSTRAINT rel_dcu_customer_report_document_item_1 FOREIGN KEY (customer_report_document_id) REFERENCES dcu_customer_report_document (customer_report_document_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer_report_document_item ADD CONSTRAINT rel_dcu_customer_report_document_item_2 FOREIGN KEY (protocol_id) REFERENCES dpr_protocol (protocol_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
