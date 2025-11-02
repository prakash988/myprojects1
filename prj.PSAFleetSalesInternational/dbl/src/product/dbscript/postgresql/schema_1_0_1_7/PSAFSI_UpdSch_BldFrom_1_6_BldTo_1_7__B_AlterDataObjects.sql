/*
  Alter database objects

  (c) 2020 Baader Computer, Roman Kunovsky

*/

ALTER TABLE lcu_contract_type_workflow DROP CONSTRAINT rel_lcu_contract_type_workflow_2;
ALTER TABLE lcu_contract_type_workflow DROP CONSTRAINT rel_lcu_contract_type_workflow_1;
DROP TRIGGER tu_lcu_contract_type_workflow ON lcu_contract_type_workflow;
DROP TRIGGER ti_lcu_contract_type_workflow ON lcu_contract_type_workflow;
DROP INDEX idx_lcu_contract_type_workflow_2;
DROP INDEX idx_lcu_contract_type_workflow_1;
ALTER TABLE lcu_contract_type_workflow DROP CONSTRAINT ak_lcu_contract_type_workflow_1;
ALTER TABLE lcu_contract_type_workflow DROP CONSTRAINT pk_lcu_contract_type_workflow;
DROP TABLE lcu_contract_type_workflow;



DROP VIEW v_contract_condition_for_grid;
DROP VIEW v_contract_for_grid;
DROP VIEW v_car_bonus_application_for_grid;
DROP VIEW v_promo_code_group_for_grid;


DROP SEQUENCE s_lcu_contract_type_workflow;
DROP SEQUENCE s_esy_sso_user;

ALTER SEQUENCE s_lcu_contract_type_report RENAME TO s_dpr_protocol_type_report;
ALTER SEQUENCE s_lcu_contract_condition_special_bonus RENAME TO s_dpr_protocol_base_condition_special_bonus;
ALTER SEQUENCE s_lcu_contract_condition_volume_bonus RENAME TO s_dpr_protocol_base_condition_volume_bonus;
ALTER SEQUENCE s_lcu_contract_type_user_role RENAME TO s_dpr_protocol_type_user_role;
ALTER SEQUENCE s_lcu_contract_condition_car_model_bonus RENAME TO s_dpr_protocol_base_condition_car_model_bonus;
ALTER SEQUENCE s_lcu_contract_condition_car_model RENAME TO s_dpr_protocol_base_condition_car_model;
ALTER SEQUENCE s_lcu_contract_condition RENAME TO s_dpr_protocol_base_condition;
ALTER SEQUENCE s_lcu_contract_type RENAME TO s_dpr_protocol_type;

CREATE SEQUENCE s_dpr_protocol_base_condition_promo_code
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


DROP INDEX idx_dsy_user_sales_area_2;
CREATE UNIQUE INDEX uidx_dsy_user_sales_area_2 ON dsy_user_sales_area (sales_area_id);

DROP INDEX idx_dsy_user_kam_district_2;
CREATE UNIQUE INDEX uidx_dsy_user_kam_district_2 ON dsy_user_kam_district (kam_district_id);


ALTER TABLE dcu_contract_history DROP CONSTRAINT rel_dcu_contract_history_2;
DROP INDEX idx_dcu_contract_history_2;
ALTER TABLE dcu_contract_history RENAME COLUMN contract_type_id TO protocol_type_id;
CREATE INDEX idx_dcu_contract_history_2 ON dcu_contract_history (protocol_type_id);


ALTER TABLE dcu_contract_period DROP CONSTRAINT rel_dcu_contract_period_2;
DROP INDEX idx_dcu_contract_period_2;
ALTER TABLE dcu_contract_period RENAME COLUMN contract_condition_id TO protocol_base_condition_id;
CREATE INDEX idx_dcu_contract_period_2 ON dcu_contract_period (protocol_base_condition_id);


ALTER TABLE dcu_contract_car_model_bonus DROP CONSTRAINT rel_dcu_contract_car_model_bonus_2;
DROP INDEX idx_dcu_contract_car_model_bonus_2;
ALTER TABLE dcu_contract_car_model_bonus RENAME COLUMN contract_condition_car_model_id TO protocol_base_condition_car_model_id;
CREATE INDEX idx_dcu_contract_car_model_bonus_2 ON dcu_contract_car_model_bonus (protocol_base_condition_car_model_id);

ALTER TABLE dca_car_bonus_application_special_bonus DROP CONSTRAINT rel_dca_car_bonus_application_special_bonus_2;
DROP INDEX idx_dca_car_bonus_application_special_bonus_2;
ALTER TABLE dca_car_bonus_application_special_bonus RENAME COLUMN contract_condition_special_bonus_id TO protocol_base_condition_special_bonus_id;
CREATE INDEX idx_dca_car_bonus_application_special_bonus_2 ON dca_car_bonus_application_special_bonus (protocol_base_condition_special_bonus_id);

ALTER TABLE dcu_contract_special_bonus DROP CONSTRAINT ak_dcu_contract_special_bonus_1;
ALTER TABLE dcu_contract_special_bonus DROP CONSTRAINT rel_dcu_contract_special_bonus_2;
DROP INDEX idx_dcu_contract_special_bonus_2;
ALTER TABLE dcu_contract_special_bonus RENAME COLUMN contract_condition_special_bonus_id TO protocol_base_condition_special_bonus_id;
CREATE INDEX idx_dcu_contract_special_bonus_2 ON dcu_contract_special_bonus (protocol_base_condition_special_bonus_id);
ALTER TABLE dcu_contract_special_bonus ADD CONSTRAINT ak_dcu_contract_special_bonus_1 UNIQUE (contract_period_id,protocol_base_condition_special_bonus_id);


ALTER TABLE dpr_promo_code_group ADD active Boolean;

begin transaction;

update dpr_promo_code_group
set active = true;

commit;

ALTER TABLE dpr_promo_code_group ALTER COLUMN active SET NOT NULL;

ALTER TABLE lcu_contract_condition DROP CONSTRAINT rel_lcu_contract_condition_3;
ALTER TABLE lcu_contract_condition DROP CONSTRAINT rel_lcu_contract_condition_2;
ALTER TABLE lcu_contract_condition DROP CONSTRAINT rel_lcu_contract_condition_1;

ALTER TABLE lcu_contract_condition_car_model DROP CONSTRAINT rel_lcu_contract_condition_car_model_3;
ALTER TABLE lcu_contract_condition_car_model DROP CONSTRAINT rel_lcu_contract_condition_car_model_2;
ALTER TABLE lcu_contract_condition_car_model DROP CONSTRAINT rel_lcu_contract_condition_car_model_1;

