/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/


CREATE SEQUENCE s_dpr_protocol_mass_operation
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_protocol_operation_descriptor
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_protocol_operation_descriptor_promo_code
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_protocol_operation_descriptor_dealer
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_protocol_operation_descriptor_leaser
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_protocol_operation_descriptor_message
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


CREATE TABLE dpr_protocol_mass_operation(
 protocol_mass_operation_id Integer NOT NULL,
 protocol_base_condition_id Integer NOT NULL,
 operation_type Character varying(5) NOT NULL
        CONSTRAINT protocol_mass_operation_type_check CHECK (operation_type in ('PC')),
 operation_state Character(1) NOT NULL
        CONSTRAINT protocol_mass_operation_state_check CHECK (operation_state in ('P', 'A', 'R')),
 document_id Integer,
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

CREATE INDEX idx_dpr_protocol_mass_operation_1 ON dpr_protocol_mass_operation (protocol_base_condition_id)
;

CREATE INDEX idx_dpr_protocol_mass_operation_2 ON dpr_protocol_mass_operation (document_id)
;

CREATE INDEX idx_dpr_protocol_mass_operation_3 ON dpr_protocol_mass_operation (changed_by)
;

ALTER TABLE dpr_protocol_mass_operation ADD CONSTRAINT pk_dpr_protocol_mass_operation PRIMARY KEY (protocol_mass_operation_id)
;

CREATE TRIGGER ti_dpr_protocol_mass_operation
  BEFORE INSERT
  ON dpr_protocol_mass_operation
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_mass_operation
  BEFORE UPDATE
  ON dpr_protocol_mass_operation
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_operation_descriptor(
 protocol_operation_descriptor_id Integer NOT NULL,
 protocol_mass_operation_id Integer NOT NULL,
 operation_type Character(1) NOT NULL
        CONSTRAINT protocol_operation_type_check CHECK (operation_type in ('N', 'T', 'C') /* New (Created), Terminated, Cancelled */),
 data_consistency_state Character(1) NOT NULL
        CONSTRAINT protocol_operation_data_consistency_state_check CHECK (data_consistency_state in ('O', 'W', 'E')),
 customer_id Integer,
 customer_national_ident Character varying(30),
 customer_name Character varying(100),
 protocol_id Integer,
 protocol_valid_since Timestamp(3),
 protocol_valid_until Timestamp(3),
 protocol_state Character(1)
        CONSTRAINT protocol_state_check CHECK (protocol_state in ('P', 'B', 'W', 'O', 'D', 'L', 'A', 'E', 'F', 'C')
),
 kam_district_id Integer,
 sales_area_id Integer,
 owner_area_name Character varying(100),
 protocol_dealer_access_type Character(1)
        CONSTRAINT protocol_dealer_access_type_check CHECK (protocol_dealer_access_type in ('A', 'N', 'D')),
 follow_up_protocol_id Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dpr_protocol_operation_descriptor_1 CHECK (kam_district_id is null or sales_area_id is null)
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_operation_descriptor_1 ON dpr_protocol_operation_descriptor (protocol_mass_operation_id)
;

CREATE INDEX idx_dpr_protocol_operation_descriptor_2 ON dpr_protocol_operation_descriptor (customer_id)
;

CREATE INDEX idx_dpr_protocol_operation_descriptor_3 ON dpr_protocol_operation_descriptor (protocol_id)
;

CREATE INDEX idx_dpr_protocol_operation_descriptor_4 ON dpr_protocol_operation_descriptor (kam_district_id)
;

CREATE INDEX idx_dpr_protocol_operation_descriptor_5 ON dpr_protocol_operation_descriptor (sales_area_id)
;

CREATE INDEX idx_dpr_protocol_operation_descriptor_6 ON dpr_protocol_operation_descriptor (follow_up_protocol_id)
;

ALTER TABLE dpr_protocol_operation_descriptor ADD CONSTRAINT pk_dpr_protocol_operation_descriptor PRIMARY KEY (protocol_operation_descriptor_id)
;

CREATE TRIGGER ti_dpr_protocol_operation_descriptor
  BEFORE INSERT
  ON dpr_protocol_operation_descriptor
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_operation_descriptor
  BEFORE UPDATE
  ON dpr_protocol_operation_descriptor
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_operation_descriptor_promo_code(
 protocol_operation_descriptor_promo_code_id Integer NOT NULL,
 protocol_operation_descriptor_id Integer NOT NULL,
 promo_code Character varying(30) NOT NULL,
 promo_code_id Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_operation_descriptor_promo_code_1 ON dpr_protocol_operation_descriptor_promo_code (protocol_operation_descriptor_id)
;

CREATE INDEX idx_dpr_protocol_operation_descriptor_promo_code_2 ON dpr_protocol_operation_descriptor_promo_code (promo_code_id)
;

ALTER TABLE dpr_protocol_operation_descriptor_promo_code ADD CONSTRAINT pk_dpr_protocol_operation_descriptor_promo_code PRIMARY KEY (protocol_operation_descriptor_promo_code_id)
;

ALTER TABLE dpr_protocol_operation_descriptor_promo_code ADD CONSTRAINT ak_dpr_protocol_operation_descriptor_promo_code_1 UNIQUE (protocol_operation_descriptor_id,promo_code)
;

CREATE TRIGGER ti_dpr_protocol_operation_descriptor_promo_code
  BEFORE INSERT
  ON dpr_protocol_operation_descriptor_promo_code
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_operation_descriptor_promo_code
  BEFORE UPDATE
  ON dpr_protocol_operation_descriptor_promo_code
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_operation_descriptor_dealer(
 protocol_operation_descriptor_dealer_id Integer NOT NULL,
 protocol_operation_descriptor_id Integer NOT NULL,
 dealer_number Character varying(10) NOT NULL,
 dealer_id Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_operation_descriptor_dealer_1 ON dpr_protocol_operation_descriptor_dealer (protocol_operation_descriptor_id)
;

CREATE INDEX idx_dpr_protocol_operation_descriptor_dealer_2 ON dpr_protocol_operation_descriptor_dealer (dealer_id)
;

ALTER TABLE dpr_protocol_operation_descriptor_dealer ADD CONSTRAINT pk_dpr_protocol_operation_descriptor_dealer PRIMARY KEY (protocol_operation_descriptor_dealer_id)
;

ALTER TABLE dpr_protocol_operation_descriptor_dealer ADD CONSTRAINT ak_dpr_protocol_operation_descriptor_dealer_1 UNIQUE (protocol_operation_descriptor_id,dealer_number)
;

CREATE TRIGGER ti_dpr_protocol_operation_descriptor_dealer
  BEFORE INSERT
  ON dpr_protocol_operation_descriptor_dealer
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_operation_descriptor_dealer
  BEFORE UPDATE
  ON dpr_protocol_operation_descriptor_dealer
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_operation_descriptor_leaser(
 protocol_operation_descriptor_leaser_id Integer NOT NULL,
 protocol_operation_descriptor_id Integer NOT NULL,
 customer_national_ident Character varying(30) NOT NULL,
 customer_id Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_operation_descriptor_leaser_1 ON dpr_protocol_operation_descriptor_leaser (protocol_operation_descriptor_id)
;

CREATE INDEX idx_dpr_protocol_operation_descriptor_leaser_2 ON dpr_protocol_operation_descriptor_leaser (customer_id)
;

ALTER TABLE dpr_protocol_operation_descriptor_leaser ADD CONSTRAINT pk_dpr_protocol_operation_descriptor_leaser PRIMARY KEY (protocol_operation_descriptor_leaser_id)
;

ALTER TABLE dpr_protocol_operation_descriptor_leaser ADD CONSTRAINT ak_dpr_protocol_operation_descriptor_leaser_1 UNIQUE (protocol_operation_descriptor_id,customer_national_ident)
;

CREATE TRIGGER ti_dpr_protocol_operation_descriptor_leaser
  BEFORE INSERT
  ON dpr_protocol_operation_descriptor_leaser
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_operation_descriptor_leaser
  BEFORE UPDATE
  ON dpr_protocol_operation_descriptor_leaser
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_operation_descriptor_message(
 protocol_operation_descriptor_message_id Integer NOT NULL,
 protocol_operation_descriptor_id Integer NOT NULL,
 message_type Character(1) NOT NULL
        CONSTRAINT message_type_check CHECK (message_type in ('I', 'W', 'E')),
 message_code Character varying(30),
 resource_key Character varying(300),
 resource_key_id Integer,
 default_message Text,
 sort_order Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dpr_protocol_operation_descriptor_message_1 CHECK (resource_key is null or resource_key_id is null)
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_operation_descriptor_message_1 ON dpr_protocol_operation_descriptor_message (protocol_operation_descriptor_id)
;

CREATE INDEX idx_dpr_protocol_operation_descriptor_message_2 ON dpr_protocol_operation_descriptor_message (resource_key_id)
;

ALTER TABLE dpr_protocol_operation_descriptor_message ADD CONSTRAINT pk_dpr_protocol_operation_descriptor_message PRIMARY KEY (protocol_operation_descriptor_message_id)
;

ALTER TABLE dpr_protocol_operation_descriptor_message ADD CONSTRAINT ak_dpr_protocol_operation_descriptor_message_1 UNIQUE (protocol_operation_descriptor_id,sort_order)
;

CREATE TRIGGER ti_dpr_protocol_operation_descriptor_message
  BEFORE INSERT
  ON dpr_protocol_operation_descriptor_message
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_operation_descriptor_message
  BEFORE UPDATE
  ON dpr_protocol_operation_descriptor_message
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


ALTER TABLE ONLY dpr_protocol_request_car_model DROP CONSTRAINT check_dpr_protocol_request_car_model_2
;
ALTER TABLE dpr_protocol_request_car_model ADD CONSTRAINT check_dpr_protocol_request_car_model_2 CHECK ((state = 'N' and car_model_id is null and valid_since is null and valid_until is null and transform_type is null and requested_car_count is null and requested_discount is null and requested_discount_type is null and requested_dealer_rest_margin is null and requested_dealer_rest_margin_amount is null) or
(state in ('N', 'R') and valid_since is null and valid_until is null and transform_type is null and requested_car_count is null and requested_discount is null and requested_discount_type is null and requested_dealer_rest_margin is null and requested_dealer_rest_margin_amount is null and (original_requested_car_count is not null or original_requested_discount is not null)) or
(state <> 'N' and valid_since is not null and valid_until is not null and transform_type is not null and (requested_dealer_rest_margin is null or requested_dealer_rest_margin_amount is null)) )
;



ALTER TABLE dpr_protocol_mass_operation ADD CONSTRAINT rel_dpr_protocol_mass_operation_1 FOREIGN KEY (protocol_base_condition_id) REFERENCES dpr_protocol_base_condition (protocol_base_condition_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_operation_descriptor ADD CONSTRAINT rel_dpr_protocol_operation_descriptor_1 FOREIGN KEY (protocol_mass_operation_id) REFERENCES dpr_protocol_mass_operation (protocol_mass_operation_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_mass_operation ADD CONSTRAINT rel_dpr_protocol_mass_operation_2 FOREIGN KEY (document_id) REFERENCES dre_document (document_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_mass_operation ADD CONSTRAINT rel_dpr_protocol_mass_operation_3 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_operation_descriptor ADD CONSTRAINT rel_dpr_protocol_operation_descriptor_2 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_operation_descriptor ADD CONSTRAINT rel_dpr_protocol_operation_descriptor_3 FOREIGN KEY (protocol_id) REFERENCES dpr_protocol (protocol_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_operation_descriptor ADD CONSTRAINT rel_dpr_protocol_operation_descriptor_4 FOREIGN KEY (kam_district_id) REFERENCES lsy_kam_district (kam_district_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_operation_descriptor ADD CONSTRAINT rel_dpr_protocol_operation_descriptor_5 FOREIGN KEY (sales_area_id) REFERENCES lsy_sales_area (sales_area_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_operation_descriptor_promo_code ADD CONSTRAINT rel_dpr_protocol_operation_descriptor_promo_code_1 FOREIGN KEY (protocol_operation_descriptor_id) REFERENCES dpr_protocol_operation_descriptor (protocol_operation_descriptor_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_operation_descriptor_promo_code ADD CONSTRAINT rel_dpr_protocol_operation_descriptor_promo_code_2 FOREIGN KEY (promo_code_id) REFERENCES dpr_promo_code (promo_code_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_operation_descriptor_dealer ADD CONSTRAINT rel_dpr_protocol_operation_descriptor_dealer_1 FOREIGN KEY (protocol_operation_descriptor_id) REFERENCES dpr_protocol_operation_descriptor (protocol_operation_descriptor_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_operation_descriptor_dealer ADD CONSTRAINT rel_dpr_protocol_operation_descriptor_dealer_2 FOREIGN KEY (dealer_id) REFERENCES dsy_dealer (dealer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_operation_descriptor_leaser ADD CONSTRAINT rel_dpr_protocol_operation_descriptor_leaser_1 FOREIGN KEY (protocol_operation_descriptor_id) REFERENCES dpr_protocol_operation_descriptor (protocol_operation_descriptor_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_operation_descriptor_leaser ADD CONSTRAINT rel_dpr_protocol_operation_descriptor_leaser_2 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_operation_descriptor_message ADD CONSTRAINT rel_dpr_protocol_operation_descriptor_message_1 FOREIGN KEY (protocol_operation_descriptor_id) REFERENCES dpr_protocol_operation_descriptor (protocol_operation_descriptor_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_operation_descriptor_message ADD CONSTRAINT rel_dpr_protocol_operation_descriptor_message_2 FOREIGN KEY (resource_key_id) REFERENCES dre_resource_key (resource_key_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_operation_descriptor ADD CONSTRAINT rel_dpr_protocol_operation_descriptor_6 FOREIGN KEY (follow_up_protocol_id) REFERENCES dpr_protocol (protocol_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

