/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/


CREATE SEQUENCE s_lca_car_model_version
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_protocol_car_model_version
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_protocol_car_model_version_trn
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_protocol_request_car_model_version
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_protocol_request_car_model_version_trn
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dcu_customer_dvla
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


CREATE TABLE lca_car_model_version(
 car_model_version_id Integer NOT NULL,
 car_model_id Integer,
 car_model_trn_id Integer,
 external_car_model_version_id Integer NOT NULL,
 sort_order Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_lca_car_model_version_1 CHECK ((car_model_id is not null and car_model_trn_id is null) or
(car_model_id is null and car_model_trn_id is not null))
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_lca_car_model_version_1 ON lca_car_model_version (car_model_id)
;

CREATE INDEX idx_lca_car_model_version_2 ON lca_car_model_version (car_model_trn_id)
;

CREATE INDEX idx_lca_car_model_version_3 ON lca_car_model_version (external_car_model_version_id)
;

CREATE UNIQUE INDEX uidx_lca_car_model_version_1 ON lca_car_model_version (car_model_id,external_car_model_version_id)
WHERE car_model_id is not null
;

CREATE UNIQUE INDEX uidx_lca_car_model_version_2 ON lca_car_model_version (car_model_id,sort_order)
WHERE car_model_id is not null
;

CREATE UNIQUE INDEX uidx_lca_car_model_version_3 ON lca_car_model_version (car_model_trn_id,external_car_model_version_id)
WHERE car_model_trn_id is not null
;

CREATE UNIQUE INDEX uidx_lca_car_model_version_4 ON lca_car_model_version (car_model_trn_id,sort_order)
WHERE car_model_trn_id is not null
;

ALTER TABLE lca_car_model_version ADD CONSTRAINT pk_lca_car_model_version PRIMARY KEY (car_model_version_id)
;

CREATE TRIGGER ti_lca_car_model_version
  BEFORE INSERT
  ON lca_car_model_version
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lca_car_model_version
  BEFORE UPDATE
  ON lca_car_model_version
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_car_model_version(
 protocol_car_model_version_id Integer NOT NULL,
 protocol_car_model_id Integer NOT NULL,
 car_model_version_id Integer NOT NULL,
 is_selected Boolean NOT NULL,
 car_count Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_car_model_version_1 ON dpr_protocol_car_model_version (protocol_car_model_id)
;

CREATE INDEX idx_dpr_protocol_car_model_version_2 ON dpr_protocol_car_model_version (car_model_version_id)
;

ALTER TABLE dpr_protocol_car_model_version ADD CONSTRAINT pk_dpr_protocol_car_model_version PRIMARY KEY (protocol_car_model_version_id)
;

ALTER TABLE dpr_protocol_car_model_version ADD CONSTRAINT ak_dpr_protocol_car_model_version_1 UNIQUE (protocol_car_model_id,car_model_version_id)
;

CREATE TRIGGER ti_dpr_protocol_car_model_version
  BEFORE INSERT
  ON dpr_protocol_car_model_version
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_car_model_version
  BEFORE UPDATE
  ON dpr_protocol_car_model_version
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_car_model_version_trn(
 protocol_car_model_version_trn_id Integer NOT NULL,
 protocol_car_model_id Integer,
 protocol_car_model_trn_id Integer,
 car_model_version_id Integer,
 protocol_car_model_version_id Integer,
 transaction_id Integer NOT NULL,
 is_selected Boolean,
 car_count Integer,
 is_deleted Boolean NOT NULL,
 original_change_date Timestamp(3),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dpr_protocol_car_model_version_trn_1 CHECK ((protocol_car_model_id is not null and protocol_car_model_trn_id is null and car_model_version_id is not null and protocol_car_model_version_id is null) or
(protocol_car_model_id is null and protocol_car_model_trn_id is not null and car_model_version_id is not null and protocol_car_model_version_id is null) or
(protocol_car_model_id is null and protocol_car_model_trn_id is null and car_model_version_id is null and protocol_car_model_version_id is not null)),
  CONSTRAINT check_dpr_protocol_car_model_version_trn_2 CHECK ((protocol_car_model_version_id is not null) or (is_deleted = false)),
  CONSTRAINT check_dpr_protocol_car_model_version_trn_3 CHECK ((is_deleted = true and is_selected is null and car_count is null) or
(is_deleted = false and is_selected is not null))
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_car_model_version_trn_1 ON dpr_protocol_car_model_version_trn (protocol_car_model_id)
;

CREATE INDEX idx_dpr_protocol_car_model_version_trn_2 ON dpr_protocol_car_model_version_trn (protocol_car_model_trn_id)
;

CREATE INDEX idx_dpr_protocol_car_model_version_trn_3 ON dpr_protocol_car_model_version_trn (car_model_version_id)
;

CREATE INDEX idx_dpr_protocol_car_model_version_trn_4 ON dpr_protocol_car_model_version_trn (protocol_car_model_version_id)
;

CREATE INDEX idx_dpr_protocol_car_model_version_trn_5 ON dpr_protocol_car_model_version_trn (transaction_id)
;

CREATE UNIQUE INDEX uidx_dpr_protocol_car_model_version_trn_1 ON dpr_protocol_car_model_version_trn (protocol_car_model_id,car_model_version_id,transaction_id)
WHERE protocol_car_model_id is not null and car_model_version_id is not null
;

CREATE UNIQUE INDEX uidx_dpr_protocol_car_model_version_trn_2 ON dpr_protocol_car_model_version_trn (protocol_car_model_trn_id,car_model_version_id,transaction_id)
WHERE protocol_car_model_trn_id is not null and car_model_version_id is not null
;

CREATE UNIQUE INDEX uidx_dpr_protocol_car_model_version_trn_3 ON dpr_protocol_car_model_version_trn (protocol_car_model_version_id,transaction_id)
WHERE protocol_car_model_version_id is not null
;

ALTER TABLE dpr_protocol_car_model_version_trn ADD CONSTRAINT pk_dpr_protocol_car_model_version_trn PRIMARY KEY (protocol_car_model_version_trn_id)
;

CREATE TRIGGER ti_dpr_protocol_car_model_version_trn
  BEFORE INSERT
  ON dpr_protocol_car_model_version_trn
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_car_model_version_trn
  BEFORE UPDATE
  ON dpr_protocol_car_model_version_trn
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_request_car_model_version(
 protocol_request_car_model_version_id Integer NOT NULL,
 protocol_request_car_model_id Integer NOT NULL,
 car_model_version_id Integer NOT NULL,
 is_selected Boolean NOT NULL,
 car_count Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_request_car_model_version_1 ON dpr_protocol_request_car_model_version (protocol_request_car_model_id)
;

CREATE INDEX idx_dpr_protocol_request_car_model_version_2 ON dpr_protocol_request_car_model_version (car_model_version_id)
;

ALTER TABLE dpr_protocol_request_car_model_version ADD CONSTRAINT pk_dpr_protocol_request_car_model_version PRIMARY KEY (protocol_request_car_model_version_id)
;

ALTER TABLE dpr_protocol_request_car_model_version ADD CONSTRAINT ak_dpr_protocol_request_car_model_version_1 UNIQUE (protocol_request_car_model_id,car_model_version_id)
;

CREATE TRIGGER ti_dpr_protocol_request_car_model_version
  BEFORE INSERT
  ON dpr_protocol_request_car_model_version
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_request_car_model_version
  BEFORE UPDATE
  ON dpr_protocol_request_car_model_version
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_request_car_model_version_trn(
 protocol_request_car_model_version_trn_id Integer NOT NULL,
 protocol_request_car_model_id Integer,
 car_model_version_id Integer,
 protocol_request_car_model_version_id Integer,
 transaction_id Integer NOT NULL,
 is_selected Boolean,
 car_count Integer,
 is_deleted Boolean NOT NULL,
 original_change_date Timestamp(3),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dpr_protocol_request_car_model_version_trn_1 CHECK ((protocol_request_car_model_id is not null and car_model_version_id is not null and protocol_request_car_model_version_id is null) or
(protocol_request_car_model_id is null and car_model_version_id is null and protocol_request_car_model_version_id is not null)),
  CONSTRAINT check_dpr_protocol_request_car_model_version_trn_2 CHECK ((protocol_request_car_model_version_id is not null) or (is_deleted = false)),
  CONSTRAINT check_dpr_protocol_request_car_model_version_trn_3 CHECK ((is_deleted = true and is_selected is null and car_count is null) or
(is_deleted = false and is_selected is not null))
)
WITH (
 autovacuum_enabled=true)
;

CREATE UNIQUE INDEX uidx_dpr_protocol_request_car_model_version_trn_1 ON dpr_protocol_request_car_model_version_trn (protocol_request_car_model_id,car_model_version_id,transaction_id)
WHERE protocol_request_car_model_id is not null and car_model_version_id is not null
;

CREATE UNIQUE INDEX uidx_dpr_protocol_request_car_model_version_trn_3 ON dpr_protocol_request_car_model_version_trn (protocol_request_car_model_version_id,transaction_id)
WHERE protocol_request_car_model_version_id is not null
;

CREATE INDEX idx_dpr_protocol_request_car_model_version_trn_1 ON dpr_protocol_request_car_model_version_trn (protocol_request_car_model_id)
;

CREATE INDEX idx_dpr_protocol_request_car_model_version_trn_2 ON dpr_protocol_request_car_model_version_trn (car_model_version_id)
;

CREATE INDEX idx_dpr_protocol_request_car_model_version_trn_3 ON dpr_protocol_request_car_model_version_trn (protocol_request_car_model_version_id)
;

CREATE INDEX idx_dpr_protocol_request_car_model_version_trn_4 ON dpr_protocol_request_car_model_version_trn (transaction_id)
;

ALTER TABLE dpr_protocol_request_car_model_version_trn ADD CONSTRAINT pk_dpr_protocol_request_car_model_version_trn PRIMARY KEY (protocol_request_car_model_version_trn_id)
;

CREATE TRIGGER ti_dpr_protocol_request_car_model_version_trn
  BEFORE INSERT
  ON dpr_protocol_request_car_model_version_trn
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_request_car_model_version_trn
  BEFORE UPDATE
  ON dpr_protocol_request_car_model_version_trn
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dcu_customer_dvla(
 customer_dvla_id Integer NOT NULL,
 customer_id Integer NOT NULL,
 dvla_code Character varying(30) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dcu_customer_dvla_1 ON dcu_customer_dvla (customer_id)
;

ALTER TABLE dcu_customer_dvla ADD CONSTRAINT pk_dcu_customer_dvla PRIMARY KEY (customer_dvla_id)
;

ALTER TABLE dcu_customer_dvla ADD CONSTRAINT ak_dcu_customer_dvla_1 UNIQUE (customer_id,dvla_code)
;

CREATE TRIGGER ti_dcu_customer_dvla
  BEFORE INSERT
  ON dcu_customer_dvla
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dcu_customer_dvla
  BEFORE UPDATE
  ON dcu_customer_dvla
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

CREATE VIEW v_car_model_version_for_grid
 AS
select
  cmv.car_model_version_id as car_model_version_id,
  cmv.car_model_id as car_model_id,
  cmv.car_model_trn_id as car_model_trn_id,     
  ecmv.lcdv_code as lcdv_code,
  ecmv.car_model_version_name as car_model_version_name,
  ecmv.state as state,  
  ecmv.is_significant as is_significant,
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
;


DROP VIEW v_car_model_option_for_grid
;
CREATE VIEW v_car_model_option_for_grid
 AS
select
  cmo.car_model_option_id as car_model_option_id,   
  cmo.car_model_id as car_model_id,
  cmo.car_model_trn_id as car_model_trn_id,
  cmo.car_model_option_code as car_model_option_code, 
  cmo.car_model_option_name as car_model_option_name, 
  cmo.car_model_option_type as car_model_option_type,
  cmo.price as price,
  cmo.sort_order as sort_order
  
from lca_car_model_option cmo
;


ALTER TABLE lca_car_model_version ADD CONSTRAINT rel_lca_car_model_version_1 FOREIGN KEY (car_model_id) REFERENCES lca_car_model (car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE lca_car_model_version ADD CONSTRAINT rel_lca_car_model_version_2 FOREIGN KEY (car_model_trn_id) REFERENCES lca_car_model_trn (car_model_trn_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE lca_car_model_version ADD CONSTRAINT rel_lca_car_model_version_3 FOREIGN KEY (external_car_model_version_id) REFERENCES eca_external_car_model_version (external_car_model_version_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_car_model_version ADD CONSTRAINT rel_dpr_protocol_car_model_version_1 FOREIGN KEY (protocol_car_model_id) REFERENCES dpr_protocol_car_model (protocol_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_car_model_version ADD CONSTRAINT rel_dpr_protocol_car_model_version_2 FOREIGN KEY (car_model_version_id) REFERENCES lca_car_model_version (car_model_version_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_car_model_version_trn ADD CONSTRAINT rel_dpr_protocol_car_model_version_trn_1 FOREIGN KEY (protocol_car_model_id) REFERENCES dpr_protocol_car_model (protocol_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_car_model_version_trn ADD CONSTRAINT rel_dpr_protocol_car_model_version_trn_2 FOREIGN KEY (protocol_car_model_trn_id) REFERENCES dpr_protocol_car_model_trn (protocol_car_model_trn_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_car_model_version_trn ADD CONSTRAINT rel_dpr_protocol_car_model_version_trn_3 FOREIGN KEY (car_model_version_id) REFERENCES lca_car_model_version (car_model_version_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_car_model_version_trn ADD CONSTRAINT rel_dpr_protocol_car_model_version_trn_4 FOREIGN KEY (protocol_car_model_version_id) REFERENCES dpr_protocol_car_model_version (protocol_car_model_version_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_car_model_version_trn ADD CONSTRAINT rel_dpr_protocol_car_model_version_trn_5 FOREIGN KEY (transaction_id) REFERENCES dsy_transaction (transaction_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_request_car_model_version ADD CONSTRAINT rel_dpr_protocol_request_car_model_version_1 FOREIGN KEY (protocol_request_car_model_id) REFERENCES dpr_protocol_request_car_model (protocol_request_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_request_car_model_version ADD CONSTRAINT rel_dpr_protocol_request_car_model_version_2 FOREIGN KEY (car_model_version_id) REFERENCES lca_car_model_version (car_model_version_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_request_car_model_version_trn ADD CONSTRAINT rel_dpr_protocol_request_car_model_version_trn_1 FOREIGN KEY (protocol_request_car_model_id) REFERENCES dpr_protocol_request_car_model (protocol_request_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_request_car_model_version_trn ADD CONSTRAINT rel_dpr_protocol_request_car_model_version_trn_2 FOREIGN KEY (car_model_version_id) REFERENCES lca_car_model_version (car_model_version_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_request_car_model_version_trn ADD CONSTRAINT rel_dpr_protocol_request_car_model_version_trn_3 FOREIGN KEY (protocol_request_car_model_version_id) REFERENCES dpr_protocol_request_car_model_version (protocol_request_car_model_version_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_request_car_model_version_trn ADD CONSTRAINT rel_dpr_protocol_request_car_model_version_trn_4 FOREIGN KEY (transaction_id) REFERENCES dsy_transaction (transaction_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer_dvla ADD CONSTRAINT rel_dcu_customer_dvla_1 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