ALTER TABLE lcu_contract_condition_car_model_bonus DROP CONSTRAINT rel_lcu_contract_condition_car_model_bonus_1;

ALTER TABLE lcu_contract_type_user_role DROP CONSTRAINT rel_lcu_contract_type_user_role_2;
ALTER TABLE lcu_contract_type_user_role DROP CONSTRAINT rel_lcu_contract_type_user_role_1;

ALTER TABLE lcu_contract_condition_volume_bonus DROP CONSTRAINT rel_lcu_contract_condition_volume_bonus_1;

ALTER TABLE lcu_contract_condition_special_bonus DROP CONSTRAINT rel_lcu_contract_condition_special_bonus_1;

ALTER TABLE lcu_contract_type_report DROP CONSTRAINT rel_lcu_contract_type_report_1;

ALTER TABLE lcu_contract_type DROP CONSTRAINT rel_lcu_contract_type_1;

DROP TRIGGER tu_lcu_contract_type ON lcu_contract_type;
DROP TRIGGER ti_lcu_contract_type ON lcu_contract_type;

DROP INDEX idx_lcu_contract_type_1;

ALTER TABLE lcu_contract_type DROP CONSTRAINT ak_lcu_contract_type_1;
ALTER TABLE lcu_contract_type DROP CONSTRAINT pk_lcu_contract_type;

ALTER TABLE lcu_contract_type RENAME TO dpr_protocol_type;

ALTER TABLE dpr_protocol_type RENAME COLUMN contract_type_id TO protocol_type_id;
ALTER TABLE dpr_protocol_type RENAME COLUMN contract_type_code TO protocol_type_code;
ALTER TABLE dpr_protocol_type RENAME COLUMN contract_type_name TO protocol_type_name;
ALTER TABLE dpr_protocol_type RENAME COLUMN contract_usage_type TO protocol_usage_type;
ALTER TABLE dpr_protocol_type RENAME COLUMN is_car_count_required_per_default TO is_car_count_required;

ALTER TABLE dpr_protocol_type DROP CONSTRAINT contract_bonus_type_check;
ALTER TABLE dpr_protocol_type RENAME COLUMN contract_bonus_type TO protocol_bonus_type;
ALTER TABLE dpr_protocol_type ADD CONSTRAINT protocol_bonus_type_check CHECK (protocol_bonus_type in ('D', 'C'));

ALTER TABLE dpr_protocol_type ADD protocol_level Character(1) 
        CONSTRAINT protocol_level_check CHECK (protocol_level in ('N', 'L', 'D'));
		
ALTER TABLE dpr_protocol_type ADD protocol_sales_type Character(1) 
        CONSTRAINT protocol_sales_type_check CHECK (protocol_sales_type in ('D', 'I', 'C'));
		
ALTER TABLE dpr_protocol_type ADD car_model_set_type Character(1) 
        CONSTRAINT protocol_car_model_set_type_check CHECK (car_model_set_type in ('S', 'C'));
		
ALTER TABLE dpr_protocol_type ADD protocol_creation_strategy Character(1) 
        CONSTRAINT protocol_creation_strategy_check CHECK (protocol_creation_strategy in ('A', 'R'));
		
ALTER TABLE dpr_protocol_type ADD is_imported_car_model_supported Boolean;
ALTER TABLE dpr_protocol_type ADD is_custom_car_model_supported Boolean;

ALTER TABLE dpr_protocol_type ADD created_by Integer; 
ALTER TABLE dpr_protocol_type ADD created_at Timestamp(3);
ALTER TABLE dpr_protocol_type ADD changed_by Integer;
ALTER TABLE dpr_protocol_type ADD changed_at Timestamp(3);

begin transaction;

update dpr_protocol_type
set created_by = coalesce(create_user_id, 1),
    created_at = create_date,
	changed_by = coalesce(change_user_id, 1),
    changed_at = change_date,
	protocol_level = (case when for_non_mandant_customer = true then 'L' else 'N' end),
	protocol_sales_type = (case when for_non_mandant_customer = true then 'I' else 'D' end),
	car_model_set_type = (case when is_not_used_car_models_allowed_per_default = true then 'S' else 'C' end),
	protocol_creation_strategy = (case when is_not_used_car_models_allowed_per_default = true then 'A' else 'R' end),
	is_imported_car_model_supported = not is_not_used_car_models_allowed_per_default,
	is_custom_car_model_supported = not is_not_used_car_models_allowed_per_default;

commit;

ALTER TABLE dpr_protocol_type ALTER COLUMN protocol_level SET NOT NULL; 
ALTER TABLE dpr_protocol_type ALTER COLUMN protocol_sales_type SET NOT NULL; 
ALTER TABLE dpr_protocol_type ALTER COLUMN car_model_set_type SET NOT NULL; 
ALTER TABLE dpr_protocol_type ALTER COLUMN protocol_creation_strategy SET NOT NULL; 
ALTER TABLE dpr_protocol_type ALTER COLUMN is_imported_car_model_supported SET NOT NULL; 
ALTER TABLE dpr_protocol_type ALTER COLUMN is_custom_car_model_supported SET NOT NULL; 
ALTER TABLE dpr_protocol_type ALTER COLUMN created_by SET NOT NULL; 
ALTER TABLE dpr_protocol_type ALTER COLUMN created_at SET NOT NULL; 
ALTER TABLE dpr_protocol_type ALTER COLUMN changed_by SET NOT NULL; 
ALTER TABLE dpr_protocol_type ALTER COLUMN changed_at SET NOT NULL; 

ALTER TABLE dpr_protocol_type ADD CONSTRAINT check_dpr_protocol_type_1 CHECK ((car_model_set_type = 'S' and is_imported_car_model_supported = false and is_custom_car_model_supported = false) or
(car_model_set_type = 'C' and protocol_creation_strategy = 'R' and (is_imported_car_model_supported = true or is_custom_car_model_supported = true)));

ALTER TABLE dpr_protocol_type ADD CONSTRAINT check_dpr_protocol_type_2 CHECK ((protocol_level = 'N') or
((protocol_level = 'L') and (protocol_sales_type = 'I')) or
((protocol_level = 'D') and (protocol_sales_type = 'C')));


CREATE INDEX idx_dpr_protocol_type_1 ON dpr_protocol_type (market_mandant_id);
CREATE INDEX idx_dpr_protocol_type_2 ON dpr_protocol_type (created_by);
CREATE INDEX idx_dpr_protocol_type_3 ON dpr_protocol_type (changed_by);

