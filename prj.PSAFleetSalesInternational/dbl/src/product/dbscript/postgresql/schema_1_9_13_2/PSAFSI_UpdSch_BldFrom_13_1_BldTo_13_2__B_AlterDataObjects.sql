/*
  Alter database objects

  (c) 2024 Baader Computer, Roman Kunovsky

*/


CREATE SEQUENCE s_dpr_protocol_mass_modification_leaser
  INCREMENT BY 1
  START WITH 1000000
  NO MAXVALUE
  NO MINVALUE
  CACHE 20
;

CREATE SEQUENCE s_dpr_protocol_mass_modification_car_model
  INCREMENT BY 1
  START WITH 1000000
  NO MAXVALUE
  NO MINVALUE
  CACHE 20
;



CREATE TABLE dpr_protocol_vallidity_update_mass_modification
(
  protocol_mass_operation_id Integer NOT NULL,
  valid_until Timestamp(3),
  create_date Timestamp(3),
  create_user_id Integer,
  change_date Timestamp(3),
  change_user_id Integer
)
WITH (
  autovacuum_enabled=true)
;


CREATE UNIQUE INDEX uidx_dpr_protocol_validity_update_mass_modification_1 ON dpr_protocol_vallidity_update_mass_modification (protocol_mass_operation_id)
;


ALTER TABLE dpr_protocol_vallidity_update_mass_modification ADD CONSTRAINT pk_dpr_protocol_vallidity_update_mass_modification PRIMARY KEY (protocol_mass_operation_id)
;


CREATE TRIGGER ti_dpr_protocol_vallidity_update_mass_modification
  BEFORE INSERT
  ON dpr_protocol_vallidity_update_mass_modification
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_insert()
;


CREATE TRIGGER tu_dpr_protocol_vallidity_update_mass_modification
  BEFORE UPDATE
  ON dpr_protocol_vallidity_update_mass_modification
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_update()
;




