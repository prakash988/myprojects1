/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

CREATE SEQUENCE s_dpr_protocol_solicitation_analysis_car_model
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_protocol_solicitation_analysis_data
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_protocol_solicitation_analysis_kpi
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_scoring_group_change_request
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_scoring_group_change_request_car_model
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


ALTER TABLE dsy_system_configuration DROP CONSTRAINT check_dsy_system_configuration_2;

ALTER TABLE dsy_system_configuration DROP COLUMN scoring_points_validity_in_days;
ALTER TABLE dsy_system_configuration ADD min_automatic_solicitation_car_count_threshold Integer;

begin transaction;

update dsy_system_configuration
set min_automatic_solicitation_car_count_threshold = 5
where is_scoring_tool_supported = true;

commit;

ALTER TABLE dsy_system_configuration ADD CONSTRAINT check_dsy_system_configuration_2 CHECK ((is_scoring_tool_supported = true and max_automatic_solicitation_car_pools_ratio_threshold is not null and max_automatic_solicitation_car_pool_car_count_ratio_threshold is not null and min_automatic_solicitation_car_count_threshold is not null) or
(is_scoring_tool_supported = false and is_scoring_tool_supported_for_all_dealers = false));



ALTER TABLE lsy_market ADD scoring_points_validity_in_days Integer;

begin transaction;

update lsy_market 
set scoring_points_validity_in_days = 90;

commit;

ALTER TABLE lsy_market ALTER COLUMN scoring_points_validity_in_days SET NOT NULL;