ALTER TABLE dpr_protocol_type ADD CONSTRAINT pk_dpr_protocol_type PRIMARY KEY (protocol_type_id);
ALTER TABLE dpr_protocol_type ADD CONSTRAINT ak_dpr_protocol_type_1 UNIQUE (market_mandant_id,protocol_type_code);
ALTER TABLE dpr_protocol_type ADD CONSTRAINT ak_dpr_protocol_type_2 UNIQUE (market_mandant_id,protocol_type_name);

CREATE TRIGGER ti_dpr_protocol_type
  BEFORE INSERT
  ON dpr_protocol_type
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_type
  BEFORE UPDATE
  ON dpr_protocol_type
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


DROP TRIGGER tu_lcu_contract_condition ON lcu_contract_condition;
DROP TRIGGER ti_lcu_contract_condition ON lcu_contract_condition;
DROP INDEX idx_lcu_contract_condition_3;
DROP INDEX idx_lcu_contract_condition_2;
DROP INDEX idx_lcu_contract_condition_1;
ALTER TABLE lcu_contract_condition DROP CONSTRAINT ak_lcu_contract_condition_2;
ALTER TABLE lcu_contract_condition DROP CONSTRAINT ak_lcu_contract_condition_1;
ALTER TABLE lcu_contract_condition DROP CONSTRAINT pk_lcu_contract_condition;

ALTER TABLE lcu_contract_condition RENAME TO dpr_protocol_base_condition;

ALTER TABLE dpr_protocol_base_condition RENAME COLUMN contract_condition_id TO protocol_base_condition_id;
ALTER TABLE dpr_protocol_base_condition RENAME COLUMN contract_type_id TO protocol_type_id;
ALTER TABLE dpr_protocol_base_condition ADD is_buyback Boolean;
ALTER TABLE dpr_protocol_base_condition ADD created_by Integer; 
ALTER TABLE dpr_protocol_base_condition ADD created_at Timestamp(3);
ALTER TABLE dpr_protocol_base_condition ADD changed_by Integer;
ALTER TABLE dpr_protocol_base_condition ADD changed_at Timestamp(3);

begin transaction;

update dpr_protocol_base_condition
set created_by = coalesce(create_user_id, 1),
    created_at = create_date,
	changed_by = coalesce(change_user_id, 1),
    changed_at = change_date,
	is_buyback = false;

commit;

ALTER TABLE dpr_protocol_base_condition ALTER COLUMN is_buyback SET NOT NULL;
ALTER TABLE dpr_protocol_base_condition ALTER COLUMN created_by SET NOT NULL; 
ALTER TABLE dpr_protocol_base_condition ALTER COLUMN created_at SET NOT NULL; 
ALTER TABLE dpr_protocol_base_condition ALTER COLUMN changed_by SET NOT NULL; 
ALTER TABLE dpr_protocol_base_condition ALTER COLUMN changed_at SET NOT NULL;


CREATE INDEX idx_dpr_protocol_base_condition_1 ON dpr_protocol_base_condition (protocol_type_id);
CREATE INDEX idx_dpr_protocol_base_condition_2 ON dpr_protocol_base_condition (car_model_set_id);
CREATE INDEX idx_dpr_protocol_base_condition_3 ON dpr_protocol_base_condition (document_id);
CREATE INDEX idx_dpr_protocol_base_condition_4 ON dpr_protocol_base_condition (created_by);
CREATE INDEX idx_dpr_protocol_base_condition_5 ON dpr_protocol_base_condition (changed_by);

ALTER TABLE dpr_protocol_base_condition ADD CONSTRAINT pk_dpr_protocol_base_condition PRIMARY KEY (protocol_base_condition_id);
ALTER TABLE dpr_protocol_base_condition ADD CONSTRAINT ak_dpr_protocol_base_condition_1 UNIQUE (protocol_type_id,valid_since);
ALTER TABLE dpr_protocol_base_condition ADD CONSTRAINT ak_dpr_protocol_base_condition_2 UNIQUE (protocol_type_id,valid_until);

CREATE TRIGGER ti_dpr_protocol_base_condition
  BEFORE INSERT
  ON dpr_protocol_base_condition
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_base_condition
  BEFORE UPDATE
  ON dpr_protocol_base_condition
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


DROP TRIGGER tu_lcu_contract_condition_car_model ON lcu_contract_condition_car_model;
DROP TRIGGER ti_lcu_contract_condition_car_model ON lcu_contract_condition_car_model;
DROP INDEX uidx_lcu_contract_condition_car_model_2;
DROP INDEX uidx_lcu_contract_condition_car_model_1;
DROP INDEX idx_lcu_contract_condition_car_model_3;
DROP INDEX idx_lcu_contract_condition_car_model_2;
DROP INDEX idx_lcu_contract_condition_car_model_1;
ALTER TABLE lcu_contract_condition_car_model DROP CONSTRAINT ak_lcu_contract_condition_car_model_1;
ALTER TABLE lcu_contract_condition_car_model DROP CONSTRAINT pk_lcu_contract_condition_car_model;

ALTER TABLE lcu_contract_condition_car_model RENAME TO dpr_protocol_base_condition_car_model;

ALTER TABLE dpr_protocol_base_condition_car_model RENAME COLUMN contract_condition_car_model_id TO protocol_base_condition_car_model_id;
ALTER TABLE dpr_protocol_base_condition_car_model RENAME COLUMN contract_condition_id TO protocol_base_condition_id;

CREATE INDEX idx_dpr_protocol_base_condition_car_model_1 ON dpr_protocol_base_condition_car_model (protocol_base_condition_id);
CREATE INDEX idx_dpr_protocol_base_condition_car_model_2 ON dpr_protocol_base_condition_car_model (car_model_id);
CREATE INDEX idx_dpr_protocol_base_condition_car_model_3 ON dpr_protocol_base_condition_car_model (contract_period_id);

CREATE UNIQUE INDEX uidx_dpr_protocol_base_condition_car_model_1 ON dpr_protocol_base_condition_car_model (protocol_base_condition_id,car_model_id)
WHERE contract_period_id is null;

CREATE UNIQUE INDEX uidx_dpr_protocol_base_condition_car_model_2 ON dpr_protocol_base_condition_car_model (protocol_base_condition_id,car_model_id,contract_period_id)
WHERE contract_period_id is not null;

ALTER TABLE dpr_protocol_base_condition_car_model ADD CONSTRAINT pk_dpr_protocol_base_condition_car_model PRIMARY KEY (protocol_base_condition_car_model_id);
ALTER TABLE dpr_protocol_base_condition_car_model ADD CONSTRAINT ak_dpr_protocol_base_condition_car_model_1 UNIQUE (protocol_base_condition_id,sort_order);

