/*
  Alter database objects

  (c) 2020 Baader Computer, Roman Kunovsky

*/

CREATE SEQUENCE s_esy_external_dealer_person_log
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_esy_external_dealer
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_esy_external_dealer_log
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_esy_external_sales_area
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_esy_external_sales_area_log
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_esy_external_region_log
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_esy_external_region
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_ecu_external_customer_log
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_ecu_external_customer_person_log
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_epr_external_protocol
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_epr_external_protocol_log
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_epr_external_protocol_leaser
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_epr_external_protocol_leaser_log
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dsy_user_number_sequence
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

ALTER TABLE dsy_user ADD user_code Character varying(30);

begin transaction;

update dsy_user
set user_code = user_ident;

commit;

ALTER TABLE dsy_user ALTER COLUMN user_code SET NOT NULL;

ALTER TABLE dsy_user ADD CONSTRAINT ak_dsy_user_2 UNIQUE (user_code);


ALTER TABLE dcu_customer DROP CONSTRAINT customer_type_check;
ALTER TABLE dcu_customer ADD  is_leaser Boolean;


begin transaction;

update dcu_customer
set is_leaser = case customer_type when 'L' then true else false end;

update dcu_customer
set customer_type = 'P'
where customer_type = 'L';

commit;

ALTER TABLE dcu_customer ADD CONSTRAINT customer_type_check CHECK (customer_type in ('C', 'P', 'F', 'E'));
ALTER TABLE dcu_customer ALTER COLUMN is_leaser SET NOT NULL;


ALTER TABLE ecu_external_customer_person DROP CONSTRAINT ak_ecu_external_customer_person_1;
ALTER TABLE ecu_external_customer_person DROP CONSTRAINT ak_ecu_external_customer_person_2;

ALTER TABLE ecu_external_customer_person RENAME COLUMN external_customer_person_ident TO external_data_ident;
ALTER TABLE ecu_external_customer_person ALTER COLUMN external_data_ident DROP NOT NULL;

ALTER TABLE ecu_external_customer_person
 ADD COLUMN market_mandant_id Integer,
 ADD COLUMN external_data_changed_at Timestamp(3),
 ADD COLUMN is_export_required Boolean,
 ADD COLUMN last_external_export_log_id Integer;
 
begin transaction;

update ecu_external_customer_person
set is_export_required = false;

commit;

ALTER TABLE ecu_external_customer_person ALTER COLUMN is_export_required SET NOT NULL;

CREATE UNIQUE INDEX uidx_ecu_external_customer_person_1 ON ecu_external_customer_person (external_system_id,customer_person_id,market_mandant_id);

CREATE INDEX uidx_ecu_external_customer_person_2 ON ecu_external_customer_person (external_system_id,market_mandant_id,external_data_ident)
WHERE external_data_ident is not null;


CREATE INDEX idx_ecu_external_customer_person_4 ON ecu_external_customer_person (last_external_export_log_id);
CREATE INDEX idx_ecu_external_customer_person_3 ON ecu_external_customer_person (market_mandant_id);



ALTER TABLE ecu_external_customer DROP CONSTRAINT ak_ecu_external_customer_1;
ALTER TABLE ecu_external_customer DROP CONSTRAINT ak_ecu_external_customer_2;

ALTER TABLE ecu_external_customer RENAME COLUMN external_customer_ident TO external_data_ident;
ALTER TABLE ecu_external_customer ALTER COLUMN external_data_ident DROP NOT NULL;

ALTER TABLE ecu_external_customer
 ADD COLUMN market_mandant_id Integer,
 ADD COLUMN external_data_changed_at Timestamp(3),
 ADD COLUMN is_export_required Boolean,
 ADD COLUMN last_external_export_log_id Integer
;

begin transaction;

update ecu_external_customer
set is_export_required = false;

commit;

ALTER TABLE ecu_external_customer ALTER COLUMN is_export_required SET NOT NULL;


CREATE UNIQUE INDEX uidx_ecu_external_customer_1 ON ecu_external_customer (external_system_id,customer_id,market_mandant_id);

CREATE UNIQUE INDEX uidx_ecu_external_customer_2 ON ecu_external_customer (external_system_id,market_mandant_id,external_data_ident)
WHERE external_data_ident is not null;

CREATE INDEX idx_ecu_external_customer_4 ON ecu_external_customer (last_external_export_log_id);
CREATE INDEX idx_ecu_external_customer_3 ON ecu_external_customer (market_mandant_id);




