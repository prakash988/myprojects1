/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_sales_analysis_for_grid;
DROP VIEW v_protocol_base_condition_car_model_for_grid;
DROP VIEW v_protocol_request_car_model_version_for_grid;
DROP VIEW v_protocol_car_model_version_for_grid;
DROP VIEW v_protocol_base_condition_car_model_trn_for_grid;
DROP VIEW v_protocol_base_condition_car_model_version_for_grid;
DROP VIEW v_car_model_version_for_grid;

CREATE SEQUENCE s_esy_fpc_technical_data
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_esy_fpc_vehicle_type
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_esy_fpc_commercial_version
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_esy_fpc_commercial_model
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_esy_fpc_vehicle
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_esy_fpc_vehicle_technical_sheet_code
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_esy_fpc_vehicle_opt
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_esy_fpc_vehicle_opt_price
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_esy_fpc_opt_linked_exterior_color
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_esy_fpc_vehicle_exterior_color_code
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_esy_fpc_external_color_type
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_eca_external_commercial_car_model
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_eca_external_commercial_car_model_version
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_eca_external_car_model_serie
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_eca_external_car_model_special_serie
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

ALTER TABLE eca_external_car_model_version ADD car_model_definition_type Character(1) 
        CONSTRAINT car_model_definition_type_check CHECK (car_model_definition_type in ('P', 'F'));
		
begin transaction;

update eca_external_car_model_version
set car_model_definition_type = 'P';

commit;

ALTER TABLE eca_external_car_model_version ALTER COLUMN car_model_definition_type SET NOT NULL; 

ALTER TABLE eca_external_car_model_version ALTER COLUMN car_model_version_name TYPE Character varying(100);
ALTER TABLE eca_external_car_model_version ALTER COLUMN car_body_code TYPE Character varying(10);
ALTER TABLE eca_external_car_model_version ALTER COLUMN car_design_code DROP NOT NULL;
ALTER TABLE eca_external_car_model_version ALTER COLUMN car_engine_code TYPE Character varying(10);
ALTER TABLE eca_external_car_model_version ALTER COLUMN car_gear_box_code TYPE Character varying(10);
ALTER TABLE eca_external_car_model_version ALTER COLUMN car_country_code DROP NOT NULL;
ALTER TABLE eca_external_car_model_version ALTER COLUMN car_customer_segment_code DROP NOT NULL;
ALTER TABLE eca_external_car_model_version ALTER COLUMN car_model_year_code DROP NOT NULL;
ALTER TABLE eca_external_car_model_version ALTER COLUMN car_model_year_version_code DROP NOT NULL;
ALTER TABLE eca_external_car_model_version ALTER COLUMN car_model_year_name DROP NOT NULL;
ALTER TABLE eca_external_car_model_version ALTER COLUMN car_fuel_code TYPE Character varying(10);
ALTER TABLE eca_external_car_model_version ADD commercial_car_model_code Character varying(6);
ALTER TABLE eca_external_car_model_version ADD commercial_car_model_version_code Character varying(6);
ALTER TABLE eca_external_car_model_version ADD car_model_serie_code Character varying(1);
ALTER TABLE eca_external_car_model_version ADD car_model_special_serie_code Character varying(3);

ALTER TABLE eca_external_car_model_version ADD CONSTRAINT check_eca_external_car_model_version_2 CHECK ((car_model_definition_type = 'P' and car_design_code is not null and car_country_code is not null and car_customer_segment_code is not null and car_model_year_code is not null and car_model_year_version_code is not null and car_model_year_name is not null 
                                 and commercial_car_model_code is null and commercial_car_model_version_code is null and car_model_serie_code is null and car_model_special_serie_code is null) or
(car_model_definition_type = 'F' and car_design_code is null and car_country_code is null and car_customer_segment_code is null and car_model_year_code is null and car_model_year_version_code is null and car_model_year_name is null 
                                 and commercial_car_model_code is not null and commercial_car_model_version_code is not null and car_model_serie_code is not null and car_model_special_serie_code is not null));
	
ALTER TABLE eca_external_car_model_version ADD CONSTRAINT check_eca_external_car_model_version_3 CHECK ((car_model_definition_type = 'P' and length(car_body_code) <= 2 and length(car_engine_code) <= 2 and length(car_gear_box_code) <= 1 and length(car_fuel_code) <= 2) or
(car_model_definition_type = 'F'));


ALTER TABLE lsy_external_system_configuration ADD external_language_code Character varying(30);


