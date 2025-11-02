/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/


CREATE SEQUENCE s_dpr_profitability_study_car_model_version
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dpr_profitability_study_car_model_version_option
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;



ALTER TABLE dpr_protocol_request_car_model ADD original_requested_discount_type Character(1)
        CONSTRAINT discount_type_check CHECK (original_requested_discount_type in ('N', 'O'));
		


ALTER TABLE dpr_profitability_study ADD financing_type Character(1)
        CONSTRAINT protocol_financing_type_check CHECK (financing_type in ('C', 'N', 'F'));
		
ALTER TABLE dpr_profitability_study DROP CONSTRAINT check_dpr_profitability_study_1;

ALTER TABLE dpr_profitability_study ADD CONSTRAINT check_dpr_profitability_study_1 CHECK ((state in ('R', 'V') and profitability_study_code is not null and valid_since is not null and expired_at is null) or
(state in ('C', 'P') and (profitability_study_code is null or profitability_study_type in ('A', 'M')) 
                     and valid_since is null and valid_until is null and calculated_at is null and annual_potential_car_count is null 
                     and estimated_rbcv_percentage is null and estimated_rbcv_per_car_amount is null and targeted_rbcv_amount is null and financing_type is null 
                     and exchange_rate is null and currency_id is null and buyback_provision_percentage is null and buyback_provision_amount is null 
                     and ((expired_at is not null and profitability_study_type = 'H') or expired_at is null)));
				 


CREATE TABLE dpr_profitability_study_car_model_version(
 profitability_study_car_model_version_id Integer NOT NULL,
 profitability_study_car_model_id Integer NOT NULL,
 external_car_model_version_id Integer,
 lcdv_code Character varying(16),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dpr_profitability_study_car_model_1 CHECK ((external_car_model_version_id is not null and lcdv_code is null) or
(external_car_model_version_id is null and lcdv_code is not null))
)
WITH (
 autovacuum_enabled=true)
;

CREATE UNIQUE INDEX uidx_dpr_profitability_study_car_model_version_1 ON dpr_profitability_study_car_model_version (profitability_study_car_model_id,external_car_model_version_id)
WHERE external_car_model_version_id is not null
;

CREATE UNIQUE INDEX uidx_dpr_profitability_study_car_model_version_2 ON dpr_profitability_study_car_model_version (profitability_study_car_model_id,lcdv_code)
WHERE lcdv_code is not null
;

CREATE INDEX idx_dpr_profitability_study_car_model_version_1 ON dpr_profitability_study_car_model_version (profitability_study_car_model_id)
;

CREATE INDEX idx_dpr_profitability_study_car_model_version_2 ON dpr_profitability_study_car_model_version (external_car_model_version_id)
;

ALTER TABLE dpr_profitability_study_car_model_version ADD CONSTRAINT pk_dpr_profitability_study_car_model_version PRIMARY KEY (profitability_study_car_model_version_id)
;

CREATE TRIGGER ti_dpr_profitability_study_car_model_version
  BEFORE INSERT
  ON dpr_profitability_study_car_model_version
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_profitability_study_car_model_version
  BEFORE UPDATE
  ON dpr_profitability_study_car_model_version
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_profitability_study_car_model_version_option(
 profitability_study_car_model_version_option_id Integer NOT NULL,
 profitability_study_car_model_version_id Integer NOT NULL,
 external_car_model_option_id Integer,
 car_model_option_code Character varying(4),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dpr_profitability_study_car_model_version_option_1 CHECK ((external_car_model_option_id is not null and car_model_option_code is null) or
(external_car_model_option_id is null and car_model_option_code is not null))
)
WITH (
 autovacuum_enabled=true)
;

CREATE UNIQUE INDEX uidx_dpr_profitability_study_car_model_version_option_1 ON dpr_profitability_study_car_model_version_option (profitability_study_car_model_version_id,external_car_model_option_id)
WHERE external_car_model_option_id is not null
;

CREATE UNIQUE INDEX uidx_dpr_profitability_study_car_model_version_option_2 ON dpr_profitability_study_car_model_version_option (profitability_study_car_model_version_id,car_model_option_code)
WHERE car_model_option_code is not null
;

CREATE INDEX idx_dpr_profitability_study_car_model_version_option_1 ON dpr_profitability_study_car_model_version_option (profitability_study_car_model_version_id)
;

CREATE INDEX idx_dpr_profitability_study_car_model_version_option_2 ON dpr_profitability_study_car_model_version_option (external_car_model_option_id)
;

ALTER TABLE dpr_profitability_study_car_model_version_option ADD CONSTRAINT pk_dpr_profitability_study_car_model_version_option PRIMARY KEY (profitability_study_car_model_version_option_id)
;

CREATE TRIGGER ti_dpr_profitability_study_car_model_version_option
  BEFORE INSERT
  ON dpr_profitability_study_car_model_version_option
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_profitability_study_car_model_version_option
  BEFORE UPDATE
  ON dpr_profitability_study_car_model_version_option
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



ALTER TABLE dpr_profitability_study_car_model_version ADD CONSTRAINT rel_dpr_profitability_study_car_model_version_1 FOREIGN KEY (profitability_study_car_model_id) REFERENCES dpr_profitability_study_car_model (profitability_study_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_profitability_study_car_model_version ADD CONSTRAINT rel_dpr_profitability_study_car_model_version_2 FOREIGN KEY (external_car_model_version_id) REFERENCES eca_external_car_model_version (external_car_model_version_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_profitability_study_car_model_version_option ADD CONSTRAINT rel_dpr_profitability_study_car_model_version_option_1 FOREIGN KEY (profitability_study_car_model_version_id) REFERENCES dpr_profitability_study_car_model_version (profitability_study_car_model_version_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_profitability_study_car_model_version_option ADD CONSTRAINT rel_dpr_profitability_study_car_model_version_option_2 FOREIGN KEY (external_car_model_option_id) REFERENCES eca_external_car_model_option (external_car_model_option_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
