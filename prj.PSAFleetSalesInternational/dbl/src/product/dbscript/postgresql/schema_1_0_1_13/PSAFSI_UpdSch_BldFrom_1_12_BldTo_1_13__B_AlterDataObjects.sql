/*
  Alter database objects

  (c) 2020 Baader Computer, Roman Kunovsky

*/

CREATE SEQUENCE s_lcu_customer_business_classification
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_lcu_customer_business_type
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_lcu_customer_category
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_lcu_customer_branch_experience
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_lcu_customer_traffic_light
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_lcu_customer_perimeter
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_protocol_car_model
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_protocol_car_model_trn
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;



ALTER TABLE lsy_user_role_def ADD external_user_role_code Character varying(30);

CREATE UNIQUE INDEX uidx_lsy_user_role_def_1 ON lsy_user_role_def (external_user_role_code)
WHERE external_user_role_code is not null
;

ALTER TABLE dcu_customer
 ADD COLUMN preferred_currency_id Integer,
 ADD COLUMN customer_business_type_id Integer,
 ADD COLUMN customer_business_classification_id Integer,
 ADD COLUMN customer_category_id Integer,
 ADD COLUMN customer_branch_experience_id Integer,
 ADD COLUMN customer_branch_experience_comment Text,
 ADD COLUMN customer_traffic_light_id Integer,
 ADD COLUMN customer_traffic_light_comment Text,
 ADD COLUMN customer_perimeter_id Integer,
 ADD COLUMN is_public_company Boolean,
 ADD COLUMN is_psa_supplier Boolean,
 ADD COLUMN national_turnover Numeric(10,2),
 ADD COLUMN supplier_turnover Numeric(10,2),
 ADD COLUMN first_contact_date Timestamp(3),
 ADD COLUMN cedex Character varying(30)
;

begin transaction;

update dcu_customer
set is_public_company = false, is_psa_supplier = false;

commit;

ALTER TABLE dcu_customer ALTER COLUMN is_public_company SET NOT NULL;
ALTER TABLE dcu_customer ALTER COLUMN is_psa_supplier SET NOT NULL;

CREATE INDEX idx_dcu_customer_18 ON dcu_customer (preferred_currency_id);
CREATE INDEX idx_dcu_customer_19 ON dcu_customer (customer_business_type_id);
CREATE INDEX idx_dcu_customer_20 ON dcu_customer (customer_business_classification_id);
CREATE INDEX idx_dcu_customer_21 ON dcu_customer (customer_category_id);
CREATE INDEX idx_dcu_customer_22 ON dcu_customer (customer_branch_experience_id);
CREATE INDEX idx_dcu_customer_23 ON dcu_customer (customer_traffic_light_id);
CREATE INDEX idx_dcu_customer_24 ON dcu_customer (customer_perimeter_id);