CREATE TRIGGER ti_dpr_protocol_base_condition_car_model
  BEFORE INSERT
  ON dpr_protocol_base_condition_car_model
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_base_condition_car_model
  BEFORE UPDATE
  ON dpr_protocol_base_condition_car_model
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


DROP TRIGGER tu_lcu_contract_condition_car_model_bonus ON lcu_contract_condition_car_model_bonus;
DROP TRIGGER ti_lcu_contract_condition_car_model_bonus ON lcu_contract_condition_car_model_bonus;
ALTER TABLE ONLY lcu_contract_condition_car_model_bonus DROP CONSTRAINT check_lcu_contract_condition_car_model_bonus_1;
DROP INDEX idx_lcu_contract_condition_car_model_bonus_1;
ALTER TABLE lcu_contract_condition_car_model_bonus DROP CONSTRAINT ak_lcu_contract_condition_car_model_bonus_2;
ALTER TABLE lcu_contract_condition_car_model_bonus DROP CONSTRAINT ak_lcu_contract_condition_car_model_bonus_1;
ALTER TABLE lcu_contract_condition_car_model_bonus DROP CONSTRAINT pk_lcu_contract_condition_car_model_bonus;

ALTER TABLE lcu_contract_condition_car_model_bonus RENAME TO dpr_protocol_base_condition_car_model_bonus;

ALTER TABLE dpr_protocol_base_condition_car_model_bonus RENAME COLUMN contract_condition_car_model_bonus_id TO protocol_base_condition_car_model_bonus_id;
ALTER TABLE dpr_protocol_base_condition_car_model_bonus RENAME COLUMN contract_condition_car_model_id TO protocol_base_condition_car_model_id;

ALTER TABLE dpr_protocol_base_condition_car_model_bonus ADD
  CONSTRAINT check_dpr_protocol_base_condition_car_model_bonus_1 CHECK ((dependent_value_to >= dependent_value_from) );

CREATE INDEX idx_dpr_protocol_base_condition_car_model_bonus_1 ON dpr_protocol_base_condition_car_model_bonus (protocol_base_condition_car_model_id);
ALTER TABLE dpr_protocol_base_condition_car_model_bonus ADD CONSTRAINT pk_dpr_protocol_base_condition_car_model_bonus PRIMARY KEY (protocol_base_condition_car_model_bonus_id);
ALTER TABLE dpr_protocol_base_condition_car_model_bonus ADD CONSTRAINT ak_dpr_protocol_base_condition_car_model_bonus_1 UNIQUE (protocol_base_condition_car_model_id,dependent_value_from);
ALTER TABLE dpr_protocol_base_condition_car_model_bonus ADD CONSTRAINT ak_dpr_protocol_base_condition_car_model_bonus_2 UNIQUE (protocol_base_condition_car_model_id,dependent_value_to);

CREATE TRIGGER ti_dpr_protocol_base_condition_car_model_bonus
  BEFORE INSERT
  ON dpr_protocol_base_condition_car_model_bonus
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_base_condition_car_model_bonus
  BEFORE UPDATE
  ON dpr_protocol_base_condition_car_model_bonus
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


DROP TRIGGER tu_lcu_contract_type_user_role ON lcu_contract_type_user_role;
DROP TRIGGER ti_lcu_contract_type_user_role ON lcu_contract_type_user_role;
DROP INDEX idx_lcu_contract_type_user_role_2;
DROP INDEX idx_lcu_contract_type_user_role_1;
ALTER TABLE lcu_contract_type_user_role DROP CONSTRAINT ak_lcu_contract_type_user_role_1;
ALTER TABLE lcu_contract_type_user_role DROP CONSTRAINT pk_lcu_contract_type_user_role;

ALTER TABLE lcu_contract_type_user_role RENAME TO dpr_protocol_type_user_role;

ALTER TABLE dpr_protocol_type_user_role RENAME COLUMN contract_type_user_role_id TO protocol_type_user_role_id;
ALTER TABLE dpr_protocol_type_user_role RENAME COLUMN contract_type_id TO protocol_type_id;

CREATE INDEX idx_dpr_protocol_type_user_role_1 ON dpr_protocol_type_user_role (protocol_type_id);
CREATE INDEX idx_dpr_protocol_type_user_role_2 ON dpr_protocol_type_user_role (user_role_def_id);
ALTER TABLE dpr_protocol_type_user_role ADD CONSTRAINT pk_dpr_protocol_type_user_role PRIMARY KEY (protocol_type_user_role_id);
ALTER TABLE dpr_protocol_type_user_role ADD CONSTRAINT ak_dpr_protocol_type_user_role_1 UNIQUE (protocol_type_id,user_role_def_id);

CREATE TRIGGER ti_dpr_protocol_type_user_role
  BEFORE INSERT
  ON dpr_protocol_type_user_role
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_type_user_role
  BEFORE UPDATE
  ON dpr_protocol_type_user_role
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



DROP TRIGGER tu_lcu_contract_condition_volume_bonus ON lcu_contract_condition_volume_bonus;
DROP TRIGGER ti_lcu_contract_condition_volume_bonus ON lcu_contract_condition_volume_bonus;
ALTER TABLE ONLY lcu_contract_condition_volume_bonus DROP CONSTRAINT check_lcu_contract_condition_volume_bonus_1;
DROP INDEX idx_lcu_contract_condition_volume_bonus_1;
ALTER TABLE lcu_contract_condition_volume_bonus DROP CONSTRAINT ak_lcu_contract_condition_volume_bonus_2;
ALTER TABLE lcu_contract_condition_volume_bonus DROP CONSTRAINT ak_lcu_contract_condition_volume_bonus_1;
ALTER TABLE lcu_contract_condition_volume_bonus DROP CONSTRAINT pk_lcu_contract_condition_volume_bonus;

ALTER TABLE lcu_contract_condition_volume_bonus RENAME TO dpr_protocol_base_condition_volume_bonus;

ALTER TABLE dpr_protocol_base_condition_volume_bonus RENAME COLUMN contract_condition_volume_bonus_id TO protocol_base_condition_volume_bonus_id;
ALTER TABLE dpr_protocol_base_condition_volume_bonus RENAME COLUMN contract_condition_id TO protocol_base_condition_id;

