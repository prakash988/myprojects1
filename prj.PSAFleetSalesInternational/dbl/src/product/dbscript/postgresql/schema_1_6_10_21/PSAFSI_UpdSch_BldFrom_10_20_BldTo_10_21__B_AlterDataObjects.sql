/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

CREATE SEQUENCE s_dpr_scoring_group
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_scoring_level
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_scoring_group_protocol_type
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_scoring_group_protocol_type_promo_code
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_scoring_group_protocol_base_condition
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_scoring_kpi
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_scoring_kpi_version
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_scoring_kpi_point
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_scoring_kpi_level
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


ALTER TABLE dpr_protocol_number_sequence ADD next_scoring_group_number Integer;

begin transaction;

update dpr_protocol_number_sequence 
set next_scoring_group_number = 1;

commit;

ALTER TABLE dpr_protocol_number_sequence ALTER COLUMN next_scoring_group_number SET NOT NULL;


CREATE TABLE dpr_scoring_group(
 scoring_group_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 scoring_group_code Character varying(30) NOT NULL,
 scoring_group_name Character varying(100) NOT NULL,
 car_model_set_id Integer NOT NULL,
 valid_since Timestamp(3) NOT NULL,
 valid_until Timestamp(3) NOT NULL,
 state Character(1) NOT NULL
        CONSTRAINT scoring_group_state_check CHECK (state in ('P', 'R', 'A', 'E')),
 solicitation_order Integer NOT NULL,
 is_automatic_scoring_allowed Boolean NOT NULL,
 promo_code_selection_type Character(1) NOT NULL
        CONSTRAINT scoring_group_promo_code_selection_type_check CHECK (promo_code_selection_type in ('A', 'M')),
 default_protocol_validity_type Character varying(3) NOT NULL
        CONSTRAINT protocol_validity_type_check CHECK (default_protocol_validity_type in ('EM', 'EQ', 'EY', 'EBC', '30', '90')),
 created_by Integer NOT NULL,
 created_at Timestamp(3) NOT NULL,
 changed_by Integer NOT NULL,
 changed_at Timestamp(3) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_scoring_group_1 ON dpr_scoring_group (market_mandant_id)
;

CREATE INDEX idx_dpr_scoring_group_2 ON dpr_scoring_group (car_model_set_id)
;

CREATE INDEX idx_dpr_scoring_group_3 ON dpr_scoring_group (created_by)
;

CREATE INDEX idx_dpr_scoring_group_4 ON dpr_scoring_group (changed_by)
;

ALTER TABLE dpr_scoring_group ADD CONSTRAINT pk_dpr_scoring_group PRIMARY KEY (scoring_group_id)
;

ALTER TABLE dpr_scoring_group ADD CONSTRAINT ak_dpr_scoring_group_1 UNIQUE (scoring_group_code)
;

CREATE TRIGGER ti_dpr_scoring_group
  BEFORE INSERT
  ON dpr_scoring_group
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_scoring_group
  BEFORE UPDATE
  ON dpr_scoring_group
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_scoring_level(
 scoring_level_id Integer NOT NULL,
 market_id Integer NOT NULL,
 level Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_scoring_level_1 ON dpr_scoring_level (market_id)
;

ALTER TABLE dpr_scoring_level ADD CONSTRAINT pk_dpr_scoring_level PRIMARY KEY (scoring_level_id)
;

ALTER TABLE dpr_scoring_level ADD CONSTRAINT ak_dpr_scoring_level_1 UNIQUE (market_id,level)
;

CREATE TRIGGER ti_dpr_scoring_level
  BEFORE INSERT
  ON dpr_scoring_level
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_scoring_level
  BEFORE UPDATE
  ON dpr_scoring_level
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_scoring_group_protocol_type(
 scoring_group_protocol_type_id Integer NOT NULL,
 scoring_group_id Integer NOT NULL,
 scoring_level_id Integer NOT NULL,
 protocol_type_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_scoring_group_protocol_type_1 ON dpr_scoring_group_protocol_type (scoring_group_id)
;

CREATE INDEX idx_dpr_scoring_group_protocol_type_2 ON dpr_scoring_group_protocol_type (scoring_level_id)
;

CREATE INDEX idx_dpr_scoring_group_protocol_type_3 ON dpr_scoring_group_protocol_type (protocol_type_id)
;

ALTER TABLE dpr_scoring_group_protocol_type ADD CONSTRAINT pk_dpr_scoring_group_protocol_type PRIMARY KEY (scoring_group_protocol_type_id)
;

ALTER TABLE dpr_scoring_group_protocol_type ADD CONSTRAINT ak_dpr_scoring_group_protocol_type_1 UNIQUE (scoring_group_id,scoring_level_id)
;

ALTER TABLE dpr_scoring_group_protocol_type ADD CONSTRAINT ak_dpr_scoring_group_protocol_type_2 UNIQUE (scoring_group_id,protocol_type_id)
;

CREATE TRIGGER ti_dpr_scoring_group_protocol_type
  BEFORE INSERT
  ON dpr_scoring_group_protocol_type
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_scoring_group_protocol_type
  BEFORE UPDATE
  ON dpr_scoring_group_protocol_type
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_scoring_group_protocol_type_promo_code(
 scoring_group_protocol_type_promo_code_id Integer NOT NULL,
 scoring_group_protocol_type_id Integer NOT NULL,
 promo_code_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_scoring_group_protocol_type_promo_code_1 ON dpr_scoring_group_protocol_type_promo_code (scoring_group_protocol_type_id)
;

CREATE INDEX idx_dpr_scoring_group_protocol_type_promo_code_2 ON dpr_scoring_group_protocol_type_promo_code (promo_code_id)
;

ALTER TABLE dpr_scoring_group_protocol_type_promo_code ADD CONSTRAINT pk_dpr_scoring_group_protocol_type_promo_code PRIMARY KEY (scoring_group_protocol_type_promo_code_id)
;

ALTER TABLE dpr_scoring_group_protocol_type_promo_code ADD CONSTRAINT ak_scoring_group_protocol_type_promo_code_1 UNIQUE (scoring_group_protocol_type_id,promo_code_id)
;

CREATE TRIGGER ti_dpr_scoring_group_protocol_type_promo_code
  BEFORE INSERT
  ON dpr_scoring_group_protocol_type_promo_code
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_scoring_group_protocol_type_promo_code
  BEFORE UPDATE
  ON dpr_scoring_group_protocol_type_promo_code
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_scoring_group_protocol_base_condition(
 scoring_group_protocol_base_condition_id Integer NOT NULL,
 scoring_group_protocol_type_id Integer NOT NULL,
 protocol_base_condition_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_scoring_group_protocol_base_condition_1 ON dpr_scoring_group_protocol_base_condition (scoring_group_protocol_type_id)
;

CREATE INDEX idx_dpr_scoring_group_protocol_base_condition_2 ON dpr_scoring_group_protocol_base_condition (protocol_base_condition_id)
;

ALTER TABLE dpr_scoring_group_protocol_base_condition ADD CONSTRAINT pk_dpr_scoring_group_protocol_base_condition PRIMARY KEY (scoring_group_protocol_base_condition_id)
;

ALTER TABLE dpr_scoring_group_protocol_base_condition ADD CONSTRAINT ak_dpr_scoring_group_protocol_base_condition_1 UNIQUE (scoring_group_protocol_type_id,protocol_base_condition_id)
;

CREATE TRIGGER ti_dpr_scoring_group_protocol_base_condition
  BEFORE INSERT
  ON dpr_scoring_group_protocol_base_condition
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_scoring_group_protocol_base_condition
  BEFORE UPDATE
  ON dpr_scoring_group_protocol_base_condition
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_scoring_kpi(
 scoring_kpi_id Integer NOT NULL,
 market_id Integer NOT NULL,
 scoring_kpi_type Character varying(2) NOT NULL
        CONSTRAINT scoring_kpi_type_check CHECK (scoring_kpi_type in ('CP', 'BP', 'SM')),
 current_scoring_kpi_version_id Integer,
 created_by Integer NOT NULL,
 created_at Timestamp(3) NOT NULL,
 changed_by Integer NOT NULL,
 changed_at Timestamp(3) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_scoring_kpi_1 ON dpr_scoring_kpi (market_id)
;

CREATE INDEX idx_dpr_scoring_kpi_2 ON dpr_scoring_kpi (current_scoring_kpi_version_id)
;

CREATE INDEX idx_dpr_scoring_kpi_3 ON dpr_scoring_kpi (created_by)
;

CREATE INDEX idx_dpr_scoring_kpi_4 ON dpr_scoring_kpi (changed_by)
;

ALTER TABLE dpr_scoring_kpi ADD CONSTRAINT pk_dpr_scoring_kpi PRIMARY KEY (scoring_kpi_id)
;

ALTER TABLE dpr_scoring_kpi ADD CONSTRAINT ak_dpr_scoring_kpi_1 UNIQUE (market_id,scoring_kpi_type)
;

CREATE TRIGGER ti_dpr_scoring_kpi
  BEFORE INSERT
  ON dpr_scoring_kpi
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_scoring_kpi
  BEFORE UPDATE
  ON dpr_scoring_kpi
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_scoring_kpi_version(
 scoring_kpi_version_id Integer NOT NULL,
 scoring_kpi_id Integer NOT NULL,
 created_by Integer NOT NULL,
 created_at Timestamp(3) NOT NULL,
 changed_by Integer NOT NULL,
 changed_at Timestamp(3) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_scoring_kpi_version_1 ON dpr_scoring_kpi_version (scoring_kpi_id)
;

CREATE INDEX idx_dpr_scoring_kpi_version_2 ON dpr_scoring_kpi_version (created_by)
;

CREATE INDEX idx_dpr_scoring_kpi_version_3 ON dpr_scoring_kpi_version (changed_by)
;

ALTER TABLE dpr_scoring_kpi_version ADD CONSTRAINT pk_dpr_scoring_kpi_version PRIMARY KEY (scoring_kpi_version_id)
;

CREATE TRIGGER ti_dpr_scoring_kpi_version
  BEFORE INSERT
  ON dpr_scoring_kpi_version
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_scoring_kpi_version
  BEFORE UPDATE
  ON dpr_scoring_kpi_version
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_scoring_kpi_point(
 scoring_kpi_point_id Integer NOT NULL,
 scoring_kpi_version_id Integer NOT NULL,
 volume_from Integer NOT NULL,
 volume_to Integer NOT NULL,
 points Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_scoring_kpi_point_1 ON dpr_scoring_kpi_point (scoring_kpi_version_id)
;

ALTER TABLE dpr_scoring_kpi_point ADD CONSTRAINT pk_dpr_scoring_kpi_point PRIMARY KEY (scoring_kpi_point_id)
;

CREATE TRIGGER ti_dpr_scoring_kpi_point
  BEFORE INSERT
  ON dpr_scoring_kpi_point
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_scoring_kpi_point
  BEFORE UPDATE
  ON dpr_scoring_kpi_point
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_scoring_kpi_level(
 scoring_kpi_level_id Integer NOT NULL,
 scoring_kpi_version_id Integer NOT NULL,
 point_from Integer NOT NULL,
 point_to Integer NOT NULL,
 scoring_level_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_scoring_kpi_level_1 ON dpr_scoring_kpi_level (scoring_kpi_version_id)
;

CREATE INDEX idx_dpr_scoring_kpi_level_2 ON dpr_scoring_kpi_level (scoring_level_id)
;

ALTER TABLE dpr_scoring_kpi_level ADD CONSTRAINT pk_dpr_scoring_kpi_level PRIMARY KEY (scoring_kpi_level_id)
;

ALTER TABLE dpr_scoring_kpi_level ADD CONSTRAINT ak_dpr_scoring_kpi_level_1 UNIQUE (scoring_kpi_version_id,scoring_level_id)
;

CREATE TRIGGER ti_dpr_scoring_kpi_level
  BEFORE INSERT
  ON dpr_scoring_kpi_level
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_scoring_kpi_level
  BEFORE UPDATE
  ON dpr_scoring_kpi_level
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


ALTER TABLE dpr_scoring_group ADD CONSTRAINT rel_dpr_scoring_group_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_scoring_group ADD CONSTRAINT rel_dpr_scoring_group_2 FOREIGN KEY (car_model_set_id) REFERENCES lca_car_model_set (car_model_set_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_scoring_group ADD CONSTRAINT rel_dpr_scoring_group_3 FOREIGN KEY (created_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_scoring_group ADD CONSTRAINT rel_dpr_scoring_group_4 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_scoring_level ADD CONSTRAINT rel_dpr_scoring_level_1 FOREIGN KEY (market_id) REFERENCES lsy_market (market_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_scoring_group_protocol_type ADD CONSTRAINT rel_dpr_scoring_group_protocol_type_1 FOREIGN KEY (scoring_group_id) REFERENCES dpr_scoring_group (scoring_group_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_scoring_group_protocol_type ADD CONSTRAINT rel_dpr_scoring_group_protocol_type_2 FOREIGN KEY (scoring_level_id) REFERENCES dpr_scoring_level (scoring_level_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_scoring_group_protocol_type ADD CONSTRAINT rel_dpr_scoring_group_protocol_type_3 FOREIGN KEY (protocol_type_id) REFERENCES dpr_protocol_type (protocol_type_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_scoring_group_protocol_type_promo_code ADD CONSTRAINT rel_dpr_scoring_group_protocol_type_promo_code_1 FOREIGN KEY (scoring_group_protocol_type_id) REFERENCES dpr_scoring_group_protocol_type (scoring_group_protocol_type_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_scoring_group_protocol_type_promo_code ADD CONSTRAINT rel_dpr_scoring_group_protocol_type_promo_code_2 FOREIGN KEY (promo_code_id) REFERENCES dpr_promo_code (promo_code_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_scoring_group_protocol_base_condition ADD CONSTRAINT rel_dpr_scoring_group_protocol_base_condition_1 FOREIGN KEY (scoring_group_protocol_type_id) REFERENCES dpr_scoring_group_protocol_type (scoring_group_protocol_type_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_scoring_group_protocol_base_condition ADD CONSTRAINT rel_dpr_scoring_group_protocol_base_condition_2 FOREIGN KEY (protocol_base_condition_id) REFERENCES dpr_protocol_base_condition (protocol_base_condition_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_scoring_kpi ADD CONSTRAINT rel_dpr_scoring_kpi_1 FOREIGN KEY (market_id) REFERENCES lsy_market (market_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_scoring_kpi ADD CONSTRAINT rel_dpr_scoring_kpi_2 FOREIGN KEY (current_scoring_kpi_version_id) REFERENCES dpr_scoring_kpi_version (scoring_kpi_version_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_scoring_kpi_version ADD CONSTRAINT rel_dpr_scoring_kpi_version_1 FOREIGN KEY (scoring_kpi_id) REFERENCES dpr_scoring_kpi (scoring_kpi_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_scoring_kpi_version ADD CONSTRAINT rel_dpr_scoring_kpi_version_2 FOREIGN KEY (created_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_scoring_kpi_version ADD CONSTRAINT rel_dpr_scoring_kpi_version_3 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_scoring_kpi ADD CONSTRAINT rel_dpr_scoring_kpi_3 FOREIGN KEY (created_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_scoring_kpi ADD CONSTRAINT rel_dpr_scoring_kpi_4 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_scoring_kpi_point ADD CONSTRAINT rel_dpr_scoring_kpi_point_1 FOREIGN KEY (scoring_kpi_version_id) REFERENCES dpr_scoring_kpi_version (scoring_kpi_version_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_scoring_kpi_level ADD CONSTRAINT rel_dpr_scoring_kpi_level_1 FOREIGN KEY (scoring_kpi_version_id) REFERENCES dpr_scoring_kpi_version (scoring_kpi_version_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_scoring_kpi_level ADD CONSTRAINT rel_dpr_scoring_kpi_level_2 FOREIGN KEY (scoring_level_id) REFERENCES dpr_scoring_level (scoring_level_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
