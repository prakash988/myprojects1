/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_protocol_solicitation_car_model_for_grid;

alter table dpr_scoring_group_protocol_type drop column scoring_level_id;


ALTER TABLE dpr_scoring_group_protocol_type_promo_code DROP CONSTRAINT rel_dpr_scoring_group_protocol_type_promo_code_2;
ALTER TABLE dpr_scoring_group_protocol_type_promo_code DROP CONSTRAINT rel_dpr_scoring_group_protocol_type_promo_code_1;


DROP TRIGGER tu_dpr_scoring_kpi_point ON dpr_scoring_kpi_point;
DROP TRIGGER ti_dpr_scoring_kpi_point ON dpr_scoring_kpi_point;

DROP INDEX idx_dpr_scoring_kpi_point_1;
ALTER TABLE dpr_scoring_kpi_point DROP CONSTRAINT pk_dpr_scoring_kpi_point;

DROP TRIGGER tu_dpr_scoring_group_protocol_type_promo_code ON dpr_scoring_group_protocol_type_promo_code;
DROP TRIGGER ti_dpr_scoring_group_protocol_type_promo_code ON dpr_scoring_group_protocol_type_promo_code;

DROP INDEX idx_dpr_scoring_group_protocol_type_promo_code_2;
DROP INDEX idx_dpr_scoring_group_protocol_type_promo_code_1;

ALTER TABLE dpr_scoring_group_protocol_type_promo_code DROP CONSTRAINT ak_scoring_group_protocol_type_promo_code_1;
ALTER TABLE dpr_scoring_group_protocol_type_promo_code DROP CONSTRAINT pk_dpr_scoring_group_protocol_type_promo_code;

DROP TABLE dpr_scoring_group_protocol_type_promo_code;


ALTER SEQUENCE s_dpr_scoring_kpi_point RENAME TO s_dpr_scoring_kpi_value;
DROP SEQUENCE s_dpr_scoring_group_protocol_type_promo_code;

CREATE SEQUENCE s_dpr_protocol_solicitation_scoring_kpi_value
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


ALTER TABLE dpr_protocol_solicitation ADD is_forced_manual_solicitation Boolean;
ALTER TABLE dpr_protocol_solicitation ADD scoring_level Integer;

begin transaction;

update dpr_protocol_solicitation 
set is_forced_manual_solicitation = true;

commit;

ALTER TABLE dpr_protocol_solicitation ALTER COLUMN is_forced_manual_solicitation SET NOT NULL;

ALTER TABLE dpr_protocol_solicitation DROP CONSTRAINT check_dpr_protocol_solicitation_1;
ALTER TABLE dpr_protocol_solicitation ADD CONSTRAINT check_dpr_protocol_solicitation_1 CHECK ((protocol_solicitation_type = 'P' and protocol_base_condition_id is not null and scoring_group_id is null and is_forced_manual_solicitation = true and scoring_level is null) or
(protocol_solicitation_type = 'S' and scoring_group_id is not null));

ALTER TABLE dpr_protocol_solicitation DROP CONSTRAINT rel_dpr_protocol_solicitation_2;
ALTER TABLE dpr_protocol_solicitation DROP CONSTRAINT rel_dpr_protocol_solicitation_6;

DROP INDEX idx_dpr_protocol_solicitation_2;
DROP INDEX idx_dpr_protocol_solicitation_6;

CREATE INDEX idx_dpr_protocol_solicitation_2 ON dpr_protocol_solicitation (scoring_group_id);



ALTER TABLE dpr_protocol_solicitation_trn ADD protocol_type_id Integer;
ALTER TABLE dpr_protocol_solicitation_trn ADD car_pool_type Character(1) 
        CONSTRAINT protocol_solicitation_car_pool_type_check CHECK (car_pool_type in ('D', 'S', 'E'));
ALTER TABLE dpr_protocol_solicitation_trn ADD is_car_model_data_committed Boolean;

