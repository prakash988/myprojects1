/*
  Alter database objects

  (c) 2020 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_dealer_for_grid;

ALTER TABLE dsy_dealer DROP CONSTRAINT rel_dsy_dealer_4;
ALTER TABLE dsy_dealer DROP CONSTRAINT rel_dsy_dealer_3;
DROP INDEX idx_dsy_dealer_4;
DROP INDEX idx_dsy_dealer_3;

DROP TRIGGER tu_lsy_used_car_dealer_type ON lsy_used_car_dealer_type;
DROP TRIGGER ti_lsy_used_car_dealer_type ON lsy_used_car_dealer_type;
ALTER TABLE lsy_used_car_dealer_type DROP CONSTRAINT ak_lsy_used_car_dealer_type_1;
ALTER TABLE lsy_used_car_dealer_type DROP CONSTRAINT pk_lsy_used_car_dealer_type;
DROP TABLE lsy_used_car_dealer_type;

DROP TRIGGER tu_lsy_dealer_status ON lsy_dealer_status;
DROP TRIGGER ti_lsy_dealer_status ON lsy_dealer_status;
ALTER TABLE lsy_dealer_status DROP CONSTRAINT ak_lsy_dealer_status_1;
ALTER TABLE lsy_dealer_status DROP CONSTRAINT pk_lsy_dealer_status;
DROP TABLE lsy_dealer_status;

DROP SEQUENCE s_lsy_used_car_dealer_type;
DROP SEQUENCE s_lsy_dealer_status;

CREATE SEQUENCE s_dsy_external_system_log_item
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_esy_arcad_actor_zone
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_esy_arcad_zone
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_esy_arcad_region
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dsy_transaction
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


ALTER TABLE dsy_dealer DROP COLUMN dealer_status_id;
ALTER TABLE dsy_dealer DROP COLUMN used_car_dealer_type_id;

ALTER TABLE dsy_dealer RENAME COLUMN sales_contract TO new_cars_activities;
ALTER TABLE dsy_dealer RENAME COLUMN service_contract TO after_sales_activities;
ALTER TABLE dsy_dealer RENAME COLUMN spare_parts_sales_contract TO spare_parts_activities;


ALTER TABLE dsy_dealer 
 ADD COLUMN dealer_short_name Character varying(50),
 ADD COLUMN company_name Character varying(100),
 ADD COLUMN siren_code Character varying(30),
 ADD COLUMN fiscal_code Character varying(30),
 ADD COLUMN tax_code Character varying(30),
 ADD COLUMN location Character varying(50),
 ADD COLUMN province Character varying(50),
 ADD COLUMN country_id Integer,
 ADD COLUMN language_id Integer,
 ADD COLUMN dealer_type_code Character varying(30),
 ADD COLUMN active Boolean,
 ADD COLUMN new_cars_activities_valid_since Timestamp(3),
 ADD COLUMN new_cars_activities_valid_until Timestamp(3),
 ADD COLUMN new_cars_activities_terminated_at Timestamp(3),
 ADD COLUMN used_cars_activities Boolean,
 ADD COLUMN used_cars_activities_valid_since Timestamp(3),
 ADD COLUMN used_cars_activities_valid_until Timestamp(3),
 ADD COLUMN used_cars_activities_terminated_at Timestamp(3),
 ADD COLUMN after_sales_activities_valid_since Timestamp(3),
 ADD COLUMN after_sales_activities_valid_until Timestamp(3),
 ADD COLUMN after_sales_activities_terminated_at Timestamp(3),
 ADD COLUMN spare_parts_activities_valid_since Timestamp(3),
 ADD COLUMN spare_parts_activities_valid_until Timestamp(3),
 ADD COLUMN spare_parts_activities_terminated_at Timestamp(3),
 ADD COLUMN arcad_created_at Timestamp(3),
 ADD COLUMN arcad_terminated_at Timestamp(3)
;

begin transaction;

update dsy_dealer
set active = true, used_cars_activities = false;

commit;

ALTER TABLE dsy_dealer ALTER COLUMN used_cars_activities SET NOT NULL;
ALTER TABLE dsy_dealer ALTER COLUMN used_cars_activities SET NOT NULL;

CREATE INDEX idx_dsy_dealer_3 ON dsy_dealer (country_id);
CREATE INDEX idx_dsy_dealer_4 ON dsy_dealer (language_id);


ALTER TABLE lsy_sales_area ADD valid_until Timestamp(3);

ALTER TABLE lsy_region ADD valid_until Timestamp(3);


ALTER TABLE dsy_external_system_log ADD started_at Timestamp(3);

begin transaction;

update dsy_external_system_log 
set started_at = performed_at;

commit;

ALTER TABLE dsy_external_system_log ALTER COLUMN started_at SET NOT NULL;

ALTER TABLE esy_arcad_actor RENAME COLUMN code_acteur TO rrdi_number;
ALTER TABLE esy_arcad_actor ADD last_external_system_log_id Integer;

CREATE TABLE dsy_external_system_log_item(
 external_system_log_item_id Integer NOT NULL,
 external_system_log_id Integer NOT NULL,
 market_id Integer,
 market_mandant_id Integer,
 data_context_code Character varying(30),
 inserted_record_count Integer NOT NULL,
 updated_record_count Integer NOT NULL,
 deleted_record_count Integer NOT NULL,
 failed_record_count Integer NOT NULL,
 operation_result Text,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
 CONSTRAINT check_dsy_external_system_log_item_1 CHECK ((market_id is null and market_mandant_id is null) or (market_id is not null))
)
WITH (
 autovacuum_enabled=true)
;


CREATE UNIQUE INDEX uidx_dsy_external_system_log_item_1 ON dsy_external_system_log_item (external_system_log_id,market_id,market_mandant_id,data_context_code)
;

CREATE INDEX idx_dsy_external_system_log_item_1 ON dsy_external_system_log_item (external_system_log_id)
;

CREATE INDEX idx_dsy_external_system_log_item_2 ON dsy_external_system_log_item (market_id)
;

CREATE INDEX idx_dsy_external_system_log_item_3 ON dsy_external_system_log_item (market_mandant_id)
;

ALTER TABLE dsy_external_system_log_item ADD CONSTRAINT pk_dsy_external_system_log_item PRIMARY KEY (external_system_log_item_id)
;

CREATE TRIGGER ti_dsy_external_system_log_item
  BEFORE INSERT
  ON dsy_external_system_log_item
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dsy_external_system_log_item
  BEFORE UPDATE
  ON dsy_external_system_log_item
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE esy_arcad_actor_zone(
 arcad_assignment_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 rrdi_number Character varying(10) NOT NULL,
 nature_code Character varying(2) NOT NULL,
 zone_code Character varying(4) NOT NULL,
 region_code Character varying(4),
 business_type Character varying(2),
 created_at Timestamp(3) NOT NULL,
 changed_at Timestamp(3) NOT NULL,
 valid_until Timestamp(3),
 last_external_system_log_id Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;


CREATE INDEX idx_esy_arcad_actor_zone_1 ON esy_arcad_actor_zone (market_mandant_id)
;

CREATE INDEX idx_esy_arcad_actor_zone_2 ON esy_arcad_actor_zone (last_external_system_log_id)
;

ALTER TABLE esy_arcad_actor_zone ADD CONSTRAINT pk_esy_arcad_actor_zone PRIMARY KEY (arcad_assignment_id)
;

ALTER TABLE esy_arcad_actor_zone ADD CONSTRAINT ak_esy_arcad_actor_zone UNIQUE (market_mandant_id,rrdi_number,nature_code,zone_code,created_at)
;

CREATE TRIGGER ti_esy_arcad_actor_zone
  BEFORE INSERT
  ON esy_arcad_actor_zone
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_esy_arcad_actor_zone
  BEFORE UPDATE
  ON esy_arcad_actor_zone
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE esy_arcad_zone(
 arcad_zone_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 zone_code Character varying(4) NOT NULL,
 region_code Character varying(4),
 business_type Character varying(2) NOT NULL,
 zone_name Character varying(20),
 linked_rrdi_number Character varying(10),
 responsible_user_ident Character varying(7),
 created_at Timestamp(3) NOT NULL,
 changed_at Timestamp(3) NOT NULL,
 valid_until Timestamp(3),
 last_external_system_log_id Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_esy_arcad_zone_1 ON esy_arcad_zone (market_mandant_id)
;

CREATE INDEX idx_esy_arcad_zone_2 ON esy_arcad_zone (last_external_system_log_id)
;

ALTER TABLE esy_arcad_zone ADD CONSTRAINT pk_esy_arcad_zone PRIMARY KEY (arcad_zone_id)
;

ALTER TABLE esy_arcad_zone ADD CONSTRAINT ak_esy_arcad_zone_1 UNIQUE (market_mandant_id,zone_code,business_type,created_at)
;

CREATE TRIGGER ti_esy_arcad_zone
  BEFORE INSERT
  ON esy_arcad_zone
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_esy_arcad_zone
  BEFORE UPDATE
  ON esy_arcad_zone
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE esy_arcad_region(
 arcad_region_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 region_code Character varying(4) NOT NULL,
 business_type Character varying(2) NOT NULL,
 region_name Character varying(20),
 linked_rrdi_number Character varying(10),
 responsible_user_ident Character varying(7),
 created_at Timestamp(3) NOT NULL,
 changed_at Character varying(100) NOT NULL,
 valid_until Timestamp(3),
 last_external_system_log_id Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_esy_arcad_region_1 ON esy_arcad_region (market_mandant_id)
;

CREATE INDEX idx_esy_arcad_region_2 ON esy_arcad_region (last_external_system_log_id)
;

ALTER TABLE esy_arcad_region ADD CONSTRAINT pk_esy_arcad_region PRIMARY KEY (arcad_region_id)
;

ALTER TABLE esy_arcad_region ADD CONSTRAINT ak_esy_arcad_region_1 UNIQUE (market_mandant_id,region_code,business_type,created_at)
;

CREATE TRIGGER ti_esy_arcad_region
  BEFORE INSERT
  ON esy_arcad_region
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_esy_arcad_region
  BEFORE UPDATE
  ON esy_arcad_region
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dsy_transaction(
 transaction_id Integer NOT NULL,
 user_session_id Integer NOT NULL,
 transaction_code Character varying(100) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dsy_transaction_1 ON dsy_transaction (user_session_id)
;

ALTER TABLE dsy_transaction ADD CONSTRAINT pk_dsy_transaction PRIMARY KEY (transaction_id)
;

ALTER TABLE dsy_transaction ADD CONSTRAINT ak_dsy_transaction_1 UNIQUE (user_session_id,transaction_code)
;

CREATE TRIGGER ti_dsy_transaction
  BEFORE INSERT
  ON dsy_transaction
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dsy_transaction
  BEFORE UPDATE
  ON dsy_transaction
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


DROP INDEX uidx_dcu_customer_1;

CREATE UNIQUE INDEX uidx_dcu_customer_1 ON dcu_customer (market_id,customer_national_ident)
WHERE customer_national_ident is not null and master_customer_id is null;

ALTER TABLE dcu_customer DROP CONSTRAINT customer_type_check;
ALTER TABLE dcu_customer ADD CONSTRAINT customer_type_check CHECK (customer_type in ('C', 'P', 'F', 'E', 'L'));


CREATE VIEW v_dealer_for_grid
 AS
select 
  d.dealer_id as dealer_id,
  mm.market_id as market_id,
  mm.mandant_id as mandant_id,
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,
  d.dealer_number as dealer_number,
  d.dealer_name as dealer_name,
  d.active as active,
  d.city as city,
  d.zip as zip,      
  kamd.kam_district_name as kam_district_name, 
  sa.sales_area_name as sales_area_name, 
  resolveDisplayName(kamu.first_name, kamu.last_name) as responsible_kam_user_name,
  resolveDisplayName(zmu.first_name, zmu.last_name) as responsible_zone_manager_user_name
  
from dsy_dealer d
     join lsy_market_mandant mm on (mm.market_mandant_id = d.market_mandant_id)
	 join lsy_market mk on (mk.market_id = mm.market_id)
	 join lsy_mandant md on (md.mandant_id = mm.mandant_id)
     left outer join lsy_kam_district kamd on (kamd.kam_district_id = coalesce(d.preferred_kam_district_id, d.kam_district_id))
     left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(d.preferred_sales_area_id, d.sales_area_id))
     left outer join dsy_user_kam_district kamud on (kamud.kam_district_id = kamd.kam_district_id)
     left outer join dsy_user kamu on (kamu.user_id = kamud.user_id)   
     left outer join dsy_user_sales_area zmusa on (zmusa.sales_area_id = sa.sales_area_id)
     left outer join dsy_user zmu on (zmu.user_id = zmusa.user_id)   
;


ALTER TABLE dsy_external_system_log_item ADD CONSTRAINT rel_dsy_external_system_log_item_1 FOREIGN KEY (external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsy_external_system_log_item ADD CONSTRAINT rel_dsy_external_system_log_item_2 FOREIGN KEY (market_id) REFERENCES lsy_market (market_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsy_external_system_log_item ADD CONSTRAINT rel_dsy_external_system_log_item_3 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_arcad_actor ADD CONSTRAINT rel_esy_arcad_actor_2 FOREIGN KEY (last_external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_arcad_actor_zone ADD CONSTRAINT rel_esy_arcad_actor_zone_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_arcad_actor_zone ADD CONSTRAINT rel_esy_arcad_actor_zone_2 FOREIGN KEY (last_external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_arcad_zone ADD CONSTRAINT rel_esy_arcad_zone_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_arcad_zone ADD CONSTRAINT rel_esy_arcad_zone_2 FOREIGN KEY (last_external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_arcad_region ADD CONSTRAINT rel_esy_arcad_region_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_arcad_region ADD CONSTRAINT rel_esy_arcad_region_2 FOREIGN KEY (last_external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsy_dealer ADD CONSTRAINT rel_dsy_dealer_3 FOREIGN KEY (country_id) REFERENCES lsy_country (country_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsy_dealer ADD CONSTRAINT rel_dsy_dealer_4 FOREIGN KEY (language_id) REFERENCES lsy_language (language_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsy_transaction ADD CONSTRAINT rel_dsy_transaction_1 FOREIGN KEY (user_session_id) REFERENCES dsy_user_session (user_session_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
