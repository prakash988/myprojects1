/*
  Alter database objects

  (c) 2020 Baader Computer, Roman Kunovsky

*/

DROP INDEX uidx_dpr_prrotocol_car_model_trn_2;
DROP INDEX uidx_dpr_prrotocol_car_model_trn_1;

CREATE SEQUENCE s_dpr_protocol_trn
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20;
 
CREATE SEQUENCE s_lca_car_model_trn
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20;



ALTER TABLE dpr_protocol_base_condition_car_model ADD protocol_id Integer;
ALTER TABLE dpr_protocol_base_condition_car_model ADD CONSTRAINT check_dpr_protocol_base_condition_car_model_1 CHECK ((contract_period_id is null or protocol_id is null));

CREATE INDEX idx_dpr_protocol_base_condition_car_model_4 ON dpr_protocol_base_condition_car_model (protocol_id);

CREATE UNIQUE INDEX uidx_dpr_protocol_base_condition_car_model_3 ON dpr_protocol_base_condition_car_model (protocol_base_condition_id,car_model_id,protocol_id)
WHERE protocol_id is not null;


ALTER TABLE lca_car_model_attribute ADD car_model_trn_id Integer;
ALTER TABLE lca_car_model_attribute ALTER COLUMN car_model_id DROP NOT NULL;
ALTER TABLE lca_car_model_attribute ADD CONSTRAINT check_lca_car_model_attribute_1 CHECK ((car_model_id is not null and car_model_trn_id is null) or
(car_model_id is null and car_model_trn_id is not null));

CREATE INDEX idx_lca_car_model_attribute_2 ON lca_car_model_attribute (car_model_trn_id);


ALTER TABLE lsy_external_system_configuration ADD export_file_name_pattern Character varying(255);


ALTER TABLE dpr_protocol_car_model_trn ADD car_model_trn_id Integer;

ALTER TABLE dpr_protocol_car_model_trn DROP CONSTRAINT check_dpr_protocol_car_model_trn_1;
ALTER TABLE dpr_protocol_car_model_trn ADD CONSTRAINT check_dpr_protocol_car_model_trn_1 CHECK (((protocol_id is not null) and (protocol_base_condition_car_model_id is not null or car_model_trn_id is not null) and (protocol_car_model_id is null)) or
((protocol_id is null) and (protocol_base_condition_car_model_id is null) and (protocol_car_model_id is not null)));

CREATE INDEX idx_dpr_protocol_car_model_trn_5 ON dpr_protocol_car_model_trn (car_model_trn_id);

CREATE UNIQUE INDEX uidx_dpr_protocol_car_model_trn_1 ON dpr_protocol_car_model_trn (protocol_id,protocol_base_condition_car_model_id,transaction_id)
WHERE protocol_id is not null and protocol_base_condition_car_model_id is not null;

CREATE UNIQUE INDEX uidx_dpr_protocol_car_model_trn_2 ON dpr_protocol_car_model_trn (protocol_car_model_id,transaction_id)
WHERE protocol_car_model_id is not null;

CREATE UNIQUE INDEX uidx_dpr_protocol_car_model_trn_3 ON dpr_protocol_car_model_trn (protocol_id,car_model_trn_id,transaction_id)
WHERE protocol_id is not null and car_model_trn_id is not null;