ALTER TABLE dpr_protocol_base_condition_volume_bonus ADD CONSTRAINT check_dpr_protocol_base_condition_volume_bonus_1 CHECK ((volume_to >= volume_from));
CREATE INDEX idx_dpr_protocol_base_condition_volume_bonus_1 ON dpr_protocol_base_condition_volume_bonus (protocol_base_condition_id);
ALTER TABLE dpr_protocol_base_condition_volume_bonus ADD CONSTRAINT pk_dpr_protocol_base_condition_volume_bonus PRIMARY KEY (protocol_base_condition_volume_bonus_id);
ALTER TABLE dpr_protocol_base_condition_volume_bonus ADD CONSTRAINT ak_dpr_protocol_base_condition_volume_bonus_1 UNIQUE (protocol_base_condition_id,volume_from);
ALTER TABLE dpr_protocol_base_condition_volume_bonus ADD CONSTRAINT ak_dpr_protocol_base_condition_volume_bonus_2 UNIQUE (protocol_base_condition_id,volume_to);

CREATE TRIGGER ti_dpr_protocol_base_condition_volume_bonus
  BEFORE INSERT
  ON dpr_protocol_base_condition_volume_bonus
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_base_condition_volume_bonus
  BEFORE UPDATE
  ON dpr_protocol_base_condition_volume_bonus
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


DROP TRIGGER tu_lcu_contract_condition_special_bonus ON lcu_contract_condition_special_bonus;
DROP TRIGGER ti_lcu_contract_condition_special_bonus ON lcu_contract_condition_special_bonus;
DROP INDEX idx_lcu_contract_condition_special_bonus_1;
ALTER TABLE lcu_contract_condition_special_bonus DROP CONSTRAINT ak_lcu_contract_condition_special_bonus_1;
ALTER TABLE lcu_contract_condition_special_bonus DROP CONSTRAINT pk_lcu_contract_condition_special_bonus;

ALTER TABLE lcu_contract_condition_special_bonus RENAME TO dpr_protocol_base_condition_special_bonus;

ALTER TABLE dpr_protocol_base_condition_special_bonus RENAME COLUMN contract_condition_special_bonus_id TO protocol_base_condition_special_bonus_id;
ALTER TABLE dpr_protocol_base_condition_special_bonus RENAME COLUMN contract_condition_id TO protocol_base_condition_id;

CREATE INDEX idx_dpr_protocol_base_condition_special_bonus_1 ON dpr_protocol_base_condition_special_bonus (protocol_base_condition_id);
ALTER TABLE dpr_protocol_base_condition_special_bonus ADD CONSTRAINT pk_dpr_protocol_base_condition_special_bonus PRIMARY KEY (protocol_base_condition_special_bonus_id);
ALTER TABLE dpr_protocol_base_condition_special_bonus ADD CONSTRAINT ak_dpr_protocol_base_condition_special_bonus_1 UNIQUE (protocol_base_condition_id,action_code);

CREATE TRIGGER ti_dpr_protocol_base_condition_special_bonus
  BEFORE INSERT
  ON dpr_protocol_base_condition_special_bonus
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_base_condition_special_bonus
  BEFORE UPDATE
  ON dpr_protocol_base_condition_special_bonus
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

DROP TRIGGER tu_lcu_contract_type_report ON lcu_contract_type_report;
DROP TRIGGER ti_lcu_contract_type_report ON lcu_contract_type_report;
DROP INDEX idx_lcu_contract_type_report_1;
ALTER TABLE lcu_contract_type_report DROP CONSTRAINT ak_lcu_contract_type_report_1;
ALTER TABLE lcu_contract_type_report DROP CONSTRAINT pk_lcu_contract_type_report;
ALTER TABLE lcu_contract_type_report DROP CONSTRAINT customer_contract_report_type_check;

ALTER TABLE lcu_contract_type_report RENAME TO dpr_protocol_type_report;

ALTER TABLE dpr_protocol_type_report RENAME COLUMN contract_type_report_id TO protocol_type_report_id;
ALTER TABLE dpr_protocol_type_report RENAME COLUMN contract_type_id TO protocol_type_id;
ALTER TABLE dpr_protocol_type_report RENAME COLUMN contract_type_alias TO protocol_type_alias;

ALTER TABLE dpr_protocol_type_report ADD CONSTRAINT protocol_report_type_check CHECK (report_type in ('G', '1', 'A', 'B', 'F'));

CREATE INDEX idx_dpr_protocol_type_report_1 ON dpr_protocol_type_report (protocol_type_id);
ALTER TABLE dpr_protocol_type_report ADD CONSTRAINT pk_dpr_protocol_type_report PRIMARY KEY (protocol_type_report_id);
ALTER TABLE dpr_protocol_type_report ADD CONSTRAINT ak_dpr_protocol_type_report_1 UNIQUE (protocol_type_id,report_type);