begin transaction;

update dpr_protocol_solicitation_trn
set car_pool_type = 'D', is_car_model_data_committed = true;

commit;

ALTER TABLE dpr_protocol_solicitation_trn ALTER COLUMN car_pool_type SET NOT NULL;
ALTER TABLE dpr_protocol_solicitation_trn ALTER COLUMN is_car_model_data_committed SET NOT NULL;

CREATE INDEX idx_dpr_protocol_solicitation_trn_4 ON dpr_protocol_solicitation_trn (protocol_type_id);


ALTER TABLE dpr_protocol_solicitation_car_model ADD car_model_id Integer;
ALTER TABLE dpr_protocol_solicitation_car_model ALTER COLUMN protocol_base_condition_car_model_id DROP NOT NULL;
ALTER TABLE dpr_protocol_solicitation_car_model ADD is_other_car_models Boolean;

begin transaction;

update dpr_protocol_solicitation_car_model
set is_other_car_models = false;

commit;

ALTER TABLE dpr_protocol_solicitation_car_model ADD CONSTRAINT check_dpr_protocol_solicitation_car_model_1 CHECK ((car_model_id is not null and protocol_base_condition_car_model_id is null and protocol_car_model_id is null and is_other_car_models = false) or
(car_model_id is null and protocol_base_condition_car_model_id is not null and is_other_car_models = false) or
(car_model_id is null and protocol_base_condition_car_model_id is null and protocol_car_model_id is null and is_other_car_models = true and 
  current_car_count is null and current_discount is null and requested_discount is null and car_model_comment is null));

CREATE INDEX idx_dpr_protocol_solicitation_car_model_4 ON dpr_protocol_solicitation_car_model (car_model_id);



ALTER TABLE dpr_protocol_solicitation_car_pool ADD car_brand_name Character varying(50);

ALTER TABLE dpr_protocol_solicitation_car_pool DROP CONSTRAINT check_dcu_customer_car_pool_1;

ALTER TABLE dpr_protocol_solicitation_car_pool ADD CONSTRAINT check_dcu_customer_car_pool_1 CHECK ((is_total = true and is_other_car_brands = false and car_brand_id is null and car_brand_name is null) or
(is_total = false and is_other_car_brands = true and car_brand_id is null and car_brand_name is null) or
(is_total = false and is_other_car_brands = false and car_brand_id is not null and car_brand_name is null) or
(is_total = false and is_other_car_brands = false and car_brand_id is null and car_brand_name is not null)
 );


ALTER TABLE dpr_scoring_kpi_point RENAME TO dpr_scoring_kpi_value;

ALTER TABLE dpr_scoring_kpi_value RENAME COLUMN scoring_kpi_point_id TO scoring_kpi_value_id;

CREATE INDEX idx_dpr_scoring_kpi_value_1 ON dpr_scoring_kpi_value (scoring_kpi_version_id);
ALTER TABLE dpr_scoring_kpi_value ADD CONSTRAINT pk_dpr_scoring_kpi_value PRIMARY KEY (scoring_kpi_value_id);

