/*
  Alter database objects

  (c) 2024 Baader Computer, Roman Kunovsky

*/

CREATE SEQUENCE s_dpr_protocol_modification_descriptor_car_model
  INCREMENT BY 1
  START WITH 1000000
  NO MAXVALUE
  NO MINVALUE
  CACHE 20
;



CREATE TABLE dpr_protocol_modification_descriptor_car_model
(
  protocol_modification_descriptor_car_model_id Integer NOT NULL,
  protocol_modification_descriptor_id Integer NOT NULL,
  original_car_model_id Integer NOT NULL,
  replacing_car_model_id Integer NOT NULL,
  car_model_update_rule Character(1) NOT NULL
    CONSTRAINT protocol_mass_modification_car_model_update_rule_check CHECK (car_model_update_rule in ('R', 'C', 'B', 'T', 'N')),
  create_date Timestamp(3),
  create_user_id Integer,
  change_date Timestamp(3),
  change_user_id Integer
)
WITH (
  autovacuum_enabled=true)
;


CREATE INDEX idx_dpr_protocol_modification_descriptor_car_model_1 ON dpr_protocol_modification_descriptor_car_model (protocol_modification_descriptor_id);
CREATE INDEX idx_dpr_protocol_modification_descriptor_car_model_2 ON dpr_protocol_modification_descriptor_car_model (original_car_model_id);
CREATE INDEX idx_dpr_protocol_modification_descriptor_car_model_3 ON dpr_protocol_modification_descriptor_car_model (replacing_car_model_id);

ALTER TABLE dpr_protocol_modification_descriptor_car_model ADD CONSTRAINT pk_dpr_protocol_modification_descriptor_car_model PRIMARY KEY (protocol_modification_descriptor_car_model_id);

ALTER TABLE dpr_protocol_modification_descriptor_car_model ADD CONSTRAINT ak_dpr_protocol_modification_descriptor_car_model_1 UNIQUE (protocol_modification_descriptor_id,original_car_model_id,replacing_car_model_id);


CREATE TRIGGER ti_dpr_protocol_modification_descriptor_car_model
  BEFORE INSERT
  ON dpr_protocol_modification_descriptor_car_model
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_insert()
;


CREATE TRIGGER tu_dpr_protocol_modification_descriptor_car_model
  BEFORE UPDATE
  ON dpr_protocol_modification_descriptor_car_model
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_update()
;


CREATE VIEW v_protocol_modification_descriptor_car_model_for_grid AS
  select
    pmdcm.protocol_modification_descriptor_car_model_id as protocol_modification_descriptor_car_model_id,
    pmdcm.protocol_modification_descriptor_id as protocol_modification_descriptor_id,
    pmdcm.original_car_model_id as original_car_model_id,
    ocm.car_model_code as original_car_model_code,  
    ocm.car_model_name as original_car_model_name,  
    pmdcm.replacing_car_model_id as replacing_car_model_id,
    rcm.car_model_code as replacing_car_model_code,  
    rcm.car_model_name as replacing_car_model_name,  
    pmdcm.car_model_update_rule as car_model_update_rule
  from dpr_protocol_modification_descriptor_car_model pmdcm
       join lca_car_model ocm on (ocm.car_model_id = pmdcm.original_car_model_id)
       join lca_car_model rcm on (rcm.car_model_id = pmdcm.replacing_car_model_id)
  
;

ALTER TABLE dpr_protocol_modification_descriptor_car_model
  ADD CONSTRAINT rel_dpr_protocol_modification_descriptor_car_model_1
    FOREIGN KEY (protocol_modification_descriptor_id)
    REFERENCES dpr_protocol_modification_descriptor (protocol_modification_descriptor_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_modification_descriptor_car_model
  ADD CONSTRAINT rel_dpr_protocol_modification_descriptor_car_model_2
    FOREIGN KEY (original_car_model_id)
    REFERENCES lca_car_model (car_model_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_modification_descriptor_car_model
  ADD CONSTRAINT rel_dpr_protocol_modification_descriptor_car_model_3
    FOREIGN KEY (replacing_car_model_id)
    REFERENCES lca_car_model (car_model_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;