CREATE TABLE dpr_protocol_add_leaser_mass_modification
(
  protocol_mass_operation_id Integer NOT NULL,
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


CREATE UNIQUE INDEX uidx_dpr_protocol_add_leaser_mass_modification_1 ON dpr_protocol_add_leaser_mass_modification (protocol_mass_operation_id)
;


ALTER TABLE dpr_protocol_add_leaser_mass_modification ADD CONSTRAINT pk_dpr_protocol_add_leaser_mass_modification PRIMARY KEY (protocol_mass_operation_id)
;


CREATE TRIGGER ti_dpr_protocol_add_leaser_mass_modification
  BEFORE INSERT
  ON dpr_protocol_add_leaser_mass_modification
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_insert()
;


CREATE TRIGGER tu_dpr_protocol_add_leaser_mass_modification
  BEFORE UPDATE
  ON dpr_protocol_add_leaser_mass_modification
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_update()
;




CREATE TABLE dpr_protocol_mass_modification_leaser
(
  protocol_mass_modification_leaser_id Integer NOT NULL,
  protocol_mass_operation_id Integer NOT NULL,
  leaser_customer_id Integer NOT NULL,
  create_date Timestamp(3),
  create_user_id Integer,
  change_date Timestamp(3),
  change_user_id Integer
)
WITH (
  autovacuum_enabled=true)
;


CREATE INDEX idx_dpr_protocol_mass_modification_leaser_1 ON dpr_protocol_mass_modification_leaser (protocol_mass_operation_id)
;


CREATE INDEX idx_dpr_protocol_mass_modification_leaser_2 ON dpr_protocol_mass_modification_leaser (leaser_customer_id)
;


ALTER TABLE dpr_protocol_mass_modification_leaser ADD CONSTRAINT pk_dpr_protocol_mass_modification_leaser PRIMARY KEY (protocol_mass_modification_leaser_id)
;


ALTER TABLE dpr_protocol_mass_modification_leaser ADD CONSTRAINT ak_dpr_protocol_mass_modification_leaser_1 UNIQUE (protocol_mass_operation_id,leaser_customer_id)
;


CREATE TRIGGER ti_dpr_protocol_mass_modification_leaser
  BEFORE INSERT
  ON dpr_protocol_mass_modification_leaser
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_insert()
;


CREATE TRIGGER tu_dpr_protocol_mass_modification_leaser
  BEFORE UPDATE
  ON dpr_protocol_mass_modification_leaser
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_update()
;




CREATE TABLE dpr_protocol_update_mass_modification
(
  protocol_mass_operation_id Integer NOT NULL,
  valid_since Timestamp(3) NOT NULL,
  internal_comment Text,
  create_date Timestamp(3),
  create_user_id Integer,
  change_date Timestamp(3),
  change_user_id Integer
)
WITH (
  autovacuum_enabled=true)
;


CREATE UNIQUE INDEX uidx_dpr_protocol_update_mass_modification_1 ON dpr_protocol_update_mass_modification (protocol_mass_operation_id)
;


ALTER TABLE dpr_protocol_update_mass_modification ADD CONSTRAINT pk_dpr_protocol_update_mass_modification PRIMARY KEY (protocol_mass_operation_id)
;


CREATE TRIGGER ti_dpr_protocol_update_mass_modification
  BEFORE INSERT
  ON dpr_protocol_update_mass_modification
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_insert()
;


CREATE TRIGGER tu_dpr_protocol_update_mass_modification
  BEFORE UPDATE
  ON dpr_protocol_update_mass_modification
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_mass_modification_car_model
(
  protocol_mass_modification_car_model_id Integer NOT NULL,
  protocol_mass_operation_id Integer NOT NULL,
  car_model_id Integer NOT NULL,
  car_model_update_rule Character(1) NOT NULL
    CONSTRAINT protocol_mass_modification_car_model_update_rule_check CHECK (car_model_update_rule in ('R', 'C', 'B', 'T', 'N')),
  discount_basis_type Character(1)
    CONSTRAINT protocol_mass_modification_discount_basis_type_check CHECK (discount_basis_type in ('P', 'C', 'A')),
  discount Numeric(5,2),
  create_date Timestamp(3),
  create_user_id Integer,
  change_date Timestamp(3),
  change_user_id Integer,
  CONSTRAINT check_dpr_protocol_mass_modification_car_model_1 CHECK ((discount_basis_type is null and discount is null) or
(discount_basis_type = 'A' and discount is not null) or
(discount_basis_type <> 'A')),
  CONSTRAINT check_dpr_protocol_mass_modification_car_model_2 CHECK ((car_model_update_rule in ('T', 'N') and discount_basis_type is null) or
(discount_basis_type is not null))
)
WITH (
  autovacuum_enabled=true)
;


CREATE INDEX idx_dpr_protocol_mass_modification_car_model_1 ON dpr_protocol_mass_modification_car_model (protocol_mass_operation_id)
;


CREATE INDEX idx_dpr_protocol_mass_modification_car_model_2 ON dpr_protocol_mass_modification_car_model (car_model_id)
;


ALTER TABLE dpr_protocol_mass_modification_car_model ADD CONSTRAINT pk_dpr_protocol_mass_modification_car_model PRIMARY KEY (protocol_mass_modification_car_model_id)
;


ALTER TABLE dpr_protocol_mass_modification_car_model ADD CONSTRAINT ak_dpr_protocol_mass_modification_car_model_1 UNIQUE (protocol_mass_operation_id,car_model_id)
;


CREATE TRIGGER ti_dpr_protocol_mass_modification_car_model
  BEFORE INSERT
  ON dpr_protocol_mass_modification_car_model
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_insert()
;


CREATE TRIGGER tu_dpr_protocol_mass_modification_car_model
  BEFORE UPDATE
  ON dpr_protocol_mass_modification_car_model
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_update()
;



DROP VIEW v_scoring_group_car_model_for_grid
;
CREATE VIEW v_scoring_group_car_model_for_grid AS
  select 
    cm.car_model_id as car_model_id,
    sg.scoring_group_id as scoring_group_id,
    sgcr.scoring_group_change_request_id as scoring_group_change_request_id,
    cm.car_model_code as car_model_code,
    cm.car_model_name as car_model_name,   
    coalesce(crcmsi.sort_order, cmsi.sort_order) as car_model_sort_order,
    case
      when sgcr.scoring_group_change_request_id is null then 'A' /* Active */
      when crcmsi.car_model_set_item_id is null then 'O' /* Obsolete / Outdated */
      else 'A' /* Active */
    end as car_model_state
  
  from dpr_scoring_group sg
       left outer join dpr_scoring_group_change_request sgcr on (sgcr.scoring_group_id = sg.scoring_group_id and sgcr.state = 'P') 
       join lca_car_model_set_item cmsi on (cmsi.car_model_set_id = sg.car_model_set_id)
       join lca_car_model cm on (cm.car_model_id = cmsi.car_model_id)
       left outer join lca_car_model_set_item crcmsi on (crcmsi.car_model_set_id = sgcr.car_model_set_id and crcmsi.car_model_id = cm.car_model_id)
       
  union all
  
  select 
    cm.car_model_id as car_model_id,
    sg.scoring_group_id as scoring_group_id,
    sgcr.scoring_group_change_request_id as scoring_group_change_request_id,
    cm.car_model_code as car_model_code,
    cm.car_model_name as car_model_name,   
    cmsi.sort_order as car_model_sort_order,
    'N' as car_model_state /* New */
  
  from dpr_scoring_group sg
       join dpr_scoring_group_change_request sgcr on (sgcr.scoring_group_id = sg.scoring_group_id and sgcr.state = 'P') 
       join lca_car_model_set_item cmsi on (cmsi.car_model_set_id = sgcr.car_model_set_id)
       join lca_car_model cm on (cm.car_model_id = cmsi.car_model_id)
  where not exists (select 1 from lca_car_model_set_item sgcmsi where sgcmsi.car_model_set_id = sg.car_model_set_id and sgcmsi.car_model_id = cm.car_model_id)     
  
  
;


ALTER TABLE dpr_protocol_vallidity_update_mass_modification
  ADD CONSTRAINT rel_dpr_protocol_validity_update_mass_modification_1
    FOREIGN KEY (protocol_mass_operation_id)
    REFERENCES dpr_protocol_mass_operation (protocol_mass_operation_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_add_leaser_mass_modification
  ADD CONSTRAINT rel_dpr_protocol_add_leaser_mass_modification_1
    FOREIGN KEY (protocol_mass_operation_id)
    REFERENCES dpr_protocol_mass_operation (protocol_mass_operation_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_mass_modification_leaser
  ADD CONSTRAINT rel_dpr_protocol_mass_modification_leaser_1
    FOREIGN KEY (protocol_mass_operation_id)
    REFERENCES dpr_protocol_add_leaser_mass_modification (protocol_mass_operation_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_mass_modification_leaser
  ADD CONSTRAINT rel_dpr_protocol_mass_modification_leaser_2
    FOREIGN KEY (leaser_customer_id)
    REFERENCES dcu_customer (customer_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_update_mass_modification
  ADD CONSTRAINT rel_dpr_protocol_update_mass_modification_1
    FOREIGN KEY (protocol_mass_operation_id)
    REFERENCES dpr_protocol_mass_operation (protocol_mass_operation_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_mass_modification_car_model
  ADD CONSTRAINT rel_dpr_protocol_mass_modification_car_model_1
    FOREIGN KEY (protocol_mass_operation_id)
    REFERENCES dpr_protocol_update_mass_modification (protocol_mass_operation_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_mass_modification_car_model
  ADD CONSTRAINT rel_dpr_protocol_mass_modification_car_model_2
    FOREIGN KEY (car_model_id)
    REFERENCES lca_car_model (car_model_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