CREATE TRIGGER ti_dpr_protocol_type_report
  BEFORE INSERT
  ON dpr_protocol_type_report
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_type_report
  BEFORE UPDATE
  ON dpr_protocol_type_report
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_base_condition_promo_code(
 protocol_base_condition_promo_code_id Integer NOT NULL,
 protocol_base_condition_id Integer NOT NULL,
 promo_code_id Integer NOT NULL,
 is_default Boolean NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_base_condition_promo_code_1 ON dpr_protocol_base_condition_promo_code (protocol_base_condition_id)
;

CREATE INDEX idx_dpr_protocol_base_condition_promo_code_2 ON dpr_protocol_base_condition_promo_code (promo_code_id)
;

ALTER TABLE dpr_protocol_base_condition_promo_code ADD CONSTRAINT pk_dpr_protocol_base_condition_promo_code PRIMARY KEY (protocol_base_condition_promo_code_id)
;

ALTER TABLE dpr_protocol_base_condition_promo_code ADD CONSTRAINT ak_dpr_protocol_base_condition_promo_code_1 UNIQUE (protocol_base_condition_id,promo_code_id)
;

CREATE TRIGGER ti_dpr_protocol_base_condition_promo_code
  BEFORE INSERT
  ON dpr_protocol_base_condition_promo_code
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_base_condition_promo_code
  BEFORE UPDATE
  ON dpr_protocol_base_condition_promo_code
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


CREATE VIEW v_protocol_base_condition_for_grid
 AS
select 
  pbc.protocol_base_condition_id as protocol_base_condition_id,
  mm.market_id as market_id,
  mm.mandant_id as mandant_id,
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,
  pt.protocol_type_name as protocol_type_name,
  cms.car_model_set_id as car_model_set_id,
  cms.car_model_set_code as car_model_set_code,
  cms.car_model_set_name as car_model_set_name,
  pbc.is_buyback as is_buyback,                 
  (select string_agg(pc.promo_code, ', ') from dpr_protocol_base_condition_promo_code pbcpc join dpr_promo_code pc on (pc.promo_code_id = pbcpc.promo_code_id) where pbcpc.protocol_base_condition_id = pbc.protocol_base_condition_id and pbcpc.is_default = true) as default_promo_codes, 
  (select string_agg(pc.promo_code, ', ') from dpr_protocol_base_condition_promo_code pbcpc join dpr_promo_code pc on (pc.promo_code_id = pbcpc.promo_code_id) where pbcpc.protocol_base_condition_id = pbc.protocol_base_condition_id and pbcpc.is_default = false) as available_promo_codes, 
  case when current_timestamp between pbc.valid_since and pbc.valid_until then true else false end as active,
  pbc.valid_since as valid_since,
  pbc.valid_until as valid_until,
  resolveDataLifecycleState(pbc.valid_since, pbc.valid_until) as state,
  (select count(*) from dpr_protocol_base_condition_car_model pbccm where pbccm.protocol_base_condition_id = pbc.protocol_base_condition_id and pbccm.contract_period_id is null) as car_model_count,
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name, 
  pbc.create_date as created_at,
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name, 
  pbc.changed_at as changed_at,
  pbc.document_id as document_id,
  d.name as document_name,
  (select count(distinct cp.contract_id) from dcu_contract_period cp where cp.protocol_base_condition_id = pbc.protocol_base_condition_id) as contract_count,
  (select count(*) 
   from dca_car_bonus_application cba
        join dcu_contract_car_model_bonus ccmb on (ccmb.contract_car_model_bonus_id = cba.contract_car_model_bonus_id)
        join dcu_contract_period cp on (cp.contract_period_id = ccmb.contract_period_id)
    where cp.protocol_base_condition_id = pbc.protocol_base_condition_id) as car_bonus_application_count

from dpr_protocol_base_condition pbc
     join dpr_protocol_type pt on (pt.protocol_type_id = pbc.protocol_type_id)
     join lsy_market_mandant mm on (mm.market_mandant_id = pt.market_mandant_id)
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)
     left outer join lca_car_model_set cms on (cms.car_model_set_id = pbc.car_model_set_id)
     left outer join dsy_user cru on (cru.user_id = pbc.created_by)  
     left outer join dsy_user chu on (chu.user_id = pbc.changed_by)  
     left outer join dre_document d on (d.document_id = pbc.document_id)

;

CREATE VIEW v_protocol_type_for_grid
 AS
select 
  pt.protocol_type_id as protocol_type_id,
  mm.market_id as market_id,
  mm.mandant_id as mandant_id,
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,
  pt.protocol_type_name as protocol_type_name,
  pt.protocol_level as protocol_level,
  pt.protocol_sales_type as protocol_sales_type,
  (case pt.active when true then 'A' else 'I' end) as state, 
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  pt.created_at as created_at, 
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  pt.changed_at as changed_at   

from dpr_protocol_type pt 
     join lsy_market_mandant mm on (mm.market_mandant_id = pt.market_mandant_id)
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)
     left outer join dsy_user cru on (cru.user_id = pt.created_by)  
     left outer join dsy_user chu on (chu.user_id = pt.changed_by)  

;


CREATE VIEW v_contract_for_grid
 AS
select
  c.contract_id as contract_id,       
  mm.market_id as market_id, 
  mm.mandant_id as mandant_id, 
  cu.customer_id as customer_id, 
  cu.business_customer_number as business_customer_number,
  cu.customer_name as customer_name,
  resolveDisplayName(kamu.first_name, kamu.last_name) as responsible_kam_user_name,
  resolveDisplayName(zmu.first_name, zmu.last_name) as responsible_zone_manager_user_name,
  kamd.kam_district_name as kam_district_name,
  sa.sales_area_name as sales_area_name,
  c.valid_since as valid_since,
  c.valid_until as valid_until,      
  pt.protocol_type_name as contract_type_name,
  ch.contract_usage_type as contract_usage_type, 
  ch.contract_state as contract_state,
  resolveContractExtensionType(c.follow_up_contract_id, ch.contract_state, ch.new_contract_not_required) as contract_extension_type,
  resolveDisplayName(csu.first_name, csu.last_name) as contract_state_changed_by_user_name,
  ch.contract_state_changed_at as contract_state_changed_at,
  urd.user_role_code as responsible_user_role_code,
  (select sum(ccmb.car_count) from dcu_contract_car_model_bonus ccmb where ccmb.contract_period_id = 
    (select max(cp.contract_period_id) from dcu_contract_period cp where (cp.contract_id = c.contract_id) and
    ((cp.valid_since <= CURRENT_TIMESTAMP and cp.valid_until <= CURRENT_TIMESTAMP) or 
     (not (cp.valid_since <= CURRENT_TIMESTAMP and cp.valid_until <= CURRENT_TIMESTAMP) and (cp.valid_until = (select max(cpm.valid_until) from dcu_contract_period cpm where cpm.contract_id = c.contract_id )) )))
  )  as car_count   
  
from dcu_contract c
     join dcu_contract_history ch on (ch.contract_history_id = c.last_contract_history_id)
     join dpr_protocol_type pt on (pt.protocol_type_id = ch.protocol_type_id)
     join lsy_market_mandant mm on (mm.market_mandant_id = pt.market_mandant_id)	
	 join dsy_user csu on (csu.user_id = ch.contract_state_changed_by)
     left outer join lsy_user_role_def urd on (urd.user_role_def_id = ch.responsible_user_role_def_id)
     join dcu_customer cu on (cu.customer_id = c.customer_id)
     left outer join lsy_kam_district kamd on (kamd.kam_district_id = coalesce(cu.preferred_kam_district_id, cu.kam_district_id))
     left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(cu.preferred_sales_area_id, cu.sales_area_id))
     left outer join dsy_user_kam_district kamud on (kamud.kam_district_id = kamd.kam_district_id)
     left outer join dsy_user kamu on (kamu.user_id = kamud.user_id)  
     left outer join dsy_user_sales_area zmusa on (zmusa.sales_area_id = sa.sales_area_id)
     left outer join dsy_user zmu on (zmu.user_id = zmusa.user_id)  
     
where cu.master_customer_id is null     
;



CREATE VIEW v_car_bonus_application_for_grid
 AS
