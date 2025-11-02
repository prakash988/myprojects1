/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/

CREATE SEQUENCE s_dpr_protocol_customer_subsidiary_access
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


CREATE TABLE dpr_protocol_customer_subsidiary_access(
 protocol_customer_subsidiary_access_id Integer NOT NULL,
 protocol_id Integer NOT NULL,
 customer_id Integer NOT NULL,
 valid_since Timestamp(3),
 valid_until Timestamp(3),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_customer_subsidiary_access_1 ON dpr_protocol_customer_subsidiary_access (protocol_id)
;

CREATE INDEX idx_dpr_protocol_customer_subsidiary_access_2 ON dpr_protocol_customer_subsidiary_access (customer_id)
;

ALTER TABLE dpr_protocol_customer_subsidiary_access ADD CONSTRAINT pk_dpr_protocol_customer_subsidiary_access PRIMARY KEY (protocol_customer_subsidiary_access_id)
;

ALTER TABLE dpr_protocol_customer_subsidiary_access ADD CONSTRAINT ak_dpr_protocol_customer_subsidiary_access_1 UNIQUE (protocol_id,customer_id)
;

CREATE TRIGGER ti_dpr_protocol_customer_subsidiary_access
  BEFORE INSERT
  ON dpr_protocol_customer_subsidiary_access
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_customer_subsidiary_access
  BEFORE UPDATE
  ON dpr_protocol_customer_subsidiary_access
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

ALTER TABLE dpr_protocol_customer_subsidiary_access ADD CONSTRAINT rel_dpr_protocol_customer_subsidiary_access_1 FOREIGN KEY (protocol_id) REFERENCES dpr_protocol (protocol_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_customer_subsidiary_access ADD CONSTRAINT rel_dpr_protocol_customer_subsidiary_access_2 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
