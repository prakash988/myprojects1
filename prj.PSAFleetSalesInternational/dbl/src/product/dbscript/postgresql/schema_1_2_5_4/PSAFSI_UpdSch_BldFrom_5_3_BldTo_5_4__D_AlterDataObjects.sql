/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

DROP SEQUENCE s_dcu_customer_relation_trn;

ALTER TABLE dcu_customer_relation_trn DROP CONSTRAINT rel_dcu_customer_relation_trn_1;
ALTER TABLE dcu_customer_relation_trn DROP CONSTRAINT rel_dcu_customer_relation_trn_2;
ALTER TABLE dcu_customer_relation_trn DROP CONSTRAINT rel_dcu_customer_relation_trn_3;
ALTER TABLE dcu_customer_relation_trn DROP CONSTRAINT rel_dcu_customer_relation_trn_4;

DROP TRIGGER ti_dcu_customer_relation_trn ON dcu_customer_relation_trn;
DROP TRIGGER tu_dcu_customer_relation_trn ON dcu_customer_relation_trn;

DROP INDEX idx_dcu_customer_relation_trn_1;
DROP INDEX idx_dcu_customer_relation_trn_2;
DROP INDEX idx_dcu_customer_relation_trn_3;
DROP INDEX idx_dcu_customer_relation_trn_4;

ALTER TABLE dcu_customer_relation_trn DROP CONSTRAINT pk_dcu_customer_relation_trn;

DROP TABLE dcu_customer_relation_trn;

DROP VIEW v_customer_relation_for_grid;

CREATE VIEW v_customer_relation_for_grid
 AS
select
  cr.customer_relation_id as customer_relation_id,
  sc.market_id as market_id,
  cr.master_customer_id as master_customer_id,
  cr.slave_customer_id as slave_customer_id,  
  cr.customer_relation_kind as customer_relation_kind,
  sc.customer_code as customer_code,
  sc.customer_national_ident as customer_national_ident,
  sc.customer_legal_name as customer_legal_name,
  sc.customer_care_type as customer_care_type,
  sc.city as city,
  sc.zip as zip,
  sc.is_leaser as is_leaser,
  cr.valid_since as valid_since,
  cr.valid_until as valid_until,
  resolveDataLifecycleState(cr.valid_since, cr.valid_until, true) as state

from dcu_customer_relation cr
     join dcu_customer sc on (sc.customer_id = cr.slave_customer_id)

;


