/*
  Alter database objects

  (c) 2024 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_protocol_mass_modif_car_model_discount_ref_for_grid;
DROP VIEW v_protocol_mass_modif_car_model_discount_ref_trn_for_grid;


ALTER TABLE dpr_protocol_mass_modification_car_model_discount_ref_trn DROP CONSTRAINT rel_dpr_protocol_mass_modification_car_model_discount_ref_trn_3
;

ALTER TABLE dpr_protocol_mass_modification_car_model_discount_ref_trn DROP CONSTRAINT rel_dpr_protocol_mass_modification_car_model_discount_ref_trn_2
;

ALTER TABLE dpr_protocol_mass_modification_car_model_discount_ref DROP CONSTRAINT rel_dpr_protocol_mass_modification_car_model_discount_ref_3
;

ALTER TABLE dpr_protocol_mass_modification_car_model_discount_ref DROP CONSTRAINT rel_dpr_protocol_mass_modification_car_model_discount_ref_2
;

DROP INDEX idx_dpr_protocol_mass_modification_car_model_discount_ref_trn_4
;

DROP INDEX uidx_dpr_protocol_mass_modif_car_model_discount_ref_trn_5
;

DROP INDEX uidx_dpr_protocol_mass_modif_car_model_discount_ref_trn_4
;

DROP INDEX uidx_dpr_protocol_mass_modif_car_model_discount_ref_trn_3
;

DROP INDEX uidx_dpr_protocol_mass_modif_car_model_discount_ref_trn_2
;

DROP INDEX uidx_dpr_protocol_mass_modif_car_model_discount_ref_trn_1
;

DROP INDEX idx_dpr_protocol_mass_modification_car_model_discount_ref_trn_3
;

DROP INDEX idx_dpr_protocol_mass_modification_car_model_discount_ref_trn_2
;


ALTER TABLE dpr_protocol_mass_modification_car_model_discount_ref_trn DROP CONSTRAINT rel_dpr_protocol_mass_modification_car_model_discount_ref_trn_1
;
ALTER TABLE dpr_protocol_mass_modification_car_model_discount_ref_trn DROP CONSTRAINT rel_dpr_protocol_mass_modification_car_model_discount_ref_trn_4
;
DROP TABLE dpr_protocol_mass_modification_car_model_discount_ref_trn
;

ALTER TABLE ONLY dpr_protocol_mass_modification_car_model_discount_ref DROP CONSTRAINT check_dpr_protocol_mass_modification_car_model_discount_ref_2
;

DROP INDEX idx_dpr_protocol_mass_modification_car_model_discount_ref_3
;

DROP INDEX uidx_dpr_protocol_mass_modification_car_model_discount_ref_5
;

DROP INDEX uidx_dpr_protocol_mass_modification_car_model_discount_ref_4
;

DROP INDEX uidx_dpr_protocol_mass_modification_car_model_discount_ref_3
;

DROP INDEX uidx_dpr_protocol_mass_modification_car_model_discount_ref_2
;

DROP INDEX uidx_dpr_protocol_mass_modification_car_model_discount_ref_1
;

DROP INDEX idx_dpr_protocol_mass_modification_car_model_discount_ref_2
;


ALTER TABLE dpr_protocol_mass_modification_car_model_discount_ref DROP CONSTRAINT rel_dpr_protocol_mass_modification_car_model_discount_ref_1
;
DROP TABLE dpr_protocol_mass_modification_car_model_discount_ref
;


ALTER TABLE dpr_protocol_mass_modification_car_model ADD sort_order Integer;

begin transaction;

update dpr_protocol_mass_modification_car_model
set sort_order = 0;

commit;

ALTER TABLE dpr_protocol_mass_modification_car_model ALTER COLUMN sort_order SET NOT NULL;



CREATE TABLE dpr_protocol_mass_modification_car_model_discount_ref
(
  protocol_mass_modification_car_model_discount_ref_id Integer NOT NULL,
  protocol_mass_modification_car_model_id Integer NOT NULL,
  reference_car_model_id Integer NOT NULL,
  reference_type Character(1) NOT NULL
    CONSTRAINT protocol_mass_modification_car_model_reference_type_check CHECK (reference_type in ('O', 'N')),
  sort_order Integer NOT NULL,
  is_selected Boolean NOT NULL,
  priority Integer,
  discount Numeric(5,2),
  create_date Timestamp(3),
  create_user_id Integer,
  change_date Timestamp(3),
  change_user_id Integer,
  CONSTRAINT check_dpr_protocol_mass_modification_car_model_discount_ref_1 CHECK ((is_selected = true and priority is not null and discount is not null) or
(is_selected = false and priority is null and discount is null))
)
WITH (
  autovacuum_enabled=true)
;


CREATE INDEX idx_dpr_protocol_mass_modification_car_model_discount_ref_1 ON dpr_protocol_mass_modification_car_model_discount_ref (protocol_mass_modification_car_model_id)
;


CREATE INDEX idx_dpr_protocol_mass_modification_car_model_discount_ref_2 ON dpr_protocol_mass_modification_car_model_discount_ref (reference_car_model_id)
;


ALTER TABLE dpr_protocol_mass_modification_car_model_discount_ref ADD CONSTRAINT pk_dpr_protocol_mass_modification_car_model_discount_ref PRIMARY KEY (protocol_mass_modification_car_model_discount_ref_id)
;


ALTER TABLE dpr_protocol_mass_modification_car_model_discount_ref ADD CONSTRAINT ak_dpr_protocol_mass_modification_car_model_discount_ref_1 UNIQUE (protocol_mass_modification_car_model_id,reference_car_model_id)
;


CREATE TRIGGER ti_dpr_protocol_mass_modification_car_model_discount_ref
  BEFORE INSERT
  ON dpr_protocol_mass_modification_car_model_discount_ref
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_insert()
;


CREATE TRIGGER tu_dpr_protocol_mass_modification_car_model_discount_ref
  BEFORE UPDATE
  ON dpr_protocol_mass_modification_car_model_discount_ref
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_mass_modification_car_model_discount_ref_trn
(
  protocol_mass_modification_car_model_discount_ref_trn_id Integer NOT NULL,
  protocol_mass_modification_car_model_id Integer NOT NULL,
  reference_car_model_id Integer NOT NULL,
  transaction_id Integer NOT NULL,
  reference_type Character(1) NOT NULL
    CONSTRAINT protocol_mass_modification_car_model_reference_type_check CHECK (reference_type in ('O', 'N')),
  sort_order Integer NOT NULL,
  is_selected Boolean NOT NULL,
  priority Integer,
  discount Numeric(5,2),
  original_change_date Timestamp(3),
  create_date Timestamp(3),
  create_user_id Integer,
  change_date Timestamp(3),
  change_user_id Integer,
  CONSTRAINT check_dpr_protocol_mass_modif_car_model_discount_ref_trn_1 CHECK ((is_selected = true and priority is not null and discount is not null) or
(is_selected = false and priority is null and discount is null))
)
WITH (
  autovacuum_enabled=true)
;


CREATE INDEX idx_dpr_protocol_mass_modification_car_model_discount_ref_trn_1 ON dpr_protocol_mass_modification_car_model_discount_ref_trn (protocol_mass_modification_car_model_id)
;


CREATE INDEX idx_dpr_protocol_mass_modification_car_model_discount_ref_trn_2 ON dpr_protocol_mass_modification_car_model_discount_ref_trn (reference_car_model_id)
;


CREATE INDEX idx_dpr_protocol_mass_modification_car_model_discount_ref_trn_3 ON dpr_protocol_mass_modification_car_model_discount_ref_trn (transaction_id)
;


ALTER TABLE dpr_protocol_mass_modification_car_model_discount_ref_trn ADD CONSTRAINT pk_dpr_protocol_mass_modification_car_model_discount_ref_trn PRIMARY KEY (protocol_mass_modification_car_model_discount_ref_trn_id)
;


ALTER TABLE dpr_protocol_mass_modification_car_model_discount_ref_trn ADD CONSTRAINT ak_dpr_protocol_mass_modification_car_model_discount_ref_trn_1 UNIQUE (protocol_mass_modification_car_model_id,reference_car_model_id,transaction_id)
;


CREATE TRIGGER ti_dpr_protocol_mass_modification_car_model_discount_ref_trn
  BEFORE INSERT
  ON dpr_protocol_mass_modification_car_model_discount_ref_trn
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_insert()
;


CREATE TRIGGER tu_dpr_protocol_mass_modification_car_model_discount_ref_trn
  BEFORE UPDATE
  ON dpr_protocol_mass_modification_car_model_discount_ref_trn
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_update()
;



CREATE VIEW v_protocol_mass_modif_car_model_discount_ref_for_grid AS
  select 
    df.protocol_mass_modification_car_model_discount_ref_id as protocol_mass_modification_car_model_discount_ref_id,
    df.protocol_mass_modification_car_model_id as protocol_mass_modification_car_model_id,  
    cm.car_model_id as car_model_id,
    cm.car_model_code as car_model_code,
    cm.car_model_name as car_model_name,
    df.reference_type as reference_type,
    df.sort_order as sort_order,
    df.is_selected as is_selected,
    df.discount as discount,
    df.priority as priority
  
  from dpr_protocol_mass_modification_car_model_discount_ref df
       join dpr_protocol_mass_modification_car_model pmmcm on (pmmcm.protocol_mass_modification_car_model_id = df.reference_car_model_id)
       join lca_car_model cm on (cm.car_model_id = pmmcm.car_model_id)
;


CREATE VIEW v_protocol_mass_modif_car_model_discount_ref_trn_for_grid AS
  select 
    dft.protocol_mass_modification_car_model_discount_ref_trn_id as protocol_mass_modification_car_model_discount_ref_trn_id,
    dft.protocol_mass_modification_car_model_id as protocol_mass_modification_car_model_id,
    dft.transaction_id as transaction_id,
    cm.car_model_id as car_model_id,
    cm.car_model_code as car_model_code,
    cm.car_model_name as car_model_name,  
    dft.reference_type as reference_type, 
    dft.sort_order as sort_order,        
    dft.is_selected as is_selected,
    dft.discount as discount,
    dft.priority as priority,
    dft.original_change_date as original_change_date
  
  from dpr_protocol_mass_modification_car_model_discount_ref_trn dft
       join dpr_protocol_mass_modification_car_model pmmcm on (pmmcm.protocol_mass_modification_car_model_id = dft.reference_car_model_id)
       join lca_car_model cm on (cm.car_model_id = pmmcm.car_model_id)
;


ALTER TABLE dpr_protocol_mass_modification_car_model_discount_ref
  ADD CONSTRAINT rel_dpr_protocol_mass_modification_car_model_discount_ref_1
    FOREIGN KEY (protocol_mass_modification_car_model_id)
    REFERENCES dpr_protocol_mass_modification_car_model (protocol_mass_modification_car_model_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;


ALTER TABLE dpr_protocol_mass_modification_car_model_discount_ref_trn
  ADD CONSTRAINT rel_dpr_protocol_mass_modification_car_model_discount_ref_trn_1
    FOREIGN KEY (protocol_mass_modification_car_model_id)
    REFERENCES dpr_protocol_mass_modification_car_model (protocol_mass_modification_car_model_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;


ALTER TABLE dpr_protocol_mass_modification_car_model_discount_ref_trn
  ADD CONSTRAINT rel_dpr_protocol_mass_modification_car_model_discount_ref_trn_3
    FOREIGN KEY (transaction_id)
    REFERENCES dsy_transaction (transaction_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;


ALTER TABLE dpr_protocol_mass_modification_car_model_discount_ref
  ADD CONSTRAINT rel_dpr_protocol_mass_modification_car_model_discount_ref_2
    FOREIGN KEY (reference_car_model_id)
    REFERENCES dpr_protocol_mass_modification_car_model (protocol_mass_modification_car_model_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_mass_modification_car_model_discount_ref_trn
  ADD CONSTRAINT rel_dpr_protocol_mass_modification_car_model_discount_ref_trn_2
    FOREIGN KEY (reference_car_model_id)
    REFERENCES dpr_protocol_mass_modification_car_model (protocol_mass_modification_car_model_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;