CREATE TABLE esy_fpc_technical_data(
 fpc_technical_data_id Integer NOT NULL,
 market_id Integer NOT NULL,
 technical_data_type_code Character varying(4) NOT NULL,
 technical_data_code Character varying(10) NOT NULL,
 technical_data_description Character varying(101),
 is_deleted Boolean NOT NULL,
 last_external_system_log_id Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_esy_fpc_technical_data_1 ON esy_fpc_technical_data (market_id)
;

CREATE INDEX idx_esy_fpc_technical_data_2 ON esy_fpc_technical_data (last_external_system_log_id)
;

ALTER TABLE esy_fpc_technical_data ADD CONSTRAINT pk_esy_fpc_technical_data PRIMARY KEY (fpc_technical_data_id)
;

ALTER TABLE esy_fpc_technical_data ADD CONSTRAINT ak_esy_fpc_technical_data_1 UNIQUE (market_id,technical_data_type_code,technical_data_code)
;

CREATE TRIGGER ti_esy_fpc_technical_data
  BEFORE INSERT
  ON esy_fpc_technical_data
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_esy_fpc_technical_data
  BEFORE UPDATE
  ON esy_fpc_technical_data
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE esy_fpc_vehicle_type(
 fpc_vehicle_type_id Integer NOT NULL,
 market_id Integer NOT NULL,
 vehicle_type_code Character varying(2) NOT NULL,
 vehicle_type_description Character varying(101),
 is_deleted Boolean NOT NULL,
 last_external_system_log_id Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_esy_fpc_vehicle_type_1 ON esy_fpc_vehicle_type (market_id)
;

CREATE INDEX idx_esy_fpc_vehicle_type_2 ON esy_fpc_vehicle_type (last_external_system_log_id)
;

ALTER TABLE esy_fpc_vehicle_type ADD CONSTRAINT pk_esy_fpc_vehicle_type PRIMARY KEY (fpc_vehicle_type_id)
;

ALTER TABLE esy_fpc_vehicle_type ADD CONSTRAINT ak_esy_fpc_vehicle_type_1 UNIQUE (market_id,vehicle_type_code)
;

CREATE TRIGGER ti_esy_fpc_vehicle_type
  BEFORE INSERT
  ON esy_fpc_vehicle_type
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_esy_fpc_vehicle_type
  BEFORE UPDATE
  ON esy_fpc_vehicle_type
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE esy_fpc_commercial_version(
 fpc_commercial_version_id Bigint NOT NULL,
 market_mandant_id Integer NOT NULL,
 commercial_model_code Character varying(6) NOT NULL,
 commercial_version_code Character varying(6) NOT NULL,
 commercial_version_description Character varying(101),
 is_deleted Boolean NOT NULL,
 last_external_system_log_id Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_esy_fpc_commercial_version_1 ON esy_fpc_commercial_version (market_mandant_id)
;

CREATE INDEX idx_esy_fpc_commercial_version_2 ON esy_fpc_commercial_version (last_external_system_log_id)
;

ALTER TABLE esy_fpc_commercial_version ADD CONSTRAINT pk_esy_fpc_commercial_version PRIMARY KEY (fpc_commercial_version_id)
;

ALTER TABLE esy_fpc_commercial_version ADD CONSTRAINT ak_esy_fpc_commercial_version_1 UNIQUE (market_mandant_id,commercial_model_code,commercial_version_code)
;

CREATE TRIGGER ti_esy_fpc_commercial_version
  BEFORE INSERT
  ON esy_fpc_commercial_version
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_esy_fpc_commercial_version
  BEFORE UPDATE
  ON esy_fpc_commercial_version
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE esy_fpc_commercial_model(
 fpc_commercial_model_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 commercial_model_code Character varying(6) NOT NULL,
 commercial_model_description Character varying(101),
 vehicle_type_code Character varying(2),
 sort_order Integer,
 limited_series Boolean,
 is_deleted Boolean NOT NULL,
 last_external_system_log_id Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_esy_fpc_commercial_model_1 ON esy_fpc_commercial_model (market_mandant_id)
;

CREATE INDEX idx_esy_fpc_commercial_model_2 ON esy_fpc_commercial_model (last_external_system_log_id)
;

ALTER TABLE esy_fpc_commercial_model ADD CONSTRAINT pk_esy_fpc_commercial_model PRIMARY KEY (fpc_commercial_model_id)
;

ALTER TABLE esy_fpc_commercial_model ADD CONSTRAINT ak_esy_fpc_commercial_model_1 UNIQUE (market_mandant_id,commercial_model_code)
;

CREATE TRIGGER ti_esy_fpc_commercial_model
  BEFORE INSERT
  ON esy_fpc_commercial_model
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_esy_fpc_commercial_model
  BEFORE UPDATE
  ON esy_fpc_commercial_model
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE esy_fpc_vehicle(
 fpc_vehicle_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 bmvss_code Character varying(12) NOT NULL,
 model_code Character varying(3) NOT NULL,
 version_code Character varying(3) NOT NULL,
 serie_code Character varying(1) NOT NULL,
 special_serie_code Character varying(3) NOT NULL,
 descr_vehicle Character varying(201),
 commercial_model_code Character varying(6),
 commercial_version_code Character varying(6),
 vehicle_type_code Character varying(2),
 sort_order Integer,
 hidden Boolean NOT NULL,
 start_date_order Timestamp(3),
 end_date_order Timestamp(3),
 start_date_sales Timestamp(3),
 end_date_sales Timestamp(3),
 fam_prog Character varying(3),
 fam_budget Character varying(1),
 focus Boolean NOT NULL,
 body_car Boolean NOT NULL,
 end_date_valstk Timestamp(3),
 start_date_visibility Timestamp(3),
 end_date_visibility Timestamp(3),
 stock Boolean NOT NULL,
 tablet Boolean NOT NULL,
 is_deleted Boolean NOT NULL,
 last_external_system_log_id Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_esy_fpc_vehicle_1 ON esy_fpc_vehicle (market_mandant_id)
;

CREATE INDEX idx_esy_fpc_vehicle_2 ON esy_fpc_vehicle (last_external_system_log_id)
;

ALTER TABLE esy_fpc_vehicle ADD CONSTRAINT pk_esy_fpc_vehicle PRIMARY KEY (fpc_vehicle_id)
;

ALTER TABLE esy_fpc_vehicle ADD CONSTRAINT ak_esy_fpc_vehicle_1 UNIQUE (market_mandant_id,bmvss_code)
;

CREATE TRIGGER ti_esy_fpc_vehicle
  BEFORE INSERT
  ON esy_fpc_vehicle
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_esy_fpc_vehicle
  BEFORE UPDATE
  ON esy_fpc_vehicle
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE esy_fpc_vehicle_technical_sheet_code(
 fpc_vehicle_technical_sheet_code_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 bmvss_code Character varying(12) NOT NULL,
 technical_data_type_code Character varying(4) NOT NULL,
 technical_data_code Character varying(10) NOT NULL,
 is_deleted Boolean NOT NULL,
 last_external_system_log_id Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_esy_fpc_vehicle_technical_sheet_code_1 ON esy_fpc_vehicle_technical_sheet_code (market_mandant_id)
;

CREATE INDEX idx_esy_fpc_vehicle_technical_sheet_code_2 ON esy_fpc_vehicle_technical_sheet_code (last_external_system_log_id)
;

ALTER TABLE esy_fpc_vehicle_technical_sheet_code ADD CONSTRAINT pk_esy_fpc_vehicle_technical_sheet_code PRIMARY KEY (fpc_vehicle_technical_sheet_code_id)
;

ALTER TABLE esy_fpc_vehicle_technical_sheet_code ADD CONSTRAINT ak_esy_fpc_vehicle_technical_sheet_code_1 UNIQUE (market_mandant_id,bmvss_code,technical_data_type_code,technical_data_code)
;

CREATE TRIGGER ti_esy_fpc_vehicle_technical_sheet_code
  BEFORE INSERT
  ON esy_fpc_vehicle_technical_sheet_code
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_esy_fpc_vehicle_technical_sheet_code
  BEFORE UPDATE
  ON esy_fpc_vehicle_technical_sheet_code
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE esy_fpc_vehicle_opt(
 fpc_vehicle_opt_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 bmvss_code Character varying(12) NOT NULL,
 optional_code Character varying(3) NOT NULL,
 availability_type Character varying(2),
 mandatory Boolean NOT NULL,
 optional_description Character varying(201),
 optional_category_code Character varying(1),
 start_date_order Timestamp(3),
 end_date_order Timestamp(3),
 start_date_sales Timestamp(3),
 end_date_sales Timestamp(3),
 visibility_only_dealer Boolean NOT NULL,
 fam_alternativity Character varying(2),
 grids Boolean NOT NULL,
 ss Boolean NOT NULL,
 start_date_visibility Timestamp(3),
 end_date_visibility Timestamp(3),
 specific_opt Boolean NOT NULL,
 long_descr Boolean NOT NULL,
 opt_relevant_co2_ndec2 Boolean NOT NULL,
 local_mandatory Boolean NOT NULL,
 is_deleted Boolean NOT NULL,
 last_external_system_log_id Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_esy_fpc_vehicle_opt_1 ON esy_fpc_vehicle_opt (market_mandant_id)
;

CREATE INDEX idx_esy_fpc_vehicle_opt_2 ON esy_fpc_vehicle_opt (last_external_system_log_id)
;

ALTER TABLE esy_fpc_vehicle_opt ADD CONSTRAINT pk_esy_fpc_vehicle_opt PRIMARY KEY (fpc_vehicle_opt_id)
;

ALTER TABLE esy_fpc_vehicle_opt ADD CONSTRAINT ak_esy_fpc_vehicle_opt_1 UNIQUE (market_mandant_id,bmvss_code,optional_code)
;

CREATE TRIGGER ti_esy_fpc_vehicle_opt
  BEFORE INSERT
  ON esy_fpc_vehicle_opt
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_esy_fpc_vehicle_opt
  BEFORE UPDATE
  ON esy_fpc_vehicle_opt
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE esy_fpc_vehicle_opt_price(
 fpc_vehicle_opt_price_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 bmvss_code Character varying(12) NOT NULL,
 optional_code Character varying(3) NOT NULL,
 price_lists_categories_code Character varying(2) NOT NULL,
 base_price Numeric(10,2),
 price_turnkey Numeric(10,2),
 define_1 Numeric(10,2),
 define_2 Numeric(10,2),
 define_3 Numeric(10,2),
 define_4 Numeric(10,2),
 define_5 Numeric(10,2),
 define_6 Numeric(10,2),
 define_7 Numeric(10,2),
 define_8 Numeric(10,2),
 dealer_contribution_margin Numeric(6,3),
 is_deleted Boolean NOT NULL,
 last_external_system_log_id Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_esy_fpc_vehicle_opt_price_1 ON esy_fpc_vehicle_opt_price (market_mandant_id)
;

CREATE INDEX idx_esy_fpc_vehicle_opt_price_2 ON esy_fpc_vehicle_opt_price (last_external_system_log_id)
;

ALTER TABLE esy_fpc_vehicle_opt_price ADD CONSTRAINT pk_esy_fpc_vehicle_opt_price PRIMARY KEY (fpc_vehicle_opt_price_id)
;

ALTER TABLE esy_fpc_vehicle_opt_price ADD CONSTRAINT ak_esy_fpc_vehicle_opt_price_1 UNIQUE (market_mandant_id,bmvss_code,optional_code,price_lists_categories_code)
;

CREATE TRIGGER ti_esy_fpc_vehicle_opt_price
  BEFORE INSERT
  ON esy_fpc_vehicle_opt_price
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_esy_fpc_vehicle_opt_price
  BEFORE UPDATE
  ON esy_fpc_vehicle_opt_price
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE esy_fpc_opt_linked_exterior_color(
 fpc_opt_linked_exterior_color_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 bmvss_code Character varying(12) NOT NULL,
 optional_linked_code Character varying(3) NOT NULL,
 exterior_color_code Character varying(3),
 is_deleted Boolean NOT NULL,
 last_external_system_log_id Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_esy_fpc_opt_linked_exterior_color_1 ON esy_fpc_opt_linked_exterior_color (market_mandant_id)
;

CREATE INDEX idx_esy_fpc_opt_linked_exterior_color_2 ON esy_fpc_opt_linked_exterior_color (last_external_system_log_id)
;

ALTER TABLE esy_fpc_opt_linked_exterior_color ADD CONSTRAINT pk_esy_fpc_opt_linked_exterior_color PRIMARY KEY (fpc_opt_linked_exterior_color_id)
;

ALTER TABLE esy_fpc_opt_linked_exterior_color ADD CONSTRAINT ak_esy_fpc_opt_linked_exterior_color_1 UNIQUE (market_mandant_id,bmvss_code,optional_linked_code)
;

CREATE TRIGGER ti_esy_fpc_opt_linked_exterior_color
  BEFORE INSERT
  ON esy_fpc_opt_linked_exterior_color
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_esy_fpc_opt_linked_exterior_color
  BEFORE UPDATE
  ON esy_fpc_opt_linked_exterior_color
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE esy_fpc_vehicle_exterior_color_code(
 fpc_vehicle_exterior_color_code_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 bmvss_code Character varying(12) NOT NULL,
 exterior_color_code Character varying(3) NOT NULL,
 exterior_color_description Character varying(201),
 color_type_code Character varying(1),
 code_category_ext_color Character varying(3),
 is_deleted Boolean NOT NULL,
 last_external_system_log_id Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_esy_fpc_vehicle_exterior_color_code_1 ON esy_fpc_vehicle_exterior_color_code (market_mandant_id)
;

CREATE INDEX idx_esy_fpc_vehicle_exterior_color_code_2 ON esy_fpc_vehicle_exterior_color_code (last_external_system_log_id)
;

ALTER TABLE esy_fpc_vehicle_exterior_color_code ADD CONSTRAINT pk_esy_fpc_vehicle_exterior_color_code PRIMARY KEY (fpc_vehicle_exterior_color_code_id)
;

ALTER TABLE esy_fpc_vehicle_exterior_color_code ADD CONSTRAINT ak_esy_fpc_vehicle_exterior_color_code_1 UNIQUE (market_mandant_id,bmvss_code,exterior_color_code)
;

CREATE TRIGGER ti_esy_fpc_vehicle_exterior_color_code
  BEFORE INSERT
  ON esy_fpc_vehicle_exterior_color_code
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_esy_fpc_vehicle_exterior_color_code
  BEFORE UPDATE
  ON esy_fpc_vehicle_exterior_color_code
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE esy_fpc_external_color_type(
 fpc_external_color_type_id Integer NOT NULL,
 market_id Integer NOT NULL,
 external_color_type_code Character varying(3) NOT NULL,
 external_color_type_description Character varying(50),
 is_deleted Boolean NOT NULL,
 last_external_system_log_id Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_esy_fpc_external_color_type_1 ON esy_fpc_external_color_type (market_id)
;

CREATE INDEX idx_esy_fpc_external_color_type_2 ON esy_fpc_external_color_type (last_external_system_log_id)
;

ALTER TABLE esy_fpc_external_color_type ADD CONSTRAINT pk_esy_fpc_external_color_type PRIMARY KEY (fpc_external_color_type_id)
;

ALTER TABLE esy_fpc_external_color_type ADD CONSTRAINT ak_esy_fpc_external_color_type_1 UNIQUE (market_id,external_color_type_code)
;

CREATE TRIGGER ti_esy_fpc_external_color_type
  BEFORE INSERT
  ON esy_fpc_external_color_type
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_esy_fpc_external_color_type
  BEFORE UPDATE
  ON esy_fpc_external_color_type
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE eca_external_commercial_car_model(
 external_commercial_car_model_id Integer NOT NULL,
 external_car_line_id Integer NOT NULL,
 commercial_car_model_code Character varying(6) NOT NULL,
 commercial_car_model_name Character varying(100) NOT NULL,
 state Character(1) NOT NULL
        CONSTRAINT car_model_attribute_state_check CHECK (state in ('0', '1', '2', '3')),
 sort_order Integer NOT NULL,
 import_date Timestamp(3) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_eca_external_commercial_car_model_1 ON eca_external_commercial_car_model (external_car_line_id)
;

ALTER TABLE eca_external_commercial_car_model ADD CONSTRAINT pk_eca_external_commercial_car_model PRIMARY KEY (external_commercial_car_model_id)
;

ALTER TABLE eca_external_commercial_car_model ADD CONSTRAINT ak_eca_external_commercial_car_model_1 UNIQUE (external_car_line_id,commercial_car_model_code)
;

CREATE TRIGGER ti_eca_external_commercial_car_model
  BEFORE INSERT
  ON eca_external_commercial_car_model
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_eca_external_commercial_car_model
  BEFORE UPDATE
  ON eca_external_commercial_car_model
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE eca_external_commercial_car_model_version(
 external_commercial_car_model_version_id Integer NOT NULL,
 external_car_line_id Integer NOT NULL,
 commercial_car_model_version_code Character varying(6) NOT NULL,
 commercial_car_model_version_name Character varying(100) NOT NULL,
 state Character(1) NOT NULL
        CONSTRAINT car_model_attribute_state_check CHECK (state in ('0', '1', '2', '3')),
 sort_order Integer NOT NULL,
 import_date Timestamp(3) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_eca_external_commercial_car_model_version_1 ON eca_external_commercial_car_model_version (external_car_line_id)
;

ALTER TABLE eca_external_commercial_car_model_version ADD CONSTRAINT pk_eca_external_commercial_car_model_version PRIMARY KEY (external_commercial_car_model_version_id)
;

ALTER TABLE eca_external_commercial_car_model_version ADD CONSTRAINT ak_eca_external_commercial_car_model_version_1 UNIQUE (external_car_line_id,commercial_car_model_version_code)
;

CREATE TRIGGER ti_eca_external_commercial_car_model_version
  BEFORE INSERT
  ON eca_external_commercial_car_model_version
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_eca_external_commercial_car_model_version
  BEFORE UPDATE
  ON eca_external_commercial_car_model_version
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE eca_external_car_model_serie(
 external_car_model_serie_id Integer NOT NULL,
 external_car_line_id Integer NOT NULL,
 car_model_serie_code Character varying(1) NOT NULL,
 car_model_serie_name Character varying(100) NOT NULL,
 state Character(1) NOT NULL
        CONSTRAINT car_model_attribute_state_check CHECK (state in ('0', '1', '2', '3')),
 sort_order Integer NOT NULL,
 import_date Timestamp(3) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_eca_external_car_model_serie_1 ON eca_external_car_model_serie (external_car_line_id)
;

ALTER TABLE eca_external_car_model_serie ADD CONSTRAINT pk_eca_external_car_model_serie PRIMARY KEY (external_car_model_serie_id)
;

ALTER TABLE eca_external_car_model_serie ADD CONSTRAINT ak_eca_external_car_model_serie_1 UNIQUE (external_car_line_id,car_model_serie_code)
;

CREATE TRIGGER ti_eca_external_car_model_serie
  BEFORE INSERT
  ON eca_external_car_model_serie
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_eca_external_car_model_serie
  BEFORE UPDATE
  ON eca_external_car_model_serie
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE eca_external_car_model_special_serie(
 external_car_model_special_serie_id Integer NOT NULL,
 external_car_line_id Integer NOT NULL,
 car_model_special_serie_code Character varying(3) NOT NULL,
 car_model_special_serie_name Character varying(100) NOT NULL,
 state Character(1) NOT NULL
        CONSTRAINT car_model_attribute_state_check CHECK (state in ('0', '1', '2', '3')),
 sort_order Integer NOT NULL,
 import_date Timestamp(3) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_eca_external_car_model_special_serie_1 ON eca_external_car_model_special_serie (external_car_line_id)
;

ALTER TABLE eca_external_car_model_special_serie ADD CONSTRAINT pk_eca_external_car_model_special_serie PRIMARY KEY (external_car_model_special_serie_id)
;

ALTER TABLE eca_external_car_model_special_serie ADD CONSTRAINT ak_eca_external_car_model_special_serie_1 UNIQUE (external_car_line_id,car_model_special_serie_code)
;

CREATE TRIGGER ti_eca_external_car_model_special_serie
  BEFORE INSERT
  ON eca_external_car_model_special_serie
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_eca_external_car_model_special_serie
  BEFORE UPDATE
  ON eca_external_car_model_special_serie
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


ALTER TABLE eca_external_car_body
  ALTER COLUMN car_body_code TYPE Character varying(10)
;


ALTER TABLE eca_external_car_engine
  ALTER COLUMN car_engine_code TYPE Character varying(10)
;


ALTER TABLE eca_external_car_gear_box
  ALTER COLUMN car_gear_box_code TYPE Character varying(10)
;


ALTER TABLE eca_external_car_fuel
  ALTER COLUMN car_fuel_code TYPE Character varying(10)
;


ALTER TABLE esy_fpc_technical_data ADD CONSTRAINT rel_esy_fpc_technical_data_1 FOREIGN KEY (market_id) REFERENCES lsy_market (market_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_fpc_vehicle_type ADD CONSTRAINT rel_esy_fpc_vehicle_type_1 FOREIGN KEY (market_id) REFERENCES lsy_market (market_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_fpc_technical_data ADD CONSTRAINT rel_esy_fpc_technical_data_2 FOREIGN KEY (last_external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_fpc_vehicle_type ADD CONSTRAINT rel_esy_fpc_vehicle_type_2 FOREIGN KEY (last_external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_fpc_commercial_version ADD CONSTRAINT rel_esy_fpc_commercial_version_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_fpc_commercial_version ADD CONSTRAINT rel_esy_fpc_commercial_version_2 FOREIGN KEY (last_external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_fpc_commercial_model ADD CONSTRAINT rel_esy_fpc_commercial_model_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_fpc_commercial_model ADD CONSTRAINT rel_esy_fpc_commercial_model_2 FOREIGN KEY (last_external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_fpc_vehicle ADD CONSTRAINT rel_esy_fpc_vehicle_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_fpc_vehicle ADD CONSTRAINT rel_esy_fpc_vehicle_2 FOREIGN KEY (last_external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_fpc_vehicle_technical_sheet_code ADD CONSTRAINT rel_esy_fpc_vehicle_technical_sheet_code_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_fpc_vehicle_technical_sheet_code ADD CONSTRAINT rel_esy_fpc_vehicle_technical_sheet_code_2 FOREIGN KEY (last_external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_fpc_vehicle_opt ADD CONSTRAINT rel_esy_fpc_vehicle_opt_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_fpc_vehicle_opt ADD CONSTRAINT rel_esy_fpc_vehicle_opt_2 FOREIGN KEY (last_external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_fpc_vehicle_opt_price ADD CONSTRAINT rel_esy_fpc_vehicle_opt_price_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_fpc_vehicle_opt_price ADD CONSTRAINT rel_esy_fpc_vehicle_opt_price_2 FOREIGN KEY (last_external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_fpc_opt_linked_exterior_color ADD CONSTRAINT rel_esy_fpc_opt_linked_exterior_color_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_fpc_opt_linked_exterior_color ADD CONSTRAINT rel_esy_fpc_opt_linked_exterior_color_2 FOREIGN KEY (last_external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_fpc_vehicle_exterior_color_code ADD CONSTRAINT rel_esy_fpc_vehicle_exterior_color_code_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_fpc_vehicle_exterior_color_code ADD CONSTRAINT rel_esy_fpc_vehicle_exterior_color_code_2 FOREIGN KEY (last_external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_fpc_external_color_type ADD CONSTRAINT rel_esy_fpc_external_color_type_1 FOREIGN KEY (market_id) REFERENCES lsy_market (market_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_fpc_external_color_type ADD CONSTRAINT rel_esy_fpc_external_color_type_2 FOREIGN KEY (last_external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE eca_external_commercial_car_model ADD CONSTRAINT rel_eca_external_commercial_car_model_1 FOREIGN KEY (external_car_line_id) REFERENCES eca_external_car_line (external_car_line_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE eca_external_commercial_car_model_version ADD CONSTRAINT rel_eca_external_commercial_car_model_version_1 FOREIGN KEY (external_car_line_id) REFERENCES eca_external_car_line (external_car_line_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE eca_external_car_model_serie ADD CONSTRAINT rel_eca_external_car_model_serie_1 FOREIGN KEY (external_car_line_id) REFERENCES eca_external_car_line (external_car_line_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE eca_external_car_model_special_serie ADD CONSTRAINT rel_eca_external_car_model_special_serie_1 FOREIGN KEY (external_car_line_id) REFERENCES eca_external_car_line (external_car_line_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;


CREATE VIEW v_car_model_version_for_grid
 AS
select
  cmv.car_model_version_id as car_model_version_id,
  cmv.car_model_id as car_model_id,
  cmv.car_model_trn_id as car_model_trn_id,  
  ecmv.external_car_model_version_id as external_car_model_version_id,   
  ecmv.car_model_version_code as car_model_version_code,
  ecmv.car_model_version_name as car_model_version_name,
  ecmv.state as state,  
  ecmv.is_significant as is_significant,
  case when coalesce(cm.default_car_model_version_id, cmt.default_car_model_version_id) = cmv.car_model_version_id then true else false end as is_default_version,
  ecmv.car_line_code as car_line_code,
  ecmv.car_body_code as car_body_code,
  ecmv.car_design_code as car_design_code,
  ecmv.car_engine_code as car_engine_code,
  ecmv.car_gear_box_code as car_gear_box_code,
  ecmv.car_country_code as car_country_code,
  ecmv.car_customer_segment_code as car_customer_segment_code,
  ecmv.car_model_year_code as car_model_year_code,
  ecmv.car_model_year_version_code as car_model_year_version_code,
  ecmv.car_utilization_code as car_utilization_code,
  ecmv.car_fuel_code as car_fuel_code,
  ecmv.car_tax_code as car_tax_code,
  cmv.sort_order as sort_order
  
from lca_car_model_version cmv
     join eca_external_car_model_version ecmv on (ecmv.external_car_model_version_id = cmv.external_car_model_version_id)
     left outer join lca_car_model cm on (cm.car_model_id = cmv.car_model_id)
     left outer join lca_car_model_trn cmt on (cmt.car_model_trn_id = cmv.car_model_trn_id)     
;

CREATE VIEW v_protocol_base_condition_car_model_trn_for_grid
 AS
select 
    pbccmt.protocol_base_condition_car_model_trn_id as protocol_base_condition_car_model_trn_id,
    coalesce(pbccm.protocol_base_condition_id, pbccmt.protocol_base_condition_id) as protocol_base_condition_id,
    pbccm.protocol_base_condition_car_model_id as protocol_base_condition_car_model_id,
    pbccmt.transaction_id as transaction_id,
    cm.car_model_id as car_model_id,
    cm.car_model_code as car_model_code,
    cm.car_model_name as car_model_name,
    pbccmt.default_discount as default_discount,
    pbccmt.default_dealer_rest_margin as default_dealer_rest_margin,
    pbccmt.default_dealer_rest_margin_amount as default_dealer_rest_margin_amount,
    dcmv.car_model_version_id as default_car_model_version_id,
    ecmv.car_model_version_code as default_car_model_version_code,  
    ecmv.car_model_version_name as default_car_model_version_name,
    pbccmt.is_deleted as is_deleted,
    pbccmt.original_change_date as original_change_date

from    dpr_protocol_base_condition_car_model_trn pbccmt
        left join dpr_protocol_base_condition_car_model pbccm on (pbccm.protocol_base_condition_car_model_id = pbccmt.protocol_base_condition_car_model_id)
        left outer join lca_car_model cm on (cm.car_model_id = coalesce(pbccmt.car_model_id, pbccm.car_model_id))
        left outer join lca_car_model_version dcmv on (dcmv.car_model_version_id = coalesce(pbccmt.default_car_model_version_id, cm.default_car_model_version_id))
        left outer join eca_external_car_model_version ecmv on (ecmv.external_car_model_version_id = dcmv.external_car_model_version_id)
;


CREATE VIEW v_protocol_base_condition_car_model_version_for_grid
 AS
select
  cmv.car_model_version_id as car_model_version_id,
  pbccm.protocol_base_condition_car_model_id as protocol_base_condition_car_model_id, 
  cmv.car_model_id as car_model_id,
  cmv.external_car_model_version_id as external_car_model_version_id,   
  cmv.car_model_version_code as car_model_version_code,
  cmv.car_model_version_name as car_model_version_name,
  cmv.state as state,  
  cmv.is_significant as is_significant,
  case when pbccm.default_car_model_version_id is null then cmv.is_default_version 
       when pbccm.default_car_model_version_id = cmv.car_model_version_id then true 
       else false 
  end as is_default_version,
  cmv.car_line_code as car_line_code,
  cmv.car_body_code as car_body_code,
  cmv.car_design_code as car_design_code,
  cmv.car_engine_code as car_engine_code,
  cmv.car_gear_box_code as car_gear_box_code,
  cmv.car_country_code as car_country_code,
  cmv.car_customer_segment_code as car_customer_segment_code,
  cmv.car_model_year_code as car_model_year_code,
  cmv.car_model_year_version_code as car_model_year_version_code,
  cmv.car_utilization_code as car_utilization_code,
  cmv.car_fuel_code as car_fuel_code,
  cmv.car_tax_code as car_tax_code,
  cmv.sort_order as sort_order
  
from dpr_protocol_base_condition_car_model pbccm
     join v_car_model_version_for_grid cmv on (cmv.car_model_id = pbccm.car_model_id)
     
;


CREATE VIEW v_protocol_base_condition_car_model_for_grid
 AS
select 
  pbccm.protocol_base_condition_car_model_id as protocol_base_condition_car_model_id,
  pbccm.protocol_base_condition_id as protocol_base_condition_id,
  cm.car_model_id as car_model_id,
  cm.car_model_code as car_model_code,
  cm.car_model_name as car_model_name,
  coalesce(pbccm.default_discount, pbccmb.dependent_value_from) as default_discount,
  coalesce(pbccm.default_dealer_rest_margin, pbccmb.dealer_rest_margin) as default_dealer_rest_margin,
  coalesce(pbccm.default_dealer_rest_margin_amount, pbccmb.dealer_rest_margin_amount) as default_dealer_rest_margin_amount,
  dcmv.car_model_version_id as default_car_model_version_id,
  ecmv.car_model_version_code as default_car_model_version_code,  
  ecmv.car_model_version_name as default_car_model_version_name, 
  pbccm.sort_order as sort_order,
  pbccm.change_date as change_date
  
from dpr_protocol_base_condition_car_model pbccm
     join lca_car_model cm on (cm.car_model_id = pbccm.car_model_id)
     left outer join dpr_protocol_base_condition_car_model_bonus pbccmb on (pbccmb.protocol_base_condition_car_model_id = pbccm.protocol_base_condition_car_model_id and pbccmb.is_default = true)
     left outer join lca_car_model_version dcmv on (dcmv.car_model_version_id = coalesce(pbccm.default_car_model_version_id, cm.default_car_model_version_id))
     left outer join eca_external_car_model_version ecmv on (ecmv.external_car_model_version_id = dcmv.external_car_model_version_id)
where pbccm.protocol_id is null    

;


CREATE VIEW v_protocol_car_model_version_for_grid
 AS
select
  pcmv.protocol_car_model_version_id as protocol_car_model_version_id,
  pcmv.protocol_car_model_id as protocol_car_model_id,   
  cmv.car_model_version_id as car_model_version_id,
  cmv.car_model_version_code as car_model_version_code,
  cmv.car_model_version_name as car_model_version_name,
  cmv.state as state,  
  cmv.is_significant as is_significant,  
  cmv.car_line_code as car_line_code,
  cmv.car_body_code as car_body_code,
  cmv.car_design_code as car_design_code,
  cmv.car_engine_code as car_engine_code,
  cmv.car_gear_box_code as car_gear_box_code,
  cmv.car_country_code as car_country_code,
  cmv.car_customer_segment_code as car_customer_segment_code,
  cmv.car_model_year_code as car_model_year_code,
  cmv.car_model_year_version_code as car_model_year_version_code,
  cmv.car_utilization_code as car_utilization_code,
  cmv.car_fuel_code as car_fuel_code,
  cmv.car_tax_code as car_tax_code,
  cmv.sort_order as sort_order,
  pcmv.is_selected as is_selected,
  pcmv.car_count as car_count,
  case when pscmv.profitability_study_car_model_version_id is null then null 
       else (select count(*) from dpr_profitability_study_car_model_version_option pscmvo where pscmvo.profitability_study_car_model_version_id = pscmv.profitability_study_car_model_version_id) 
  end as profitability_study_option_count,
  case when pscmv.profitability_study_car_model_version_id is null then null 
       else (select string_agg(ecmo.car_model_option_code, ', ' order by ecmo.car_model_option_code) 
			 from dpr_profitability_study_car_model_version_option pscmvo
			      join eca_external_car_model_option ecmo on (ecmo.external_car_model_option_id = pscmvo.external_car_model_option_id)
			 where pscmvo.profitability_study_car_model_version_id = pscmv.external_car_model_version_id) 
  end as profitability_study_option_codes,
  pcmv.change_date as protocol_car_model_version_change_date    
  
from dpr_protocol_car_model_version pcmv
     join dpr_protocol_car_model pcm on (pcm.protocol_car_model_id = pcmv.protocol_car_model_id)
     join v_car_model_version_for_grid cmv on (cmv.car_model_version_id = pcmv.car_model_version_id)
     left outer join dpr_profitability_study_car_model_version pscmv on (pscmv.profitability_study_car_model_id = pcm.profitability_study_car_model_id and pscmv.external_car_model_version_id = cmv.external_car_model_version_id)
     
;



CREATE VIEW v_protocol_request_car_model_version_for_grid
 AS
select
  prcmv.protocol_request_car_model_version_id as protocol_request_car_model_version_id,
  prcmv.protocol_request_car_model_id as protocol_request_car_model_id,   
  cmv.car_model_version_id as car_model_version_id,
  cmv.car_model_version_code as car_model_version_code,
  cmv.car_model_version_name as car_model_version_name,
  cmv.state as state,  
  cmv.is_significant as is_significant,
  cmv.car_line_code as car_line_code,
  cmv.car_body_code as car_body_code,
  cmv.car_design_code as car_design_code,
  cmv.car_engine_code as car_engine_code,
  cmv.car_gear_box_code as car_gear_box_code,
  cmv.car_country_code as car_country_code,
  cmv.car_customer_segment_code as car_customer_segment_code,
  cmv.car_model_year_code as car_model_year_code,
  cmv.car_model_year_version_code as car_model_year_version_code,
  cmv.car_utilization_code as car_utilization_code,
  cmv.car_fuel_code as car_fuel_code,
  cmv.car_tax_code as car_tax_code,
  cmv.sort_order as sort_order,
  prcmv.is_selected as is_selected,
  prcmv.car_count as car_count,
  case when pscmv.profitability_study_car_model_version_id is null then null 
       else (select count(*) from dpr_profitability_study_car_model_version_option pscmvo where pscmvo.profitability_study_car_model_version_id = pscmv.profitability_study_car_model_version_id) 
  end as profitability_study_option_count,
  case when pscmv.profitability_study_car_model_version_id is null then null 
       else (select string_agg(ecmo.car_model_option_code, ', ' order by ecmo.car_model_option_code) 
             from dpr_profitability_study_car_model_version_option pscmvo
                  join eca_external_car_model_option ecmo on (ecmo.external_car_model_option_id = pscmvo.external_car_model_option_id)
             where pscmvo.profitability_study_car_model_version_id = pscmv.profitability_study_car_model_version_id) 
  end as profitability_study_option_codes,
  prcmv.change_date as protocol_request_car_model_version_change_date    
  
from dpr_protocol_request_car_model_version prcmv
     join dpr_protocol_request_car_model prcm on (prcm.protocol_request_car_model_id = prcmv.protocol_request_car_model_id)
     join v_car_model_version_for_grid cmv on (cmv.car_model_version_id = prcmv.car_model_version_id)
     left outer join dpr_profitability_study_car_model_version pscmv on (pscmv.profitability_study_car_model_id = prcm.profitability_study_car_model_id and pscmv.external_car_model_version_id = cmv.external_car_model_version_id)
     
;

CREATE VIEW v_sales_analysis_for_grid
 AS
select
  s.sale_id as sale_id,
  mm.market_id as market_id, 
  mm.mandant_id as mandant_id,  
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,
  s.customer_id as customer_id,
  s.leaser_customer_id as leaser_customer_id,
  s.protocol_id as protocol_id,
  s.protocol_car_model_id as protocol_car_model_id,
  s.dealer_id as dealer_id,
  case when s.deal_number is null then 'Indirect' else 'Direct' end as sales_type,
  case when s.deal_number is not null or pc.promo_code_id is not null then true else false end as is_b2b_sale,
  s.order_number as order_number,
  s.leaser_order_number as leaser_order_number,
  s.order_date as order_date,
  s.protocol_code as protocol_code,
  s.dealer_number as dealer_number,
  s.promo_code_1 as promo_code_1,   
  case when s.deal_number is null then
    case when exists (select 1 from dpr_promo_code pc  
                    where pc.market_mandant_id = s.market_mandant_id and pc.promo_code = s.promo_code_1) then true else false 
    end
  else
    case when exists (select 1 from dpr_protocol_promo_code ppc 
                                  join dpr_promo_code pc on (pc.promo_code_id = ppc.promo_code_id) 
                    where ppc.protocol_id = s.protocol_id and pc.promo_code = s.promo_code_1) then true else false 
    end
  end as is_promo_code_1_matching,
  s.promo_code_2 as promo_code_2,    
  s.c1st_channel as c1st_channel,
  s.channel as channel,
  s.sub_channel as sub_channel,
  s.sub_sub_channel as sub_sub_channel,
  s.deal_number as deal_number,     
  s.deal_line_number as deal_line_number,
  s.deal_line_ident as deal_line_ident,
  s.buyback_type as buyback_type,
  s.buyback_type_name as buyback_type_name,     
  s.fleet_code as fleet_code,
  s.payment_method_code as payment_method_code,
  s.promotional_operation_1 as promotional_operation_1,
  s.promotional_operation_2 as promotional_operation_2,
  s.promotional_operation_3 as promotional_operation_3,
  s.promotional_operation_4 as promotional_operation_4,
  s.promotional_operation_5 as promotional_operation_5,
  s.financing_company_code as financing_company_code,
  s.net_price_without_taxes as net_price_without_taxes,
  s.net_price_including_taxes as net_price_including_taxes,
  s.price_without_taxes as price_without_taxes,
  s.price_including_taxes as price_including_taxes,
  s.b2b_discount as b2b_discount,
  s.b2b_discount_without_taxes as b2b_discount_without_taxes,
  s.b2b_discount_including_taxes as b2b_discount_including_taxes,
  s.global_discount as global_discount,
  s.global_discount_without_taxes as global_discount_without_taxes,
  s.global_discount_including_taxes as global_discount_including_taxes,
  s.benefits as benefits, 
  s.car_discount as car_discount,
  s.catalogue_price as catalogue_price,  
  s.catalogue_price_including_vat as catalogue_price_including_vat,
  s.invoice_amount as invoice_amount,  
  s.invoice_amount_including_vat as invoice_amount_including_vat,   
  (select sum(scmo.catalogue_price) from dsa_sale_car_model_option scmo where scmo.sale_id = s.sale_id) as option_catalogue_price,
  (select sum(scmo.invoice_amount) from dsa_sale_car_model_option scmo where scmo.sale_id = s.sale_id) as option_invoice_amount,
  (select count(*) from dsa_sale_car_model_option scmo where scmo.sale_id = s.sale_id) as option_count,
  s.car as car,
  s.caf as caf,
  s.vin as vin,
  s.vehicle_status as vehicle_status,
  s.car_model_version_code as car_model_version_code,
  s.registration_number as registration_number,
  s.registration_date as registration_date,  
  s.production_date as production_date,
  s.sales_date as sales_date,
  s.sales_cancellation_date as sales_cancellation_date,
  s.announced_delivery_date as announced_delivery_date,
  s.expected_delivery_date as expected_delivery_date,
  s.deal_create_date as deal_create_date,
  s.warranty_valid_since as warranty_valid_since,

  ecmv.car_model_version_name as car_model_version_name,
  ecmv.car_line_code as car_line_code,
  ecl.car_line_name as car_line_name,
  ecmv.car_body_code as car_body_code,
  ecmv.car_design_code as car_design_code,
  ecmv.car_engine_code as car_engine_code,
  ecmv.car_gear_box_code as car_gear_box_code,
  ecmv.car_country_code as car_country_code,
  ecmv.car_customer_segment_code as car_customer_segment_code,
  ecmv.car_model_year_code as car_model_year_code,
  ecmv.car_utilization_code as car_utilization_code,
  ecmv.car_fuel_code as car_fuel_code,
                
  s.arcad_actor_code as arcad_actor_code,
  s.c1st_customer_ident as c1st_customer_ident,
  s.business_customer_number as business_customer_number,
  s.salesman_ident as salesman_ident,
  s.countermark as countermark,
  s.tenant_type as tenant_type,

  s.contact_company_name as contact_company_name,
  s.contact_tva as contact_tva,          
  case when s.contact_customer_id is not null then true else false end as is_contact_customer_exists,
  s.contact_customer_id as contact_customer_id, 
  cc.customer_code as contact_customer_code,
  cc.customer_legal_name as contact_customer_legal_name,
  case when s.contact_protocol_id is not null then true else false end as is_contact_protocol_exists,
  s.contact_protocol_id as contact_protocol_id, 
  cp.protocol_code as contact_protocol_code,
  cpt.protocol_type_name as contact_protocol_type_name,
  case when s.protocol_id = cp.protocol_id then true else false end as is_contact_protocol_matches,
  case when s.contact_protocol_car_model_id is not null then true else false end as is_contact_protocol_car_model_exists,

  s.r_contact_company_name as r_contact_company_name,
  s.r_contact_tva as r_contact_tva,
  case when s.r_contact_customer_id is not null then true else false end as is_r_contact_customer_exists,
  s.r_contact_customer_id as r_contact_customer_id, 
  rcc.customer_code as r_contact_customer_code,
  rcc.customer_legal_name as r_contact_customer_legal_name,
  case when s.r_contact_protocol_id is not null then true else false end as is_r_contact_protocol_exists,
  s.r_contact_protocol_id as r_contact_protocol_id, 
  rcp.protocol_code as r_contact_protocol_code,
  rcpt.protocol_type_name as r_contact_protocol_type_name,
  case when s.protocol_id = rcp.protocol_id then true else false end as is_r_contact_protocol_matches,
  case when s.r_contact_protocol_car_model_id is not null then true else false end as is_r_contact_protocol_car_model_exists,

  s.direct_customer_rrdi as direct_customer_rrdi,
  case when s.direct_customer_id is not null then true else false end as is_direct_customer_exists,
  s.direct_customer_id as direct_customer_id, 
  dc.customer_code as direct_customer_code,
  dc.customer_legal_name as direct_customer_legal_name,
  case when s.direct_protocol_id is not null then true else false end as is_direct_protocol_exists,
  s.direct_protocol_id as direct_protocol_id, 
  dp.protocol_code as direct_protocol_code,
  dpt.protocol_type_name as direct_protocol_type_name,
  case when s.protocol_id = dp.protocol_id then true else false end as is_direct_protocol_matches,
  case when s.direct_protocol_car_model_id is not null then true else false end as is_direct_protocol_car_model_exists,

  s.direct_leaser_customer_rrdi as direct_leaser_customer_rrdi,
  case when s.direct_leaser_customer_id is not null then true else false end as is_direct_leaser_customer_exists,
  s.direct_leaser_customer_id as direct_leaser_customer_id, 
  dlc.customer_code as direct_leaser_customer_code,
  dlc.customer_legal_name as direct_leaser_customer_legal_name,
  case when s.direct_leaser_protocol_id is not null then true else false end as is_direct_leaser_protocol_exists,
  s.direct_leaser_protocol_id as direct_leaser_protocol_id, 
  dlp.protocol_code as direct_leaser_protocol_code,
  dlpt.protocol_type_name as direct_leaser_protocol_type_name,
  case when s.protocol_id = dlp.protocol_id then true else false end as is_direct_leaser_protocol_matches,
  case when s.direct_leaser_protocol_car_model_id is not null then true else false end as is_direct_leaser_protocol_car_model_exists,

  s.subscriber_direct_customer_rrdi as subscriber_direct_customer_rrdi,
  case when s.subscriber_direct_customer_id is not null then true else false end as is_subscriber_direct_customer_exists,
  s.subscriber_direct_customer_id as subscriber_direct_customer_id, 
  sdc.customer_code as subscriber_direct_customer_code,
  sdc.customer_legal_name as subscriber_direct_customer_legal_name,
  case when s.subscriber_direct_protocol_id is not null then true else false end as is_subscriber_direct_protocol_exists,
  s.subscriber_direct_protocol_id as subscriber_direct_protocol_id, 
  sdp.protocol_code as subscriber_direct_protocol_code,
  sdpt.protocol_type_name as subscriber_direct_protocol_type_name,
  case when s.protocol_id = sdp.protocol_id then true else false end as is_subscriber_direct_protocol_matches,
  case when s.subscriber_direct_protocol_car_model_id is not null then true else false end as is_subscriber_direct_protocol_car_model_exists,
  
  case when s.direct_customer_rrdi = s.subscriber_direct_customer_rrdi then true else false end as subscriber_direct_is_customer,
  case when s.direct_leaser_customer_rrdi = s.subscriber_direct_customer_rrdi then true else false end as subscriber_direct_is_leaser

from dsa_sale s
     join lsy_market_mandant mm on (mm.market_mandant_id = s.market_mandant_id)  
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)  
     left outer join dpr_promo_code pc on (pc.market_mandant_id = s.market_mandant_id and pc.promo_code = s.promo_code_1 and s.order_date between pc.valid_since and pc.valid_until)
     left outer join eca_external_car_model_version ecmv on (ecmv.market_mandant_id = s.market_mandant_id and ecmv.car_model_version_code = s.car_model_version_code)
     left outer join eca_external_car_line ecl on (ecl.market_mandant_id = ecmv.market_mandant_id and ecl.car_line_code = ecmv.car_line_code)
     left outer join dcu_customer cc on (cc.customer_id = s.contact_customer_id)
     left outer join dpr_protocol cp on (cp.protocol_id = s.contact_protocol_id)
     left outer join dpr_protocol_base_condition cpbc on (cpbc.protocol_base_condition_id = cp.protocol_base_condition_id)
     left outer join dpr_protocol_type cpt on (cpt.protocol_type_id = cpbc.protocol_type_id)
     left outer join dcu_customer rcc on (rcc.customer_id = s.r_contact_customer_id)
     left outer join dpr_protocol rcp on (rcp.protocol_id = s.r_contact_protocol_id)
     left outer join dpr_protocol_base_condition rcpbc on (rcpbc.protocol_base_condition_id = rcp.protocol_base_condition_id)
     left outer join dpr_protocol_type rcpt on (rcpt.protocol_type_id = rcpbc.protocol_type_id)
     left outer join dcu_customer dc on (dc.customer_id = s.direct_customer_id)
     left outer join dpr_protocol dp on (dp.protocol_id = s.direct_protocol_id)
     left outer join dpr_protocol_base_condition dpbc on (dpbc.protocol_base_condition_id = dp.protocol_base_condition_id)
     left outer join dpr_protocol_type dpt on (dpt.protocol_type_id = dpbc.protocol_type_id)
     left outer join dcu_customer dlc on (dlc.customer_id = s.direct_leaser_customer_id)
     left outer join dpr_protocol dlp on (dlp.protocol_id = s.direct_leaser_protocol_id)
     left outer join dpr_protocol_base_condition dlpbc on (dlpbc.protocol_base_condition_id = dlp.protocol_base_condition_id)
     left outer join dpr_protocol_type dlpt on (dlpt.protocol_type_id = dlpbc.protocol_type_id)
     left outer join dcu_customer sdc on (sdc.customer_id = s.subscriber_direct_customer_id)
     left outer join dpr_protocol sdp on (sdp.protocol_id = s.subscriber_direct_protocol_id)
     left outer join dpr_protocol_base_condition sdpbc on (sdpbc.protocol_base_condition_id = sdp.protocol_base_condition_id)
     left outer join dpr_protocol_type sdpt on (sdpt.protocol_type_id = sdpbc.protocol_type_id)

;