select
  cba.car_bonus_application_id as car_bonus_application_id,
  mm.market_id as market_id,
  mm.mandant_id as mandant_id,
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,
  d.dealer_id as dealer_id,
  c.customer_id as customer_id, 
  c.business_customer_number as business_customer_number,
  c.customer_name as customer_name,
  resolveDisplayName(kamu.first_name, kamu.last_name) as responsible_kam_user_name,
  resolveDisplayName(zmu.first_name, zmu.last_name) as responsible_zone_manager_user_name,
  (select sum(cvs.total_vehicle_count) from dcu_customer_vehicle_segment cvs join lca_vehicle_segment vs on (cvs.vehicle_segment_id = vs.vehicle_segment_id) where cvs.customer_id = c.customer_id and vs.is_estimated_total = false) as total_vehicle_count,
  (select cvs.total_vehicle_count from dcu_customer_vehicle_segment cvs join lca_vehicle_segment vs on (cvs.vehicle_segment_id = vs.vehicle_segment_id) where cvs.customer_id = c.customer_id and vs.is_estimated_total = true) as estimated_total_vehicle_count,
  d.dealer_number as dealer_number,
  d.dealer_name as dealer_name,
  cba.car_bonus_application_number as application_number,   
  cba.application_state as application_state,
  resolveDisplayName(ascu.first_name, ascu.last_name) as application_state_changed_by_user_name,  
  cba.application_state_changed_at as application_state_changed_at,  
  case cba.application_state
    when 'E' then resolveCarBonusApplicationFaults(cba.car_bonus_application_id)
    else null
  end as application_faults,
  cba.is_charged_back as is_charged_back,    
  esl.performed_at as application_exported_at,
  cba.create_date as application_created_at,   
  resolveDisplayName(u.first_name, u.last_name) as application_created_by_user_name,  
  u.user_ident as application_created_by_user_ident,
  dpd.dealer_number as application_created_by_dealer_number,
  dpdsa.sales_area_name as application_created_by_sales_area_name, 
  pt.protocol_type_name as contract_type_name, 
  cba.sales_contract_date as sales_contract_date,
  coalesce(ec.sales_contract_date, cba.sales_contract_date) as current_sales_contract_date,
  cba.short_vin as short_vin,
  cba.order_number as order_number,
  cm.car_model_name as car_model_name,
  cba.discount as discount,
  cba.bonus as bonus,
  cba.employee_certificate_number as employee_certificate_number,   
  cba.bank_product_number as bank_product_number, 
  (select sum(cbap.amount) from dca_car_bonus_application_payment cbap where cbap.car_bonus_application_id = cba.car_bonus_application_id and cbap.payment_type = 'C') as amount,   
  (select cbap.payment_number from dca_car_bonus_application_payment cbap where cbap.car_bonus_application_payment_id = (select max(cbap2.car_bonus_application_payment_id) from dca_car_bonus_application_payment cbap2 where cbap2.car_bonus_application_id = cba.car_bonus_application_id and cbap.payment_type = 'C' and 
        (cbap2.payment_date = (select max(cbap3.payment_date) from dca_car_bonus_application_payment cbap3 where cbap3.car_bonus_application_id = cba.car_bonus_application_id and cbap3.payment_type = 'C')))) as payment_number,
  (select max(cbap.payment_date) from dca_car_bonus_application_payment cbap where cbap.car_bonus_application_id = cba.car_bonus_application_id and cbap.payment_type = 'C') as payment_date,
  case when ((select count(cbap.car_bonus_application_payment_id) from dca_car_bonus_application_payment cbap where cbap.car_bonus_application_id = cba.car_bonus_application_id and cbap.payment_type = 'C') > 1) then 1 else 0 end as is_more_payments,
  ec.external_car_id as external_car_id,
  ec.order_number as external_order_number,
  ec.production_order_number as external_production_order_number,
  ec.order_date as external_order_date,
  ec.sales_contract_number as external_sales_contract_number,
  ec.sales_contract_date as external_sales_contract_date,
  ec.registration_date as external_registration_date,
  ec.vin as external_vin,
  ec.car_line_code as external_car_line_code,
  ec.car_line_name as external_car_line_name,
  ec.car_body_code as external_car_body_code,
  ec.car_design_code as external_car_design_code,
  ec.car_engine_type as external_car_engine_type,
  ec.car_gear_type as external_car_gear_type,
  ec.car_country_code as external_car_country_code,
  ec.car_customer_segment as external_car_customer_segment,
  ec.car_model_year as external_car_model_year,
  ec.car_model_year_version as external_car_model_year_version,
  ec.car_model_version as external_car_model_version,
  ec.car_external_equipment as external_car_external_equipment,
  ec.car_external_equipment_name as external_car_external_equipment_name,
  ec.car_external_colour_code as external_car_external_colour_code,
  ec.car_external_colour_name as external_car_external_colour_name,
  ec.car_internal_equipment as external_car_internal_equipment,
  ec.car_internal_equipment_name as external_car_internal_equipment_name,
  ec.car_internal_colour_code as external_car_internal_colour_code,
  ec.car_internal_colour_name as external_car_internal_colour_name,
  (ec.car_line_code || ec.car_body_code || ec.car_design_code || ec.car_engine_type || ec.car_gear_type || ec.car_country_code || ec.car_customer_segment || ec.car_model_year || ec.car_model_version) as external_car_version,
  ec.car_licence_plate as external_car_licence_plate,
  ec.customer_contract_usage_type as external_customer_contract_usage_type,
  ec.customer_care_type as external_customer_car_type,
  ec.customer_salutation_type as external_customer_salutation_type,
  resolveDisplayName(ec.customer_name_2, ec.customer_name_1) as external_customer_name,  
  ec.customer_name_1 as external_customer_name_1,
  ec.customer_name_2 as external_customer_name_2,
  ec.street_and_number as external_customer_street_and_number,
  ec.street_and_number_2 as external_customer_street_and_number_2,
  ec.city as external_customer_city,
  ec.zip as external_customer_zip,
  ec.region as external_customer_region,
  ec.country as external_customer_country,
  ec.phone as external_customer_phone,
  ec.birthday as external_customer_birthday,
  ec.dealer_number as external_dealer_number,
  ec.dealer_subsidiary_number as external_dealer_subsidiary_number,
  ec.salesman_number as external_salesman_number
   