CREATE TABLE lcu_customer_business_classification(
 customer_business_classification_id Integer NOT NULL,
 market_id Integer NOT NULL,
 customer_business_classification_code Character varying(30) NOT NULL,
 customer_business_classification_name Character varying(50) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_lcu_customer_business_classification_1 ON lcu_customer_business_classification (market_id)
;

ALTER TABLE lcu_customer_business_classification ADD CONSTRAINT PK_lcu_customer_business_classification PRIMARY KEY (customer_business_classification_id)
;

ALTER TABLE lcu_customer_business_classification ADD CONSTRAINT ak_lcu_customer_business_classification_1 UNIQUE (market_id,customer_business_classification_code)
;

CREATE TRIGGER ti_lcu_customer_business_classification
  BEFORE INSERT
  ON lcu_customer_business_classification
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lcu_customer_business_classification
  BEFORE UPDATE
  ON lcu_customer_business_classification
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE lcu_customer_business_type(
 customer_business_type_id Integer NOT NULL,
 customer_business_type_code Character varying(30) NOT NULL,
 customer_business_type_name Character varying(50) NOT NULL,
 customer_care_type Character(1) NOT NULL
        CONSTRAINT customer_care_type_check CHECK (customer_care_type in ('D', 'K')),
 is_international Boolean NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

ALTER TABLE lcu_customer_business_type ADD CONSTRAINT pk_lcu_customer_business_type PRIMARY KEY (customer_business_type_id)
;

ALTER TABLE lcu_customer_business_type ADD CONSTRAINT ak_lcu_customer_business_type_1 UNIQUE (customer_business_type_code,customer_care_type,is_international)
;

CREATE TRIGGER ti_lcu_customer_business_type
  BEFORE INSERT
  ON lcu_customer_business_type
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lcu_customer_business_type
  BEFORE UPDATE
  ON lcu_customer_business_type
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE lcu_customer_category(
 customer_category_id Integer NOT NULL,
 customer_category_code Character varying(30) NOT NULL,
 customer_category_name Character varying(50) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

ALTER TABLE lcu_customer_category ADD CONSTRAINT pk_lcu_customer_category PRIMARY KEY (customer_category_id)
;

ALTER TABLE lcu_customer_category ADD CONSTRAINT ak_lcu_customer_category_1 UNIQUE (customer_category_code)
;

CREATE TRIGGER ti_lcu_customer_category
  BEFORE INSERT
  ON lcu_customer_category
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lcu_customer_category
  BEFORE UPDATE
  ON lcu_customer_category
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE lcu_customer_branch_experience(
 customer_branch_experience_id Integer NOT NULL,
 customer_branch_experience_code Character varying(30) NOT NULL,
 customer_branch_experience_name Character varying(50) NOT NULL,
 is_international Boolean NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

ALTER TABLE lcu_customer_branch_experience ADD CONSTRAINT pk_lcu_customer_branch_experience PRIMARY KEY (customer_branch_experience_id)
;

ALTER TABLE lcu_customer_branch_experience ADD CONSTRAINT ak_lcu_customer_branch_experience_1 UNIQUE (customer_branch_experience_code,is_international)
;

CREATE TRIGGER ti_lcu_customer_branch_experience
  BEFORE INSERT
  ON lcu_customer_branch_experience
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lcu_customer_branch_experience
  BEFORE UPDATE
  ON lcu_customer_branch_experience
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE lcu_customer_traffic_light(
 customer_traffic_light_id Integer NOT NULL,
 customer_traffic_light_code Character varying(30) NOT NULL,
 customer_traffic_light_name Character varying(50) NOT NULL,
 is_international Boolean NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

ALTER TABLE lcu_customer_traffic_light ADD CONSTRAINT pk_lcu_customer_traffic_light PRIMARY KEY (customer_traffic_light_id)
;

ALTER TABLE lcu_customer_traffic_light ADD CONSTRAINT ak_lcu_customer_traffic_light UNIQUE (customer_traffic_light_code,is_international)
;

CREATE TRIGGER ti_lcu_customer_traffic_light
  BEFORE INSERT
  ON lcu_customer_traffic_light
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lcu_customer_traffic_light
  BEFORE UPDATE
  ON lcu_customer_traffic_light
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE lcu_customer_perimeter(
 customer_perimeter_id Integer NOT NULL,
 customer_perimeter_code Character varying(30) NOT NULL,
 customer_perimeter_name Character varying(50) NOT NULL,
 is_international Boolean NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

ALTER TABLE lcu_customer_perimeter ADD CONSTRAINT PK_lcu_customer_perimeter PRIMARY KEY (customer_perimeter_id)
;

ALTER TABLE lcu_customer_perimeter ADD CONSTRAINT ak_lcu_customer_perimeter_1 UNIQUE (customer_perimeter_code,is_international)
;

CREATE TRIGGER ti_lcu_customer_perimeter
  BEFORE INSERT
  ON lcu_customer_perimeter
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lcu_customer_perimeter
  BEFORE UPDATE
  ON lcu_customer_perimeter
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_car_model(
 protocol_car_model_id Integer NOT NULL,
 protocol_id Integer NOT NULL,
 protocol_base_condition_car_model_id Integer NOT NULL,
 valid_since Timestamp(3) NOT NULL,
 valid_until Timestamp(3) NOT NULL,
 car_count Integer,
 discount Numeric(4,2),
 car_model_comment Text,
 premium_comment Text,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_car_model_1 ON dpr_protocol_car_model (protocol_id)
;

CREATE INDEX idx_dpr_protocol_car_model_2 ON dpr_protocol_car_model (protocol_base_condition_car_model_id)
;

ALTER TABLE dpr_protocol_car_model ADD CONSTRAINT PK_dpr_protocol_car_model PRIMARY KEY (protocol_car_model_id)
;

CREATE TRIGGER ti_dpr_protocol_car_model
  BEFORE INSERT
  ON dpr_protocol_car_model
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_car_model
  BEFORE UPDATE
  ON dpr_protocol_car_model
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


CREATE TABLE dpr_protocol_car_model_trn(
 protocol_car_model_trn_id Integer NOT NULL,
 protocol_id Integer,
 protocol_base_condition_car_model_id Integer,
 protocol_car_model_id Integer,
 transaction_id Integer NOT NULL,
 valid_since Timestamp(3),
 valid_until Timestamp(3),
 car_count Integer,
 discount Numeric(4,2),
 car_model_comment Text,
 premium_comment Text,
 original_change_date Timestamp(3),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dpr_protocol_car_model_trn_1 CHECK (((protocol_id is not null) and (protocol_base_condition_car_model_id is not null) and (protocol_car_model_id is null)) or
((protocol_id is null) and (protocol_base_condition_car_model_id is null) and (protocol_car_model_id is not null)))
)
WITH (
 autovacuum_enabled=true)
;

CREATE UNIQUE INDEX uidx_dpr_prrotocol_car_model_trn_1 ON dpr_protocol_car_model_trn (protocol_id,protocol_base_condition_car_model_id,transaction_id)
WHERE protocol_id is not null and protocol_base_condition_car_model_id is not null
;

CREATE INDEX uidx_dpr_prrotocol_car_model_trn_2 ON dpr_protocol_car_model_trn (protocol_car_model_id,transaction_id)
WHERE protocol_car_model_id is not null
;

CREATE INDEX idx_dpr_protocol_car_model_trn_1 ON dpr_protocol_car_model_trn (protocol_id)
;

CREATE INDEX idx_dpr_protocol_car_model_trn_2 ON dpr_protocol_car_model_trn (protocol_base_condition_car_model_id)
;

CREATE INDEX idx_dpr_protocol_car_model_trn_3 ON dpr_protocol_car_model_trn (protocol_car_model_id)
;

CREATE INDEX idx_dpr_protocol_car_model_trn_4 ON dpr_protocol_car_model_trn (transaction_id)
;

ALTER TABLE dpr_protocol_car_model_trn ADD CONSTRAINT pk_dpr_protocol_car_model_trn PRIMARY KEY (protocol_car_model_trn_id)
;

CREATE TRIGGER ti_dpr_protocol_car_model_trn
  BEFORE INSERT
  ON dpr_protocol_car_model_trn
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_car_model_trn
  BEFORE UPDATE
  ON dpr_protocol_car_model_trn
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

CREATE VIEW v_protocol_car_model_for_grid
 AS
select
  pcm.protocol_car_model_id as protocol_car_model_id, 
  pcm.protocol_id as protocol_id,
  pcm.valid_since as valid_since,
  pcm.valid_until as valid_until,
  cm.car_model_code as car_model_code,
  cm.car_model_name as car_model_name,
  cm.lcdv_code as lcdv_code,
  pcm.car_count as car_count,
  pcm.discount as discount,
  pcm.car_model_comment as car_model_comment,
  pcm.premium_comment as premium_comment,
  pcm.change_date as protocol_car_model_change_date                        

from dpr_protocol_car_model pcm
     join dpr_protocol_base_condition_car_model pbccm on (pbccm.protocol_base_condition_car_model_id = pcm.protocol_base_condition_car_model_id)
     join lca_car_model cm on (cm.car_model_id = pbccm.car_model_id)
;


ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_18 FOREIGN KEY (preferred_currency_id) REFERENCES lsy_currency (currency_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE lcu_customer_business_classification ADD CONSTRAINT rel_lcu_customer_business_classification_1 FOREIGN KEY (market_id) REFERENCES lsy_market (market_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_19 FOREIGN KEY (customer_business_type_id) REFERENCES lcu_customer_business_type (customer_business_type_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_20 FOREIGN KEY (customer_business_classification_id) REFERENCES lcu_customer_business_classification (customer_business_classification_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_21 FOREIGN KEY (customer_category_id) REFERENCES lcu_customer_category (customer_category_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_22 FOREIGN KEY (customer_branch_experience_id) REFERENCES lcu_customer_branch_experience (customer_branch_experience_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_23 FOREIGN KEY (customer_traffic_light_id) REFERENCES lcu_customer_traffic_light (customer_traffic_light_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_24 FOREIGN KEY (customer_perimeter_id) REFERENCES lcu_customer_perimeter (customer_perimeter_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_car_model ADD CONSTRAINT rel_dpr_protocol_car_model_1 FOREIGN KEY (protocol_id) REFERENCES dpr_protocol (protocol_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_car_model ADD CONSTRAINT rel_dpr_protocol_car_model_2 FOREIGN KEY (protocol_base_condition_car_model_id) REFERENCES dpr_protocol_base_condition_car_model (protocol_base_condition_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_car_model_trn ADD CONSTRAINT rel_dpr_protocol_car_model_trn_1 FOREIGN KEY (protocol_id) REFERENCES dpr_protocol (protocol_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_car_model_trn ADD CONSTRAINT rel_dpr_protocol_car_model_trn_2 FOREIGN KEY (protocol_base_condition_car_model_id) REFERENCES dpr_protocol_base_condition_car_model (protocol_base_condition_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_car_model_trn ADD CONSTRAINT rel_dpr_protocol_car_model_trn_3 FOREIGN KEY (protocol_car_model_id) REFERENCES dpr_protocol_car_model (protocol_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_car_model_trn ADD CONSTRAINT rel_dpr_protocol_car_model_trn_4 FOREIGN KEY (transaction_id) REFERENCES dsy_transaction (transaction_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
