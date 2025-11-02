/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/


CREATE SEQUENCE s_dcu_customer_relation_trn
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


CREATE TABLE dcu_customer_relation_trn(
 customer_relation_trn_id Integer NOT NULL,
 customer_relation_id Integer,
 master_customer_id Integer,
 slave_customer_id Integer,
 transaction_id Integer NOT NULL,
 customer_relation_kind Character(1)
        CONSTRAINT customer_relation_kind_check CHECK (customer_relation_kind in ('C', 'N')),
 valid_since Timestamp(3),
 valid_until Timestamp(3),
 is_deleted Boolean NOT NULL,
 original_change_date Timestamp(3),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dcu_customer_relation_trn_1 CHECK (customer_relation_id is not null or (master_customer_id is not null and slave_customer_id is not null)),
  CONSTRAINT check_dcu_customer_relation_trn_2 CHECK ((customer_relation_id is not null) or (is_deleted = false))
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dcu_customer_relation_trn_1 ON dcu_customer_relation_trn (customer_relation_id)
;

CREATE INDEX idx_dcu_customer_relation_trn_2 ON dcu_customer_relation_trn (master_customer_id)
;

CREATE INDEX idx_dcu_customer_relation_trn_3 ON dcu_customer_relation_trn (slave_customer_id)
;

CREATE INDEX idx_dcu_customer_relation_trn_4 ON dcu_customer_relation_trn (transaction_id)
;

ALTER TABLE dcu_customer_relation_trn ADD CONSTRAINT pk_dcu_customer_relation_trn PRIMARY KEY (customer_relation_trn_id)
;

CREATE TRIGGER ti_dcu_customer_relation_trn
  BEFORE INSERT
  ON dcu_customer_relation_trn
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dcu_customer_relation_trn
  BEFORE UPDATE
  ON dcu_customer_relation_trn
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

CREATE VIEW v_customer_relation_for_grid
 AS
select
  cr.customer_relation_id as customer_relation_id,
  cr.master_customer_id as master_customer_id,
  cr.slave_customer_id as slave_customer_id,
  sc.customer_code as customer_code,
  sc.customer_national_ident as customer_national_ident,
  sc.customer_legal_name as customer_legal_name,
  sc.city as city,
  sc.zip as zip,
  sc.is_leaser as is_leaser,
  cr.valid_since as valid_since,
  cr.valid_until as valid_until

from dcu_customer_relation cr
     join dcu_customer sc on (sc.customer_id = cr.slave_customer_id)

;

ALTER TABLE dcu_customer_relation_trn ADD CONSTRAINT rel_dcu_customer_relation_trn_1 FOREIGN KEY (customer_relation_id) REFERENCES dcu_customer_relation (customer_relation_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer_relation_trn ADD CONSTRAINT rel_dcu_customer_relation_trn_2 FOREIGN KEY (master_customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer_relation_trn ADD CONSTRAINT rel_dcu_customer_relation_trn_3 FOREIGN KEY (slave_customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer_relation_trn ADD CONSTRAINT rel_dcu_customer_relation_trn_4 FOREIGN KEY (transaction_id) REFERENCES dsy_transaction (transaction_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