from dca_car_bonus_application cba
     join lsy_market_mandant mm on (mm.market_mandant_id = cba.market_mandant_id)
	 join lsy_market mk on (mk.market_id = mm.market_id)
	 join lsy_mandant md on (md.mandant_id = mm.mandant_id)
     join dcu_customer c on (c.customer_id = cba.customer_id)
     join dsy_dealer d on (d.dealer_id = cba.dealer_id)
     join dcu_contract_car_model_bonus ccmb on (ccmb.contract_car_model_bonus_id = cba.contract_car_model_bonus_id)
     join dpr_protocol_base_condition_car_model pbccm on (pbccm.protocol_base_condition_car_model_id = ccmb.protocol_base_condition_car_model_id)
     join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = pbccm.protocol_base_condition_id)
     join dpr_protocol_type pt on (pt.protocol_type_id = pbc.protocol_type_id)
     join lca_car_model cm on (cm.car_model_id = pbccm.car_model_id)
     left outer join lsy_kam_district kamd on (kamd.kam_district_id = coalesce(c.preferred_kam_district_id, c.kam_district_id))
     left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(c.preferred_sales_area_id, c.sales_area_id))
     left outer join dsy_user_kam_district kamud on (kamud.kam_district_id = kamd.kam_district_id)
     left outer join dsy_user kamu on (kamu.user_id = kamud.user_id)   
     left outer join dsy_user_sales_area zmusa on (zmusa.sales_area_id = sa.sales_area_id)
     left outer join dsy_user zmu on (zmu.user_id = zmusa.user_id)   
     left outer join dsy_user u on (u.user_id = cba.create_user_id)    
     left outer join dsy_dealer_person dp on (dp.user_id = u.user_id)
     left outer join dsy_dealer dpd on (dpd.dealer_id = dp.dealer_id)
     left outer join lsy_sales_area dpdsa on (dpdsa.sales_area_id = coalesce(dpd.preferred_sales_area_id, dpd.sales_area_id))
     left outer join dsy_user ascu on (ascu.user_id = cba.application_state_changed_by)      
     left outer join dsy_external_system_log esl on (esl.external_system_log_id = cba.car_bonus_application_export_log_id)
     left outer join eca_external_car ec on (ec.external_car_id = cba.external_car_id)  

;


CREATE VIEW v_promo_code_group_for_grid
 AS
select
  pcg.promo_code_group_id as promo_code_group_id, 
  pcg.promo_code_group_name as promo_code_group_name,      
  (case pcg.active when true then 'A' else 'I' end) as state, 
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  pcg.created_at as created_at, 
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  pcg.changed_at as changed_at 

from dpr_promo_code_group pcg
     join dsy_user cru on (cru.user_id = pcg.created_by)
     join dsy_user chu on (chu.user_id = pcg.changed_by)
     
;



ALTER TABLE dcu_contract_history ADD CONSTRAINT rel_dcu_contract_history_2 FOREIGN KEY (protocol_type_id) REFERENCES dpr_protocol_type (protocol_type_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_base_condition ADD CONSTRAINT rel_dpr_protocol_base_condition_1 FOREIGN KEY (protocol_type_id) REFERENCES dpr_protocol_type (protocol_type_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_base_condition_car_model ADD CONSTRAINT rel_dpr_protocol_base_condition_car_model_1 FOREIGN KEY (protocol_base_condition_id) REFERENCES dpr_protocol_base_condition (protocol_base_condition_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_base_condition_car_model ADD CONSTRAINT rel_dpr_protocol_base_condition_car_model_2 FOREIGN KEY (car_model_id) REFERENCES lca_car_model (car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_base_condition_car_model_bonus ADD CONSTRAINT rel_dpr_protocol_base_condition_car_model_bonus_1 FOREIGN KEY (protocol_base_condition_car_model_id) REFERENCES dpr_protocol_base_condition_car_model (protocol_base_condition_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_contract_period ADD CONSTRAINT rel_dcu_contract_period_2 FOREIGN KEY (protocol_base_condition_id) REFERENCES dpr_protocol_base_condition (protocol_base_condition_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_contract_car_model_bonus ADD CONSTRAINT rel_dcu_contract_car_model_bonus_2 FOREIGN KEY (protocol_base_condition_car_model_id) REFERENCES dpr_protocol_base_condition_car_model (protocol_base_condition_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_type_user_role ADD CONSTRAINT rel_dpr_protocol_type_user_role_1 FOREIGN KEY (protocol_type_id) REFERENCES dpr_protocol_type (protocol_type_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_type_user_role ADD CONSTRAINT rel_dpr_protocol_type_user_role_2 FOREIGN KEY (user_role_def_id) REFERENCES lsy_user_role_def (user_role_def_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_base_condition_volume_bonus ADD CONSTRAINT rel_dpr_protocol_base_condition_volume_bonus_1 FOREIGN KEY (protocol_base_condition_id) REFERENCES dpr_protocol_base_condition (protocol_base_condition_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_base_condition_special_bonus ADD CONSTRAINT rel_dpr_protocol_base_condition_special_bonus_1 FOREIGN KEY (protocol_base_condition_id) REFERENCES dpr_protocol_base_condition (protocol_base_condition_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dca_car_bonus_application_special_bonus ADD CONSTRAINT rel_dca_car_bonus_application_special_bonus_2 FOREIGN KEY (protocol_base_condition_special_bonus_id) REFERENCES dpr_protocol_base_condition_special_bonus (protocol_base_condition_special_bonus_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_base_condition_car_model ADD CONSTRAINT rel_dpr_protocol_base_condition_car_model_3 FOREIGN KEY (contract_period_id) REFERENCES dcu_contract_period (contract_period_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_contract_special_bonus ADD CONSTRAINT rel_dcu_contract_special_bonus_2 FOREIGN KEY (protocol_base_condition_special_bonus_id) REFERENCES dpr_protocol_base_condition_special_bonus (protocol_base_condition_special_bonus_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_base_condition ADD CONSTRAINT rel_dpr_protocol_base_condition_2 FOREIGN KEY (car_model_set_id) REFERENCES lca_car_model_set (car_model_set_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_type_report ADD CONSTRAINT rel_dpr_protocol_type_report_1 FOREIGN KEY (protocol_type_id) REFERENCES dpr_protocol_type (protocol_type_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_base_condition ADD CONSTRAINT rel_dpr_protocol_base_condition_3 FOREIGN KEY (document_id) REFERENCES dre_document (document_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_base_condition ADD CONSTRAINT rel_dpr_protocol_base_condition_4 FOREIGN KEY (created_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_base_condition ADD CONSTRAINT rel_dpr_protocol_base_condition_5 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_type ADD CONSTRAINT rel_dpr_protocol_type_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_type ADD CONSTRAINT rel_dpr_protocol_type_2 FOREIGN KEY (created_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_type ADD CONSTRAINT rel_dpr_protocol_type_3 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_base_condition_promo_code ADD CONSTRAINT rel_dpr_protocol_base_condition_promo_code_1 FOREIGN KEY (protocol_base_condition_id) REFERENCES dpr_protocol_base_condition (protocol_base_condition_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_base_condition_promo_code ADD CONSTRAINT rel_dpr_protocol_base_condition_promo_code_2 FOREIGN KEY (promo_code_id) REFERENCES dpr_promo_code (promo_code_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