ALTER TABLE esy_external_dealer_person DROP CONSTRAINT ak_esy_external_dealer_person_2;

ALTER TABLE esy_external_dealer_person RENAME COLUMN external_dealer_person_ident TO external_data_ident;
ALTER TABLE esy_external_dealer_person ALTER COLUMN external_data_ident DROP NOT NULL;

ALTER TABLE esy_external_dealer_person
 ADD COLUMN external_data_changed_at Timestamp(3),
 ADD COLUMN last_external_import_log_id Integer
;

CREATE UNIQUE INDEX uidx_esy_external_dealer_person_1 ON esy_external_dealer_person (external_system_id,external_data_ident)
WHERE external_data_ident is not null;

CREATE INDEX idx_esy_external_dealer_person_3 ON esy_external_dealer_person (last_external_import_log_id);


ALTER TABLE dsy_external_system_log_item ADD processed_record_count Integer;

begin transaction;

update dsy_external_system_log_item
set processed_record_count = 0;

commit;

ALTER TABLE dsy_external_system_log_item ALTER COLUMN processed_record_count SET NOT NULL;




CREATE TABLE esy_external_dealer_person_log(
 external_dealer_person_log_id Integer NOT NULL,
 external_system_log_id Integer NOT NULL,
 external_dealer_person_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dsy_external_dealer_person_log_1 ON esy_external_dealer_person_log (external_system_log_id)
;

CREATE INDEX idx_dsy_external_dealer_person_log_2 ON esy_external_dealer_person_log (external_dealer_person_id)
;

ALTER TABLE esy_external_dealer_person_log ADD CONSTRAINT pk_esy_external_dealer_person_log PRIMARY KEY (external_dealer_person_log_id)
;

ALTER TABLE esy_external_dealer_person_log ADD CONSTRAINT ak_dsy_external_dealer_person_log_1 UNIQUE (external_system_log_id,external_dealer_person_id)
;

CREATE TRIGGER ti_esy_external_dealer_person_log
  BEFORE INSERT
  ON esy_external_dealer_person_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_esy_external_dealer_person_log
  BEFORE UPDATE
  ON esy_external_dealer_person_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE esy_external_dealer(
 external_dealer_id Integer NOT NULL,
 external_system_id Integer NOT NULL,
 dealer_id Integer NOT NULL,
 external_data_ident Character varying(30),
 external_data_changed_at Timestamp(3),
 last_external_import_log_id Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE UNIQUE INDEX uidx_esy_external_dealer_1 ON esy_external_dealer (external_system_id,external_data_ident)
WHERE external_data_ident is not null
;

CREATE INDEX idx_esy_external_dealer_1 ON esy_external_dealer (external_system_id)
;

CREATE INDEX idx_esy_external_dealer_2 ON esy_external_dealer (dealer_id)
;

CREATE INDEX idx_esy_external_dealer_3 ON esy_external_dealer (last_external_import_log_id)
;

ALTER TABLE esy_external_dealer ADD CONSTRAINT pk_esy_external_dealer PRIMARY KEY (external_dealer_id)
;

ALTER TABLE esy_external_dealer ADD CONSTRAINT ak_esy_external_dealer_1 UNIQUE (external_system_id,dealer_id)
;

CREATE TRIGGER ti_esy_external_dealer
  BEFORE INSERT
  ON esy_external_dealer
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_esy_external_dealer
  BEFORE UPDATE
  ON esy_external_dealer
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE esy_external_dealer_log(
 external_dealer_log_id Integer NOT NULL,
 external_system_log_id Integer NOT NULL,
 external_dealer_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_esy_external_dealer_log_1 ON esy_external_dealer_log (external_system_log_id)
;

CREATE INDEX idx_esy_external_dealer_log_2 ON esy_external_dealer_log (external_dealer_id)
;

ALTER TABLE esy_external_dealer_log ADD CONSTRAINT pk_esy_external_dealer_log PRIMARY KEY (external_dealer_log_id)
;

ALTER TABLE esy_external_dealer_log ADD CONSTRAINT ak_esy_external_dealer_log_1 UNIQUE (external_system_log_id,external_dealer_id)
;

CREATE TRIGGER ti_esy_external_dealer_log
  BEFORE INSERT
  ON esy_external_dealer_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_esy_external_dealer_log
  BEFORE UPDATE
  ON esy_external_dealer_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE esy_external_sales_area(
 external_sales_area_id Integer NOT NULL,
 external_system_id Integer NOT NULL,
 sales_area_id Integer NOT NULL,
 external_data_ident Character varying(30),
 external_data_changed_at Timestamp(3),
 last_external_import_log_id Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE UNIQUE INDEX uidx_esy_external_sales_area_1 ON esy_external_sales_area (external_system_id,external_data_ident)
WHERE external_data_ident is not null
;

CREATE INDEX idx_esy_external_sales_area_1 ON esy_external_sales_area (external_system_id)
;

CREATE INDEX idx_esy_external_sales_area_2 ON esy_external_sales_area (sales_area_id)
;

CREATE INDEX idx_esy_external_sales_area_3 ON esy_external_sales_area (last_external_import_log_id)
;

ALTER TABLE esy_external_sales_area ADD CONSTRAINT pk_esy_external_sales_area PRIMARY KEY (external_sales_area_id)
;

ALTER TABLE esy_external_sales_area ADD CONSTRAINT ak_esy_external_sales_area_1 UNIQUE (external_system_id,sales_area_id)
;

CREATE TRIGGER ti_esy_external_sales_area
  BEFORE INSERT
  ON esy_external_sales_area
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_esy_external_sales_area
  BEFORE UPDATE
  ON esy_external_sales_area
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE esy_external_sales_area_log(
 external_sales_area_log_id Integer NOT NULL,
 external_system_log_id Integer NOT NULL,
 external_sales_area_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_esy_external_sales_area_log_1 ON esy_external_sales_area_log (external_system_log_id)
;

CREATE INDEX idx_esy_external_sales_area_log_2 ON esy_external_sales_area_log (external_sales_area_id)
;

ALTER TABLE esy_external_sales_area_log ADD CONSTRAINT pk_esy_external_sales_area_log PRIMARY KEY (external_sales_area_log_id)
;

ALTER TABLE esy_external_sales_area_log ADD CONSTRAINT ak_esy_external_sales_area_log_1 UNIQUE (external_system_log_id,external_sales_area_id)
;

CREATE TRIGGER ti_esy_external_sales_area_log
  BEFORE INSERT
  ON esy_external_sales_area_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_esy_external_sales_area_log
  BEFORE UPDATE
  ON esy_external_sales_area_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE esy_external_region_log(
 external_region_log_id Integer NOT NULL,
 external_system_log_id Integer NOT NULL,
 external_region_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_esy_external_region_log_1 ON esy_external_region_log (external_system_log_id)
;

CREATE INDEX idx_esy_external_region_log_2 ON esy_external_region_log (external_region_id)
;

ALTER TABLE esy_external_region_log ADD CONSTRAINT pk_esy_external_region_log PRIMARY KEY (external_region_log_id)
;

ALTER TABLE esy_external_region_log ADD CONSTRAINT ak_esy_external_region_log_1 UNIQUE (external_system_log_id,external_region_id)
;

CREATE TRIGGER ti_esy_external_region_log
  BEFORE INSERT
  ON esy_external_region_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_esy_external_region_log
  BEFORE UPDATE
  ON esy_external_region_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE esy_external_region(
 external_region_id Integer NOT NULL,
 external_system_id Integer NOT NULL,
 region_id Integer NOT NULL,
 external_data_ident Character varying(30),
 external_data_changed_at Timestamp(3),
 last_external_import_log_id Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE UNIQUE INDEX uidx_esy_external_region_1 ON esy_external_region (external_system_id,external_data_ident)
WHERE external_data_ident is not null
;

CREATE INDEX idx_esy_external_region_1 ON esy_external_region (external_system_id)
;

CREATE INDEX idx_esy_external_region_2 ON esy_external_region (region_id)
;

CREATE INDEX idx_esy_external_region_3 ON esy_external_region (last_external_import_log_id)
;

ALTER TABLE esy_external_region ADD CONSTRAINT pk_esy_external_region PRIMARY KEY (external_region_id)
;

ALTER TABLE esy_external_region ADD CONSTRAINT ak_esy_external_region_1 UNIQUE (external_system_id,region_id)
;

CREATE TRIGGER ti_esy_external_region
  BEFORE INSERT
  ON esy_external_region
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_esy_external_region
  BEFORE UPDATE
  ON esy_external_region
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE ecu_external_customer_log(
 external_customer_log_id Integer NOT NULL,
 external_system_log_id Integer NOT NULL,
 external_customer_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_ecu_external_customer_log_1 ON ecu_external_customer_log (external_system_log_id)
;

CREATE INDEX idx_ecu_external_customer_log_2 ON ecu_external_customer_log (external_customer_id)
;

ALTER TABLE ecu_external_customer_log ADD CONSTRAINT pk_ecu_external_customer_log PRIMARY KEY (external_customer_log_id)
;

ALTER TABLE ecu_external_customer_log ADD CONSTRAINT ak_ecu_external_customer_log_1 UNIQUE (external_system_log_id,external_customer_id)
;

CREATE TRIGGER ti_ecu_external_customer_log
  BEFORE INSERT
  ON ecu_external_customer_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_ecu_external_customer_log
  BEFORE UPDATE
  ON ecu_external_customer_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE ecu_external_customer_person_log(
 external_customer_person_log_id Integer NOT NULL,
 external_system_log_id Integer NOT NULL,
 external_customer_person_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_ecu_external_customer_person_log_1 ON ecu_external_customer_person_log (external_system_log_id)
;

CREATE INDEX idx_ecu_external_customer_person_log_2 ON ecu_external_customer_person_log (external_customer_person_id)
;

ALTER TABLE ecu_external_customer_person_log ADD CONSTRAINT pk_ecu_external_customer_person_log PRIMARY KEY (external_customer_person_log_id)
;

ALTER TABLE ecu_external_customer_person_log ADD CONSTRAINT ak_ecu_external_customer_person_log_1 UNIQUE (external_system_log_id,external_customer_person_id)
;

CREATE TRIGGER ti_ecu_external_customer_person_log
  BEFORE INSERT
  ON ecu_external_customer_person_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_ecu_external_customer_person_log
  BEFORE UPDATE
  ON ecu_external_customer_person_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE epr_external_protocol(
 external_protocol_id Integer NOT NULL,
 external_system_id Integer NOT NULL,
 protocol_id Integer NOT NULL,
 external_data_ident Character varying(30),
 external_data_changed_at Timestamp(3),
 is_export_required Boolean NOT NULL,
 last_external_export_log_id Integer,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE UNIQUE INDEX uidx_epr_external_protocol_1 ON epr_external_protocol (external_system_id,external_data_ident)
WHERE external_data_ident is not null
;

CREATE INDEX idx_epr_external_protocol_1 ON epr_external_protocol (external_system_id)
;

CREATE INDEX idx_epr_external_protocol_2 ON epr_external_protocol (protocol_id)
;

CREATE INDEX idx_epr_external_protocol_3 ON epr_external_protocol (last_external_export_log_id)
;

ALTER TABLE epr_external_protocol ADD CONSTRAINT pk_epr_external_protocol PRIMARY KEY (external_protocol_id)
;

ALTER TABLE epr_external_protocol ADD CONSTRAINT ak_epr_external_protocol_1 UNIQUE (external_system_id,protocol_id)
;

CREATE TRIGGER ti_epr_external_protocol
  BEFORE INSERT
  ON epr_external_protocol
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_epr_external_protocol
  BEFORE UPDATE
  ON epr_external_protocol
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE epr_external_protocol_log(
 external_protocol_log_id Integer NOT NULL,
 external_system_log_id Integer NOT NULL,
 external_protocol_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_epr_external_protocol_log_1 ON epr_external_protocol_log (external_system_log_id)
;

CREATE INDEX idx_epr_external_protocol_log_2 ON epr_external_protocol_log (external_protocol_id)
;

ALTER TABLE epr_external_protocol_log ADD CONSTRAINT pk_epr_external_protocol_log PRIMARY KEY (external_protocol_log_id)
;

ALTER TABLE epr_external_protocol_log ADD CONSTRAINT ak_epr_external_protocol_log_1 UNIQUE (external_system_log_id,external_protocol_id)
;

CREATE TRIGGER ti_epr_external_protocol_log
  BEFORE INSERT
  ON epr_external_protocol_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_epr_external_protocol_log
  BEFORE UPDATE
  ON epr_external_protocol_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE epr_external_protocol_leaser(
 external_protocol_leaser_id Integer NOT NULL,
 external_system_id Integer NOT NULL,
 protocol_leaser_id Integer NOT NULL,
 external_data_ident Character varying(30),
 external_data_changed_at Timestamp(3),
 is_export_required Boolean NOT NULL,
 last_external_export_log_id Integer,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE UNIQUE INDEX uidx_epr_external_protocol_leaser_1 ON epr_external_protocol_leaser (external_system_id,external_data_ident)
WHERE external_data_ident is not null
;

CREATE INDEX idx_epr_external_protocol_leaser_1 ON epr_external_protocol_leaser (external_system_id)
;

CREATE INDEX idx_epr_external_protocol_leaser_2 ON epr_external_protocol_leaser (protocol_leaser_id)
;

CREATE INDEX idx_epr_external_protocol_leaser_3 ON epr_external_protocol_leaser (last_external_export_log_id)
;

ALTER TABLE epr_external_protocol_leaser ADD CONSTRAINT pk_epr_external_protocol_leaser PRIMARY KEY (external_protocol_leaser_id)
;

ALTER TABLE epr_external_protocol_leaser ADD CONSTRAINT ak_epr_external_protocol_leaser_1 UNIQUE (external_system_id,protocol_leaser_id)
;

CREATE TRIGGER ti_epr_external_protocol_leaser
  BEFORE INSERT
  ON epr_external_protocol_leaser
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_epr_external_protocol_leaser
  BEFORE UPDATE
  ON epr_external_protocol_leaser
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE epr_external_protocol_leaser_log(
 external_protocol_leaser_log_id Integer NOT NULL,
 external_system_log_id Integer NOT NULL,
 external_protocol_leaser_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_epr_external_protocol_leaser_log_1 ON epr_external_protocol_leaser_log (external_system_log_id)
;

CREATE INDEX idx_epr_external_protocol_leaser_log_2 ON epr_external_protocol_leaser_log (external_protocol_leaser_id)
;

ALTER TABLE epr_external_protocol_leaser_log ADD CONSTRAINT pk_epr_external_protocol_leaser_log PRIMARY KEY (external_protocol_leaser_log_id)
;

ALTER TABLE epr_external_protocol_leaser_log ADD CONSTRAINT ak_epr_external_protocol_leaser_log_1 UNIQUE (external_system_log_id,external_protocol_leaser_id)
;

CREATE TRIGGER ti_epr_external_protocol_leaser_log
  BEFORE INSERT
  ON epr_external_protocol_leaser_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_epr_external_protocol_leaser_log
  BEFORE UPDATE
  ON epr_external_protocol_leaser_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dsy_user_number_sequence(
 user_number_sequence_id Integer NOT NULL,
 next_user_number Integer NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

ALTER TABLE dsy_user_number_sequence ADD CONSTRAINT pk_dsy_user_number_sequence PRIMARY KEY (user_number_sequence_id)
;

CREATE TRIGGER ti_dsy_user_number_sequence
  BEFORE INSERT
  ON dsy_user_number_sequence
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dsy_user_number_sequence
  BEFORE UPDATE
  ON dsy_user_number_sequence
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


ALTER TABLE esy_external_dealer_person_log ADD CONSTRAINT rel_dsy_external_dealer_person_log_1 FOREIGN KEY (external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_external_dealer_person_log ADD CONSTRAINT rel_dsy_external_dealer_person_log_2 FOREIGN KEY (external_dealer_person_id) REFERENCES esy_external_dealer_person (external_dealer_person_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_external_dealer_person ADD CONSTRAINT rel_dsy_external_dealer_person_3 FOREIGN KEY (last_external_import_log_id) REFERENCES esy_external_dealer_person_log (external_dealer_person_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_external_dealer ADD CONSTRAINT rel_esy_external_dealer_1 FOREIGN KEY (external_system_id) REFERENCES lsy_external_system (external_system_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_external_dealer ADD CONSTRAINT rel_esy_external_dealer_2 FOREIGN KEY (dealer_id) REFERENCES dsy_dealer (dealer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_external_dealer_log ADD CONSTRAINT rel_esy_external_dealer_log_1 FOREIGN KEY (external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_external_dealer_log ADD CONSTRAINT rel_esy_external_dealer_log_2 FOREIGN KEY (external_dealer_id) REFERENCES esy_external_dealer (external_dealer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_external_dealer ADD CONSTRAINT rel_esy_external_dealer_3 FOREIGN KEY (last_external_import_log_id) REFERENCES esy_external_dealer_log (external_dealer_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_external_sales_area ADD CONSTRAINT rel_esy_external_sales_area_1 FOREIGN KEY (external_system_id) REFERENCES lsy_external_system (external_system_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_external_sales_area ADD CONSTRAINT rel_esy_external_sales_area_2 FOREIGN KEY (sales_area_id) REFERENCES lsy_sales_area (sales_area_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_external_sales_area_log ADD CONSTRAINT rel_esy_external_sales_area_log_1 FOREIGN KEY (external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_external_sales_area_log ADD CONSTRAINT rel_esy_external_sales_area_log_2 FOREIGN KEY (external_sales_area_id) REFERENCES esy_external_sales_area (external_sales_area_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_external_sales_area ADD CONSTRAINT rel_esy_external_sales_area_3 FOREIGN KEY (last_external_import_log_id) REFERENCES esy_external_sales_area_log (external_sales_area_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_external_region_log ADD CONSTRAINT rel_esy_external_region_log_2 FOREIGN KEY (external_region_id) REFERENCES esy_external_region (external_region_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_external_region ADD CONSTRAINT rel_esy_external_region_3 FOREIGN KEY (last_external_import_log_id) REFERENCES esy_external_region_log (external_region_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_external_region_log ADD CONSTRAINT rel_esy_external_region_log_1 FOREIGN KEY (external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_external_region ADD CONSTRAINT rel_esy_external_region_1 FOREIGN KEY (external_system_id) REFERENCES lsy_external_system (external_system_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_external_region ADD CONSTRAINT rel_esy_external_region_2 FOREIGN KEY (region_id) REFERENCES lsy_region (region_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE ecu_external_customer_log ADD CONSTRAINT rel_ecu_external_customer_log_1 FOREIGN KEY (external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE ecu_external_customer_log ADD CONSTRAINT rel_ecu_external_customer_log_2 FOREIGN KEY (external_customer_id) REFERENCES ecu_external_customer (external_customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE ecu_external_customer ADD CONSTRAINT rel_ecu_external_customer_4 FOREIGN KEY (last_external_export_log_id) REFERENCES ecu_external_customer_log (external_customer_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE ecu_external_customer_person_log ADD CONSTRAINT rel_ecu_external_customer_person_log_1 FOREIGN KEY (external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE ecu_external_customer_person_log ADD CONSTRAINT rel_ecu_external_customer_person_log_2 FOREIGN KEY (external_customer_person_id) REFERENCES ecu_external_customer_person (external_customer_person_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE ecu_external_customer_person ADD CONSTRAINT rel_ecu_external_customer_person_4 FOREIGN KEY (last_external_export_log_id) REFERENCES ecu_external_customer_person_log (external_customer_person_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE ecu_external_customer_person ADD CONSTRAINT rel_ecu_external_customer_person_3 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE ecu_external_customer ADD CONSTRAINT rel_ecu_external_customer_3 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE epr_external_protocol_log ADD CONSTRAINT rel_epr_external_protocol_log_2 FOREIGN KEY (external_protocol_id) REFERENCES epr_external_protocol (external_protocol_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE epr_external_protocol ADD CONSTRAINT rel_epr_external_protocol_3 FOREIGN KEY (last_external_export_log_id) REFERENCES epr_external_protocol_log (external_protocol_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE epr_external_protocol_log ADD CONSTRAINT rel_epr_external_protocol_log_1 FOREIGN KEY (external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE epr_external_protocol ADD CONSTRAINT rel_epr_external_protocol_1 FOREIGN KEY (external_system_id) REFERENCES lsy_external_system (external_system_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE epr_external_protocol ADD CONSTRAINT rel_epr_external_protocol_2 FOREIGN KEY (protocol_id) REFERENCES dpr_protocol (protocol_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE epr_external_protocol_leaser ADD CONSTRAINT rel_epr_external_protocol_leaser_3 FOREIGN KEY (last_external_export_log_id) REFERENCES epr_external_protocol_leaser_log (external_protocol_leaser_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE epr_external_protocol_leaser_log ADD CONSTRAINT rel_epr_external_protocol_leaser_log_2 FOREIGN KEY (external_protocol_leaser_id) REFERENCES epr_external_protocol_leaser (external_protocol_leaser_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE epr_external_protocol_leaser_log ADD CONSTRAINT rel_epr_external_protocol_leaser_log_1 FOREIGN KEY (external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE epr_external_protocol_leaser ADD CONSTRAINT rel_epr_external_protocol_leaser_1 FOREIGN KEY (external_system_id) REFERENCES lsy_external_system (external_system_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE epr_external_protocol_leaser ADD CONSTRAINT rel_epr_external_protocol_leaser_2 FOREIGN KEY (protocol_leaser_id) REFERENCES dpr_protocol_leaser (protocol_leaser_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