CREATE TABLE dpr_protocol_trn(
 protocol_trn_id Integer NOT NULL,
 protocol_id Integer NOT NULL,
 transaction_id Integer NOT NULL,
 valid_since Timestamp(3),
 valid_until Timestamp(3),
 protocol_base_condition_id Integer,
 original_change_date Timestamp(3), 	
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_trn_1 ON dpr_protocol_trn (protocol_id)
;

CREATE INDEX idx_dpr_protocol_trn_2 ON dpr_protocol_trn (transaction_id)
;

CREATE INDEX idx_dpr_protocol_trn_3 ON dpr_protocol_trn (protocol_base_condition_id)
;

ALTER TABLE dpr_protocol_trn ADD CONSTRAINT pk_dpr_protocol_trn PRIMARY KEY (protocol_trn_id)
;

ALTER TABLE dpr_protocol_trn ADD CONSTRAINT ak_dpr_protocol_trn_1 UNIQUE (protocol_id,transaction_id)
;

CREATE TRIGGER ti_dpr_protocol_trn
  BEFORE INSERT
  ON dpr_protocol_trn
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_trn
  BEFORE UPDATE
  ON dpr_protocol_trn
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE lca_car_model_trn(
 car_model_trn_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 car_model_id Integer,
 transaction_id Integer NOT NULL,
 year Integer NOT NULL
        CONSTRAINT year_check CHECK ((year >= 1900) and (year <= 2100) ),
 car_model_code Character varying(30) NOT NULL,
 car_model_name Character varying(100) NOT NULL,
 car_model_description Text,
 car_model_type Character(1) NOT NULL
        CONSTRAINT car_model_type_check CHECK (car_model_type in ('I', 'M', 'B', 'C')),
 lcdv_code Character varying(16),
 full_lcdv_code Character varying(16),
 active Boolean NOT NULL,
 state Character(1)
        CONSTRAINT car_model_attribute_state_check CHECK (state in ('0', '1', '2', '3')),
 is_significant Boolean,
 is_specific_car_model Boolean NOT NULL,
 is_update_enabled Boolean NOT NULL,
 created_by Integer NOT NULL,
 created_at Timestamp(3) NOT NULL,
 changed_by Integer NOT NULL,
 changed_at Timestamp(3) NOT NULL,
 original_change_date Timestamp(3),	
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_lca_car_model_trn_1 CHECK ((is_specific_car_model = false and lcdv_code is null and full_lcdv_code is null and state is null and is_significant is null) or
(is_specific_car_model = true and lcdv_code is not null and full_lcdv_code is not null and state is not null and is_significant is not null))
)
WITH (
 autovacuum_enabled=true)
;

CREATE UNIQUE INDEX uidx_lca_car_model_trn_1 ON lca_car_model_trn (car_model_id,transaction_id)
WHERE car_model_id is not null
;

CREATE INDEX idx_lca_car_model_trn_1 ON lca_car_model_trn (market_mandant_id)
;

CREATE INDEX idx_lca_car_model_trn_2 ON lca_car_model_trn (created_by)
;

CREATE INDEX idx_lca_car_model_trn_3 ON lca_car_model_trn (changed_by)
;

CREATE INDEX idx_lca_car_model_trn_4 ON lca_car_model_trn (transaction_id)
;

CREATE INDEX idx_lca_car_model_trn_5 ON lca_car_model_trn (car_model_id)
;

ALTER TABLE lca_car_model_trn ADD CONSTRAINT pk_lca_car_model_trn PRIMARY KEY (car_model_trn_id)
;

CREATE TRIGGER ti_lca_car_model_trn
  BEFORE INSERT
  ON lca_car_model_trn
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lca_car_model_trn
  BEFORE UPDATE
  ON lca_car_model_trn
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


ALTER TABLE dpr_protocol_trn ADD CONSTRAINT rel_dpr_protocol_trn_1 FOREIGN KEY (protocol_id) REFERENCES dpr_protocol (protocol_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_trn ADD CONSTRAINT rel_dpr_protocol_trn_2 FOREIGN KEY (transaction_id) REFERENCES dsy_transaction (transaction_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_trn ADD CONSTRAINT rel_dpr_protocol_trn_3 FOREIGN KEY (protocol_base_condition_id) REFERENCES dpr_protocol_base_condition (protocol_base_condition_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE lca_car_model_trn ADD CONSTRAINT rel_lca_car_model_trn_4 FOREIGN KEY (transaction_id) REFERENCES dsy_transaction (transaction_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE lca_car_model_trn ADD CONSTRAINT rel_lca_car_model_trn_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE lca_car_model_trn ADD CONSTRAINT rel_lca_car_model_trn_2 FOREIGN KEY (created_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE lca_car_model_trn ADD CONSTRAINT rel_lca_car_model_trn_3 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE lca_car_model_trn ADD CONSTRAINT rel_lca_car_model_trn_5 FOREIGN KEY (car_model_id) REFERENCES lca_car_model (car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE lca_car_model_attribute ADD CONSTRAINT rel_lca_car_model_attribute_2 FOREIGN KEY (car_model_trn_id) REFERENCES lca_car_model_trn (car_model_trn_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_base_condition_car_model ADD CONSTRAINT rel_dpr_protocol_base_condition_car_model_4 FOREIGN KEY (protocol_id) REFERENCES dpr_protocol (protocol_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_car_model_trn ADD CONSTRAINT rel_dpr_protocol_car_model_trn_5 FOREIGN KEY (car_model_trn_id) REFERENCES lca_car_model_trn (car_model_trn_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