CREATE TABLE dpr_protocol_solicitation_analysis_car_model(
 protocol_solicitation_analysis_car_model_id Integer NOT NULL,
 scoring_group_protocol_base_condition_id Integer NOT NULL,
 protocol_base_condition_car_model_id Integer NOT NULL,
 zm_sales_area_id Integer,
 dealer_sales_area_id Integer,
 dealer_id Integer,
 dealer_person_id Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_solicitation_analysis_car_model_1 ON dpr_protocol_solicitation_analysis_car_model (scoring_group_protocol_base_condition_id)
;

CREATE INDEX idx_dpr_protocol_solicitation_analysis_car_model_2 ON dpr_protocol_solicitation_analysis_car_model (protocol_base_condition_car_model_id)
;

CREATE INDEX idx_dpr_protocol_solicitation_analysis_car_model_3 ON dpr_protocol_solicitation_analysis_car_model (zm_sales_area_id)
;

CREATE INDEX idx_dpr_protocol_solicitation_analysis_car_model_4 ON dpr_protocol_solicitation_analysis_car_model (dealer_sales_area_id)
;

CREATE INDEX idx_dpr_protocol_solicitation_analysis_car_model_5 ON dpr_protocol_solicitation_analysis_car_model (dealer_id)
;

CREATE INDEX idx_dpr_protocol_solicitation_analysis_car_model_6 ON dpr_protocol_solicitation_analysis_car_model (dealer_person_id)
;

ALTER TABLE dpr_protocol_solicitation_analysis_car_model ADD CONSTRAINT pk_dpr_protocol_solicitation_analysis_car_model PRIMARY KEY (protocol_solicitation_analysis_car_model_id)
;

ALTER TABLE dpr_protocol_solicitation_analysis_car_model ADD CONSTRAINT ak_dpr_protocol_solicitation_analysis_car_model UNIQUE (scoring_group_protocol_base_condition_id,protocol_base_condition_car_model_id)
;

CREATE TRIGGER ti_dpr_protocol_solicitation_analysis_car_model
  BEFORE INSERT
  ON dpr_protocol_solicitation_analysis_car_model
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_solicitation_analysis_car_model
  BEFORE UPDATE
  ON dpr_protocol_solicitation_analysis_car_model
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_solicitation_analysis_data(
 protocol_solicitation_analysis_data_id Integer NOT NULL,
 protocol_solicitation_analysis_kpi_id Integer NOT NULL,
 protocol_solicitation_analysis_car_model_id Integer NOT NULL,
 protocol_solicitation_count Integer NOT NULL,
 manual_protocol_solicitation_count Integer NOT NULL,
 average_requested_discount Numeric(4,2),
 average_approved_discount Numeric(4,2),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dpr_protocol_solicitation_analysis_data_1 CHECK ((manual_protocol_solicitation_count = 0) or
(manual_protocol_solicitation_count > 0 and average_requested_discount is not null and average_approved_discount is not null))
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_solicitation_analysis_data_1 ON dpr_protocol_solicitation_analysis_data (protocol_solicitation_analysis_kpi_id)
;

CREATE INDEX idx_dpr_protocol_solicitation_analysis_data_2 ON dpr_protocol_solicitation_analysis_data (protocol_solicitation_analysis_car_model_id)
;

ALTER TABLE dpr_protocol_solicitation_analysis_data ADD CONSTRAINT pk_dpr_protocol_solicitation_analysis_data PRIMARY KEY (protocol_solicitation_analysis_data_id)
;

ALTER TABLE dpr_protocol_solicitation_analysis_data ADD CONSTRAINT ak_dpr_protocol_solicitation_analysis_data_1 UNIQUE (protocol_solicitation_analysis_kpi_id,protocol_solicitation_analysis_car_model_id)
;

CREATE TRIGGER ti_dpr_protocol_solicitation_analysis_data
  BEFORE INSERT
  ON dpr_protocol_solicitation_analysis_data
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_solicitation_analysis_data
  BEFORE UPDATE
  ON dpr_protocol_solicitation_analysis_data
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_solicitation_analysis_kpi(
 protocol_solicitation_analysis_kpi_id Integer NOT NULL,
 scoring_group_id Integer NOT NULL,
 analysis_period_in_days Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_solicitatioin_analysis_kpi_1 ON dpr_protocol_solicitation_analysis_kpi (scoring_group_id)
;

ALTER TABLE dpr_protocol_solicitation_analysis_kpi ADD CONSTRAINT pk_dpr_protocol_solicitation_analysis_kpi PRIMARY KEY (protocol_solicitation_analysis_kpi_id)
;

ALTER TABLE dpr_protocol_solicitation_analysis_kpi ADD CONSTRAINT ak_dpr_protocol_solicitation_analysis_kpi_1 UNIQUE (scoring_group_id,analysis_period_in_days)
;

CREATE TRIGGER ti_dpr_protocol_solicitation_analysis_kpi
  BEFORE INSERT
  ON dpr_protocol_solicitation_analysis_kpi
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_solicitation_analysis_kpi
  BEFORE UPDATE
  ON dpr_protocol_solicitation_analysis_kpi
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_scoring_group_change_request(
 scoring_group_change_request_id Integer NOT NULL,
 scoring_group_id Integer NOT NULL,
 car_model_set_id Integer NOT NULL,
 state Character(1) NOT NULL
        CONSTRAINT scoring_group_change_request_state_check CHECK (state in ('P', 'E', 'C')),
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

CREATE INDEX idx_dpr_scoring_group_change_request_1 ON dpr_scoring_group_change_request (scoring_group_id)
;

CREATE INDEX idx_dpr_scoring_group_change_request_2 ON dpr_scoring_group_change_request (car_model_set_id)
;

CREATE INDEX idx_dpr_scoring_group_change_request_3 ON dpr_scoring_group_change_request (created_by)
;

CREATE INDEX idx_dpr_scoring_group_change_request_4 ON dpr_scoring_group_change_request (changed_by)
;

ALTER TABLE dpr_scoring_group_change_request ADD CONSTRAINT pk_dpr_scoring_group_change_request PRIMARY KEY (scoring_group_change_request_id)
;

ALTER TABLE dpr_scoring_group_change_request ADD CONSTRAINT ak_dpr_scoring_group_change_request_1 UNIQUE (scoring_group_id,car_model_set_id)
;

CREATE TRIGGER ti_dpr_scoring_group_change_request
  BEFORE INSERT
  ON dpr_scoring_group_change_request
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_scoring_group_change_request
  BEFORE UPDATE
  ON dpr_scoring_group_change_request
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_scoring_group_change_request_car_model(
 scoring_group_change_request_car_model_id Integer NOT NULL,
 scoring_group_change_request_id Integer NOT NULL,
 scoring_group_protocol_type_id Integer NOT NULL,
 car_model_id Integer NOT NULL,
 discount Numeric(4,2) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_scoring_group_change_request_car_model_1 ON dpr_scoring_group_change_request_car_model (scoring_group_change_request_id)
;

CREATE INDEX idx_dpr_scoring_group_change_request_car_model_2 ON dpr_scoring_group_change_request_car_model (scoring_group_protocol_type_id)
;

CREATE INDEX idx_dpr_scoring_group_change_request_car_model_3 ON dpr_scoring_group_change_request_car_model (car_model_id)
;

ALTER TABLE dpr_scoring_group_change_request_car_model ADD CONSTRAINT pk_dpr_scoring_group_change_request_car_model PRIMARY KEY (scoring_group_change_request_car_model_id)
;

ALTER TABLE dpr_scoring_group_change_request_car_model ADD CONSTRAINT ak_dpr_scoring_group_change_request_car_model_1 UNIQUE (scoring_group_change_request_id,scoring_group_protocol_type_id,car_model_id)
;

CREATE TRIGGER ti_dpr_scoring_group_change_request_car_model
  BEFORE INSERT
  ON dpr_scoring_group_change_request_car_model
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_scoring_group_change_request_car_model
  BEFORE UPDATE
  ON dpr_scoring_group_change_request_car_model
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


ALTER TABLE dpr_protocol_solicitation_analysis_car_model ADD CONSTRAINT rel_dpr_protocol_solicitation_analysis_car_model_1 FOREIGN KEY (scoring_group_protocol_base_condition_id) REFERENCES dpr_scoring_group_protocol_base_condition (scoring_group_protocol_base_condition_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_solicitation_analysis_car_model ADD CONSTRAINT rel_dpr_protocol_solicitation_analysis_car_model_2 FOREIGN KEY (protocol_base_condition_car_model_id) REFERENCES dpr_protocol_base_condition_car_model (protocol_base_condition_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_solicitation_analysis_car_model ADD CONSTRAINT rel_dpr_protocol_solicitation_analysis_car_model_3 FOREIGN KEY (zm_sales_area_id) REFERENCES lsy_sales_area (sales_area_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_solicitation_analysis_car_model ADD CONSTRAINT rel_dpr_protocol_solicitation_analysis_car_model_4 FOREIGN KEY (dealer_sales_area_id) REFERENCES lsy_sales_area (sales_area_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_solicitation_analysis_car_model ADD CONSTRAINT rel_dpr_protocol_solicitation_analysis_car_model_5 FOREIGN KEY (dealer_id) REFERENCES dsy_dealer (dealer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_solicitation_analysis_car_model ADD CONSTRAINT rel_dpr_protocol_solicitation_analysis_car_model_6 FOREIGN KEY (dealer_person_id) REFERENCES dsy_dealer_person (dealer_person_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_solicitation_analysis_kpi ADD CONSTRAINT rel_dpr_protocol_solicitatioin_analysis_kpi_1 FOREIGN KEY (scoring_group_id) REFERENCES dpr_scoring_group (scoring_group_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_solicitation_analysis_data ADD CONSTRAINT rel_dpr_protocol_solicitation_analysis_data_1 FOREIGN KEY (protocol_solicitation_analysis_kpi_id) REFERENCES dpr_protocol_solicitation_analysis_kpi (protocol_solicitation_analysis_kpi_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_solicitation_analysis_data ADD CONSTRAINT rel_dpr_protocol_solicitation_analysis_data_2 FOREIGN KEY (protocol_solicitation_analysis_car_model_id) REFERENCES dpr_protocol_solicitation_analysis_car_model (protocol_solicitation_analysis_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_scoring_group_change_request ADD CONSTRAINT rel_dpr_scoring_group_change_request_1 FOREIGN KEY (scoring_group_id) REFERENCES dpr_scoring_group (scoring_group_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_scoring_group_change_request ADD CONSTRAINT rel_dpr_scoring_group_change_request_2 FOREIGN KEY (car_model_set_id) REFERENCES lca_car_model_set (car_model_set_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_scoring_group_change_request ADD CONSTRAINT rel_dpr_scoring_group_change_request_3 FOREIGN KEY (created_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_scoring_group_change_request ADD CONSTRAINT rel_dpr_scoring_group_change_request_4 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_scoring_group_change_request_car_model ADD CONSTRAINT rel_dpr_scoring_group_change_request_car_model_1 FOREIGN KEY (scoring_group_change_request_id) REFERENCES dpr_scoring_group_change_request (scoring_group_change_request_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_scoring_group_change_request_car_model ADD CONSTRAINT rel_dpr_scoring_group_change_request_car_model_2 FOREIGN KEY (scoring_group_protocol_type_id) REFERENCES dpr_scoring_group_protocol_type (scoring_group_protocol_type_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_scoring_group_change_request_car_model ADD CONSTRAINT rel_dpr_scoring_group_change_request_car_model_3 FOREIGN KEY (car_model_id) REFERENCES lca_car_model (car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