CREATE TRIGGER ti_dpr_scoring_kpi_value
  BEFORE INSERT
  ON dpr_scoring_kpi_value
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_scoring_kpi_value
  BEFORE UPDATE
  ON dpr_scoring_kpi_value
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_solicitation_scoring_kpi_value(
 protocol_solicitation_scoring_kpi_value_id Integer NOT NULL,
 protocol_solicitation_id Integer NOT NULL,
 scoring_kpi_value_id Integer NOT NULL,
 volume Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_solicitation_scoring_kpi_value_1 ON dpr_protocol_solicitation_scoring_kpi_value (protocol_solicitation_id)
;

CREATE INDEX idx_dpr_protocol_solicitation_scoring_kpi_value_2 ON dpr_protocol_solicitation_scoring_kpi_value (scoring_kpi_value_id)
;

ALTER TABLE dpr_protocol_solicitation_scoring_kpi_value ADD CONSTRAINT pk_dpr_protocol_solicitation_scoring_kpi_value PRIMARY KEY (protocol_solicitation_scoring_kpi_value_id)
;

ALTER TABLE dpr_protocol_solicitation_scoring_kpi_value ADD CONSTRAINT ak_dpr_protocol_solicitation_scoring_kpi_value_1 UNIQUE (protocol_solicitation_id,scoring_kpi_value_id)
;

CREATE TRIGGER ti_dpr_protocol_solicitation_scoring_kpi_value
  BEFORE INSERT
  ON dpr_protocol_solicitation_scoring_kpi_value
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_solicitation_scoring_kpi_value
  BEFORE UPDATE
  ON dpr_protocol_solicitation_scoring_kpi_value
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


CREATE VIEW v_protocol_solicitation_car_model_for_grid
 AS

select
  pbccm.protocol_base_condition_car_model_id as protocol_base_condition_car_model_id,
  pscm.protocol_solicitation_car_model_id as protocol_solicitation_car_model_id,
  ps.protocol_solicitation_id as protocol_solicitation_id, 
  cm.car_model_id as car_model_id,   
  cm.car_model_code as car_model_code, 
  cm.car_model_name as car_model_name,
  pscm.current_car_count as current_car_count,  
  pscm.current_discount as current_discount,    
  pscm.requested_car_count as requested_car_count, 
  pscm.requested_discount as requested_discount,
  pscm.car_model_comment as car_model_comment,
  pscm.change_date as change_date

from dpr_protocol_solicitation ps
     left outer join dpr_scoring_group sg on (sg.scoring_group_id = ps.scoring_group_id)
     left outer join lca_car_model_set_item cmsi on (cmsi.car_model_set_id = sg.car_model_set_id)
     left outer join dpr_protocol_base_condition_car_model pbccm on (pbccm.protocol_base_condition_id = ps.protocol_base_condition_id and (pbccm.protocol_id is null or pbccm.protocol_id = ps.protocol_id))
     join lca_car_model cm on (cm.car_model_id = coalesce(pbccm.car_model_id, cmsi.car_model_id))     
	 left outer join dpr_protocol_solicitation_car_model pscm on (pscm.protocol_solicitation_id = ps.protocol_solicitation_id and (pscm.protocol_base_condition_car_model_id = pbccm.protocol_base_condition_car_model_id or pscm.car_model_id = cm.car_model_id))

;


ALTER TABLE dpr_scoring_kpi_value ADD CONSTRAINT rel_dpr_scoring_kpi_value_1 FOREIGN KEY (scoring_kpi_version_id) REFERENCES dpr_scoring_kpi_version (scoring_kpi_version_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_solicitation ADD CONSTRAINT rel_dpr_protocol_solicitation_2 FOREIGN KEY (scoring_group_id) REFERENCES dpr_scoring_group (scoring_group_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_solicitation_car_model ADD CONSTRAINT rel_dpr_protocol_solicitation_car_model_4 FOREIGN KEY (car_model_id) REFERENCES lca_car_model (car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_solicitation_trn ADD CONSTRAINT rel_dpr_protocol_solicitation_trn_4 FOREIGN KEY (protocol_type_id) REFERENCES dpr_protocol_type (protocol_type_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_solicitation_scoring_kpi_value ADD CONSTRAINT rel_dpr_protocol_solicitation_scoring_kpi_value_1 FOREIGN KEY (protocol_solicitation_id) REFERENCES dpr_protocol_solicitation (protocol_solicitation_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_solicitation_scoring_kpi_value ADD CONSTRAINT rel_dpr_protocol_solicitation_scoring_kpi_value_2 FOREIGN KEY (scoring_kpi_value_id) REFERENCES dpr_scoring_kpi_value (scoring_kpi_value_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
