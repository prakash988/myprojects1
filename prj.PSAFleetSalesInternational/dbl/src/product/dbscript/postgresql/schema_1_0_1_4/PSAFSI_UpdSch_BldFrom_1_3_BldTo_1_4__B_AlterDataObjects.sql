/*
  Alter database objects

  (c) 2020 Baader Computer, Roman Kunovsky

*/

ALTER TABLE eca_external_car_lcdv_code DROP CONSTRAINT rel_eca_external_car_lcdv_code_1;
DROP INDEX idx_eca_external_car_lcdv_code_1;
ALTER TABLE eca_external_car_lcdv_code DROP CONSTRAINT ak_eca_external_car_lcdv_code_1;

ALTER TABLE esy_external_bank_product DROP CONSTRAINT rel_esy_external_bank_product_1;
DROP INDEX idx_esy_external_bank_product_1;

ALTER TABLE dca_car_bonus_application DROP CONSTRAINT rel_dca_car_bonus_application_6;
DROP INDEX idx_dca_car_bonus_application_6;
ALTER TABLE dca_car_bonus_application DROP CONSTRAINT ak_dca_car_bonus_application_1;

ALTER TABLE eca_external_car_property DROP CONSTRAINT rel_eca_external_car_property_1;
DROP INDEX idx_eca_external_car_property_1;
ALTER TABLE eca_external_car_property DROP CONSTRAINT ak_eca_external_car_property_1;

ALTER TABLE eca_external_car_utilization DROP CONSTRAINT rel_eca_external_car_utilization_1;
DROP INDEX idx_eca_external_car_utilization_1;
ALTER TABLE eca_external_car_utilization DROP CONSTRAINT ak_eca_external_car_utilization_1;

ALTER TABLE eca_external_car_tax DROP CONSTRAINT rel_eca_external_car_tax_1;
DROP INDEX idx_eca_external_car_tax_1;
ALTER TABLE eca_external_car_tax DROP CONSTRAINT ak_eca_external_car_tax_1;

ALTER TABLE eca_external_car_fuel DROP CONSTRAINT rel_eca_external_car_fuel_1;
DROP INDEX idx_eca_external_car_fuel_1;
ALTER TABLE eca_external_car_fuel DROP CONSTRAINT ak_eca_external_car_fuel_1;

ALTER TABLE eca_external_car_line DROP CONSTRAINT rel_eca_external_car_line_1;
DROP INDEX idx_eca_external_car_line_1;
ALTER TABLE eca_external_car_line DROP CONSTRAINT ak_eca_external_car_line_1;

ALTER TABLE eca_external_car_model_version DROP CONSTRAINT rel_eca_external_car_model_version_1;
DROP INDEX idx_eca_external_car_model_version_1;
ALTER TABLE eca_external_car_model_version DROP CONSTRAINT ak_eca_external_car_model_version_1;

ALTER TABLE dca_car_model_number_sequence DROP CONSTRAINT rel_dca_car_model_number_sequence_1;
DROP INDEX idx_dca_car_model_number_sequence_1;
ALTER TABLE dca_car_model_number_sequence DROP CONSTRAINT ak_dca_car_model_number_sequence_1;

ALTER TABLE lca_car_model_set DROP CONSTRAINT rel_lca_car_model_set_1;
DROP INDEX idx_lca_car_model_set_1;
ALTER TABLE lca_car_model_set DROP CONSTRAINT ak_lca_car_model_set_2;
ALTER TABLE lca_car_model_set DROP CONSTRAINT ak_lca_car_model_set_1;

ALTER TABLE lsy_zip_sales_area DROP CONSTRAINT rel_lsy_zip_sales_area_1;
DROP TRIGGER tu_lsy_zip_sales_area ON lsy_zip_sales_area;
DROP TRIGGER ti_lsy_zip_sales_area ON lsy_zip_sales_area;
DROP INDEX idx_lsy_zip_sales_area_1;
ALTER TABLE lsy_zip_sales_area DROP CONSTRAINT pk_lsy_zip_sales_area;

ALTER TABLE dsy_system_contact_person DROP CONSTRAINT rel_dsy_system_contact_person_1;
DROP INDEX idx_dsy_system_contact_person_1;

ALTER TABLE dca_car_bonus_application_number_sequence DROP CONSTRAINT rel_dca_car_bonus_application_number_sequence_1;
DROP INDEX idx_dca_car_bonus_application_number_sequence_1;

ALTER TABLE eca_external_car DROP CONSTRAINT rel_eca_external_car_1;
DROP INDEX idx_eca_external_car_1;
DROP INDEX uidx_eca_external_car_3;
DROP INDEX uidx_eca_external_car_2;
DROP INDEX uidx_eca_external_car_1;
ALTER TABLE eca_external_car DROP CONSTRAINT ak_eca_external_car_1;

ALTER TABLE lsy_region DROP CONSTRAINT rel_lsy_region_1;
DROP INDEX idx_lsy_region_1;
ALTER TABLE lsy_region DROP CONSTRAINT ak_lsy_region_1;

ALTER TABLE lca_car_model DROP CONSTRAINT rel_lca_car_model_1;
DROP INDEX idx_lca_car_model_1;
ALTER TABLE lca_car_model DROP CONSTRAINT ak_lca_car_model_1;

ALTER TABLE lcu_contract_type DROP CONSTRAINT rel_lcu_contract_type_1;
DROP INDEX idx_lcu_contract_type_1;
ALTER TABLE lcu_contract_type DROP CONSTRAINT ak_lcu_contract_type_1;

ALTER TABLE lcu_contract_type_group DROP CONSTRAINT rel_lcu_contract_type_group_1;
DROP TRIGGER tu_lcu_contract_type_group ON lcu_contract_type_group;
DROP TRIGGER ti_lcu_contract_type_group ON lcu_contract_type_group;
DROP INDEX idx_lcu_contract_type_group_1;
ALTER TABLE lcu_contract_type_group DROP CONSTRAINT ak_lcu_contract_type_group_1;
ALTER TABLE lcu_contract_type_group DROP CONSTRAINT pk_lcu_contract_type_group;
DROP VIEW v_contract_condition_for_grid;
DROP TABLE lcu_contract_type_group;

ALTER TABLE dco_contact_mandant_group DROP CONSTRAINT rel_dco_contact_mandant_group_3;
ALTER TABLE dco_contact_mandant_group DROP CONSTRAINT rel_dco_contact_mandant_group_2;
ALTER TABLE dco_contact_mandant_group DROP CONSTRAINT rel_dco_contact_mandant_group_1;
DROP TRIGGER tu_dco_contact_mandant_group ON dco_contact_mandant_group;
DROP TRIGGER ti_dco_contact_mandant_group ON dco_contact_mandant_group;
DROP INDEX uidx_dco_contact_mandant_group_3;
DROP INDEX uidx_dco_contact_mandant_group_2;
DROP INDEX uidx_dco_contact_mandant_group_1;
ALTER TABLE dco_contact_mandant_group DROP CONSTRAINT pk_dco_contact_mandant_group;
DROP TABLE dco_contact_mandant_group;

ALTER TABLE dcu_customer_mandant_group DROP CONSTRAINT rel_dcu_customer_mandant_group_3;
ALTER TABLE dcu_customer_mandant_group DROP CONSTRAINT rel_dcu_customer_mandant_group_2;
ALTER TABLE dcu_customer_mandant_group DROP CONSTRAINT rel_dcu_customer_mandant_group_1;
DROP TRIGGER tu_dcu_customer_mandant_group ON dcu_customer_mandant_group;
DROP TRIGGER ti_dcu_customer_mandant_group ON dcu_customer_mandant_group;
DROP INDEX uidx_dcu_customer_mandant_group_3;
DROP INDEX uidx_dcu_customer_mandant_group_2;
DROP INDEX uidx_dcu_customer_mandant_group_1;
ALTER TABLE dcu_customer_mandant_group DROP CONSTRAINT pk_dcu_customer_mandant_group;
DROP TABLE dcu_customer_mandant_group;

ALTER TABLE dco_contact_category DROP CONSTRAINT rel_dco_contact_category_1;
DROP INDEX idx_dco_contact_category_1;
ALTER TABLE dco_contact_category DROP CONSTRAINT ak_dco_contact_category_1;

ALTER TABLE dcu_customer DROP CONSTRAINT rel_dcu_customer_2;
ALTER TABLE dcu_customer DROP CONSTRAINT rel_dcu_customer_1;
ALTER TABLE dcu_customer DROP CONSTRAINT rel_dcu_customer_16;
ALTER TABLE dcu_customer DROP CONSTRAINT rel_dcu_customer_3;

DROP INDEX idx_dcu_customer_2;
DROP INDEX idx_dcu_customer_1;
DROP INDEX idx_dcu_customer_16;
DROP INDEX idx_dcu_customer_3;

ALTER TABLE lsy_sales_area DROP CONSTRAINT rel_lsy_sales_area_1;

DROP VIEW v_car_bonus_application_for_grid; 
DROP VIEW v_contract_for_grid; 
DROP VIEW v_dealer_for_grid; 
DROP VIEW v_customer_for_grid; 
DROP VIEW v_customer_performance_for_grid; 

ALTER TABLE dsy_user_sales_area
  DROP COLUMN mandant_id,
  DROP COLUMN responsibility_type
;

DROP INDEX idx_lsy_sales_area_1;
ALTER TABLE lsy_sales_area DROP CONSTRAINT ak_lsy_sales_area_1;

ALTER TABLE dsy_system_configuration DROP CONSTRAINT rel_dsy_system_configuration_1;
DROP INDEX uidx_dsy_system_configuration_1;


ALTER TABLE dsy_dealer DROP CONSTRAINT rel_dsy_dealer_2;
ALTER TABLE dsy_dealer DROP CONSTRAINT rel_dsy_dealer_7;
ALTER TABLE dsy_dealer DROP CONSTRAINT rel_dsy_dealer_8;
DROP INDEX idx_dsy_dealer_8;
DROP INDEX idx_dsy_dealer_7;
DROP INDEX idx_dsy_dealer_2;
ALTER TABLE dsy_dealer DROP CONSTRAINT ak_dsy_dealer_2;
ALTER TABLE dsy_dealer DROP CONSTRAINT ak_dsy_dealer_1;

ALTER TABLE dsy_user_role DROP CONSTRAINT ak_dsy_user_role_1;

ALTER TABLE dsy_user DROP CONSTRAINT ak_dsy_user_1;


DROP SEQUENCE s_lsy_zip_sales_area;
DROP SEQUENCE s_lcu_contract_type_group;
DROP SEQUENCE s_dco_contact_mandant_group;
DROP SEQUENCE s_dcu_customer_mandant_group;


CREATE SEQUENCE s_dsy_user_role_market_restriction
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dsy_user_role_market_mandant_restriction
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_lsy_zip_kam_district
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_lsy_kam_district
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dsy_user_kam_district
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


ALTER TABLE dsy_user ADD user_ident Character varying(50);

begin transaction;

update dsy_user
set user_ident = coalesce((select eu.user_ident from esy_sso_user eu where eu.user_id = dsy_user.user_id), login_name);

commit;

ALTER TABLE dsy_user ALTER COLUMN user_ident SET NOT NULL;
ALTER TABLE dsy_user ADD CONSTRAINT ak_dsy_user_1 UNIQUE (user_ident);


ALTER TABLE lsy_zip_sales_area RENAME COLUMN zip_sales_area_id TO zip_kam_district_id;
ALTER TABLE lsy_zip_sales_area RENAME COLUMN sales_area_id TO kam_district_id;
ALTER TABLE lsy_zip_sales_area RENAME TO lsy_zip_kam_district;

CREATE INDEX idx_lsy_zip_kam_district_1 ON lsy_zip_kam_district (kam_district_id);
ALTER TABLE lsy_zip_kam_district ADD CONSTRAINT pk_lsy_zip_kam_district PRIMARY KEY (zip_kam_district_id);

CREATE TRIGGER ti_lsy_zip_kam_district
  BEFORE INSERT
  ON lsy_zip_kam_district
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lsy_zip_kam_district
  BEFORE UPDATE
  ON lsy_zip_kam_district
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


CREATE TABLE lsy_kam_district(
 kam_district_id Integer NOT NULL,
 market_id Integer NOT NULL,
 kam_district_code Character varying(30) NOT NULL,
 kam_district_name Character varying(50) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_lsy_kam_district_1 ON lsy_kam_district (market_id);
ALTER TABLE lsy_kam_district ADD CONSTRAINT pk_lsy_kam_district PRIMARY KEY (kam_district_id);

ALTER TABLE lsy_kam_district ADD CONSTRAINT ak_lsy_kam_district_1 UNIQUE (market_id,kam_district_code);

CREATE TRIGGER ti_lsy_kam_district
  BEFORE INSERT
  ON lsy_kam_district
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lsy_kam_district
  BEFORE UPDATE
  ON lsy_kam_district
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

begin transaction;

insert into lsy_kam_district (
 kam_district_id,
 market_id,
 kam_district_code,
 kam_district_name
)
select
  sales_area_id,
  2,
  sales_area_code,
  sales_area_name

from lsy_sales_area
where mandant_id = 1 and is_kam_sales_area = true;


commit;

begin transaction;

delete from lsy_zip_kam_district
where not exists (select 1 from lsy_kam_district where lsy_kam_district.kam_district_id = lsy_zip_kam_district.kam_district_id);

commit;

CREATE TABLE dsy_user_kam_district(
 user_kam_district_id Integer NOT NULL,
 user_id Integer NOT NULL,
 kam_district_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dsy_user_kam_district_1 ON dsy_user_kam_district (user_id);
CREATE INDEX idx_dsy_user_kam_district_2 ON dsy_user_kam_district (kam_district_id);

ALTER TABLE dsy_user_kam_district ADD CONSTRAINT pk_dsy_user_kam_district PRIMARY KEY (user_kam_district_id);
ALTER TABLE dsy_user_kam_district ADD CONSTRAINT ak_dsy_user_kam_district_1 UNIQUE (user_id,kam_district_id);

CREATE TRIGGER ti_dsy_user_kam_district
  BEFORE INSERT
  ON dsy_user_kam_district
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dsy_user_kam_district
  BEFORE UPDATE
  ON dsy_user_kam_district
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

begin transaction;

insert into dsy_user_kam_district (
 user_kam_district_id,
 user_id,
 kam_district_id)
select
  usa.user_sales_area_id,
  usa.user_id,
  usa.sales_area_id

from dsy_user_sales_area usa
where exists (select 1 from lsy_kam_district kd where kd.kam_district_id = usa.sales_area_id);

delete from dsy_user_sales_area
where exists (select 1 from lsy_sales_area sa where sa.is_kam_sales_area = true and sa.sales_area_id = dsy_user_sales_area.sales_area_id);

commit;

ALTER TABLE dsy_user_sales_area ADD CONSTRAINT ak_dsy_user_sales_area_1 UNIQUE (user_id,sales_area_id);


CREATE TABLE dsy_user_role_market_restriction(
 user_role_market_restriction_id Integer NOT NULL,
 user_role_id Integer NOT NULL,
 market_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dsy_user_role_market_restriction_1 ON dsy_user_role_market_restriction (user_role_id);
CREATE INDEX idx_dsy_user_role_market_restriction_2 ON dsy_user_role_market_restriction (market_id);

ALTER TABLE dsy_user_role_market_restriction ADD CONSTRAINT pk_dsy_user_role_market_restriction PRIMARY KEY (user_role_market_restriction_id);
ALTER TABLE dsy_user_role_market_restriction ADD CONSTRAINT ak_dsy_user_role_market_restriction_1 UNIQUE (user_role_id,market_id);

CREATE TRIGGER ti_dsy_user_role_market_restriction
  BEFORE INSERT
  ON dsy_user_role_market_restriction
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dsy_user_role_market_restriction
  BEFORE UPDATE
  ON dsy_user_role_market_restriction
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


CREATE TABLE dsy_user_role_market_mandant_restriction(
 user_role_market_mandant_restriction_id Integer NOT NULL,
 user_role_market_restriction_id Integer NOT NULL,
 mandant_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dsy_user_role_market_mandant_restriction_1 ON dsy_user_role_market_mandant_restriction (user_role_market_restriction_id);
CREATE INDEX idx_dsy_user_role_market_mandant_restriction_2 ON dsy_user_role_market_mandant_restriction (mandant_id);

ALTER TABLE dsy_user_role_market_mandant_restriction ADD CONSTRAINT pk_dsy_user_role_market_mandant_restriction PRIMARY KEY (user_role_market_mandant_restriction_id);
ALTER TABLE dsy_user_role_market_mandant_restriction ADD CONSTRAINT ak_dsy_user_role_market_mandant_restriction_1 UNIQUE (user_role_market_restriction_id,mandant_id);

CREATE TRIGGER ti_dsy_user_role_market_mandant_restriction
  BEFORE INSERT
  ON dsy_user_role_market_mandant_restriction
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dsy_user_role_market_mandant_restriction
  BEFORE UPDATE
  ON dsy_user_role_market_mandant_restriction
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

ALTER TABLE dsy_user_role ALTER COLUMN mandant_id DROP NOT NULL;


begin transaction;

insert into dsy_user_role_market_restriction (
  user_role_market_restriction_id,
  user_role_id,
  market_id)
select 
  ur.user_role_id,
  ur.user_role_id,
  2
from dsy_user_role ur
where ur.user_role_def_id = 5 and ur.user_role_id in (select min(ur2.user_role_id) from dsy_user_role ur2 where ur2.user_id = ur.user_id and ur2.user_role_def_id = ur.user_role_def_id );  
 

insert into dsy_user_role_market_mandant_restriction (
  user_role_market_mandant_restriction_id,
  user_role_market_restriction_id,
  mandant_id)
select
  ur.user_role_id,
  (select min(ur2.user_role_id) from dsy_user_role ur2 where ur2.user_id = ur.user_id and ur2.user_role_def_id = ur.user_role_def_id),
  ur.mandant_id
from dsy_user_role ur
where ur.user_role_def_id = 5;

delete from dsy_user_role
where user_role_def_id not in (8, 9, 10, 13, 14, 15, 16) and user_role_id not in (select min(ur2.user_role_id) from dsy_user_role ur2 where ur2.user_id = dsy_user_role.user_id and ur2.user_role_def_id = dsy_user_role.user_role_def_id );

update dsy_user_role
set mandant_id = null
where user_role_def_id not in (8, 9, 10, 13, 14, 15, 16);

commit;

ALTER TABLE dsy_user_role ADD CONSTRAINT ak_dsy_user_role_1 UNIQUE (user_id,user_role_def_id,market_id);



ALTER TABLE dsy_dealer RENAME COLUMN mandant_id TO market_mandant_id;
ALTER TABLE dsy_dealer RENAME COLUMN kam_sales_area_id TO kam_district_id;
ALTER TABLE dsy_dealer RENAME COLUMN preferred_kam_sales_area_id TO preferred_kam_district_id;

begin transaction;

update dsy_dealer
set market_mandant_id = (select mm.market_mandant_id from lsy_market_mandant mm where mm.mandant_id = dsy_dealer.market_mandant_id and mm.market_id = 2),
    kam_district_id = (select nsa.sales_area_id from lsy_sales_area sa join lsy_sales_area nsa on (nsa.mandant_id = 1 and nsa.sales_area_code = sa.sales_area_code) where sa.sales_area_id = dsy_dealer.kam_district_id),
    preferred_kam_district_id = (select nsa.sales_area_id from lsy_sales_area sa join lsy_sales_area nsa on (nsa.mandant_id = 1 and nsa.sales_area_code = sa.sales_area_code) where sa.sales_area_id = dsy_dealer.preferred_kam_district_id);

commit;

CREATE INDEX idx_dsy_dealer_2 ON dsy_dealer (market_mandant_id);
CREATE INDEX idx_dsy_dealer_7 ON dsy_dealer (kam_district_id);
CREATE INDEX idx_dsy_dealer_8 ON dsy_dealer (preferred_kam_district_id);

ALTER TABLE dsy_dealer ADD CONSTRAINT ak_dsy_dealer_1 UNIQUE (market_mandant_id,dealer_number);
ALTER TABLE dsy_dealer ADD CONSTRAINT ak_dsy_dealer_2 UNIQUE (market_mandant_id,rrdi_number);


ALTER TABLE dsy_system_configuration RENAME COLUMN mandant_id TO market_mandant_id;

begin transaction;

update dsy_system_configuration
set market_mandant_id = (select mm.market_mandant_id from lsy_market_mandant mm where mm.mandant_id = dsy_system_configuration.market_mandant_id and mm.market_id = 2);

commit;

CREATE UNIQUE INDEX uidx_dsy_system_configuration_1 ON dsy_system_configuration (market_mandant_id);

ALTER TABLE dcu_customer RENAME COLUMN kam_sales_area_id TO kam_district_id;
ALTER TABLE dcu_customer RENAME COLUMN preferred_kam_sales_area_id TO preferred_kam_district_id;
ALTER TABLE dcu_customer ADD sales_area_id Integer;
ALTER TABLE dcu_customer ADD preferred_sales_area_id Integer;

DROP VIEW v_contact_for_grid;
DROP VIEW v_customer_selection_member_for_grid;
DROP VIEW v_customer_user_for_grid;

ALTER TABLE dcu_customer DROP COLUMN dealer_id;
ALTER TABLE dcu_customer DROP COLUMN responsible_dealer_person_id;

begin transaction;

update dcu_customer
set 
    kam_district_id = (select nsa.sales_area_id from lsy_sales_area sa join lsy_sales_area nsa on (nsa.mandant_id = 1 and nsa.sales_area_code = sa.sales_area_code and nsa.is_kam_sales_area = true) where sa.sales_area_id = dcu_customer.kam_district_id),
    preferred_kam_district_id = (select nsa.sales_area_id from lsy_sales_area sa join lsy_sales_area nsa on (nsa.mandant_id = 1 and nsa.sales_area_code = sa.sales_area_code and nsa.is_kam_sales_area = true) where sa.sales_area_id = dcu_customer.preferred_kam_district_id);

commit;
 
CREATE INDEX idx_dcu_customer_3 ON dcu_customer (preferred_sales_area_id);
CREATE INDEX idx_dcu_customer_16 ON dcu_customer (sales_area_id);
CREATE INDEX idx_lsy_customer_1 ON dcu_customer (kam_district_id);
CREATE INDEX idx_lsy_customer_2 ON dcu_customer (preferred_kam_district_id);


ALTER TABLE dco_contact_category RENAME COLUMN mandant_id TO market_id;

begin transaction;

update dco_contact_category
set contact_category_code = contact_category_code || '_' || market_id,
    market_id = 2;
	
commit;	

CREATE INDEX idx_dco_contact_category_1 ON dco_contact_category (market_id);
ALTER TABLE dco_contact_category ADD CONSTRAINT ak_dco_contact_category_1 UNIQUE (market_id,contact_category_code);


ALTER TABLE lcu_contract_type RENAME COLUMN contract_type_group_id TO market_mandant_id;

begin transaction;

update lcu_contract_type
set market_mandant_id = (select mm.market_mandant_id from lsy_market_mandant mm where mm.mandant_id = (case lcu_contract_type.market_mandant_id when 1 then 1 when 101 then 2 when 201 then 3 end) and mm.market_id = 2);

commit;


CREATE INDEX idx_lcu_contract_type_1 ON lcu_contract_type (market_mandant_id);
ALTER TABLE lcu_contract_type ADD CONSTRAINT ak_lcu_contract_type_1 UNIQUE (market_mandant_id,contract_type_code);


ALTER TABLE lca_car_model RENAME COLUMN mandant_id TO market_mandant_id;
						 
begin transaction;

update lca_car_model
set market_mandant_id = (select mm.market_mandant_id from lsy_market_mandant mm where mm.mandant_id = lca_car_model.market_mandant_id and mm.market_id = 2);

commit;
						 
CREATE INDEX idx_lca_car_model_1 ON lca_car_model (market_mandant_id);
ALTER TABLE lca_car_model ADD CONSTRAINT ak_lca_car_model_1 UNIQUE (market_mandant_id,year,car_model_code);


ALTER TABLE eca_external_car RENAME COLUMN mandant_id TO market_mandant_id;

begin transaction;

update eca_external_car
set market_mandant_id = (select mm.market_mandant_id from lsy_market_mandant mm where mm.mandant_id = eca_external_car.market_mandant_id and mm.market_id = 2);

commit;
						 
CREATE UNIQUE INDEX uidx_eca_external_car_1 ON eca_external_car (market_mandant_id,vin)
WHERE vin is not null;

CREATE UNIQUE INDEX uidx_eca_external_car_2 ON eca_external_car (market_mandant_id,production_order_number)
WHERE production_order_number is not null;

CREATE UNIQUE INDEX uidx_eca_external_car_3 ON eca_external_car (market_mandant_id,sales_contract_number)
WHERE sales_contract_number is not null;

CREATE INDEX idx_eca_external_car_1 ON eca_external_car (market_mandant_id);

ALTER TABLE eca_external_car ADD CONSTRAINT ak_eca_external_car_1 UNIQUE (market_mandant_id,order_number);


ALTER TABLE dca_car_bonus_application RENAME COLUMN mandant_id to market_mandant_id;
						 
begin transaction;

update dca_car_bonus_application
set market_mandant_id = (select mm.market_mandant_id from lsy_market_mandant mm where mm.mandant_id = dca_car_bonus_application.market_mandant_id and mm.market_id = 2);

commit;
						 
CREATE INDEX idx_dca_car_bonus_application_6 ON dca_car_bonus_application (market_mandant_id);
ALTER TABLE dca_car_bonus_application ADD CONSTRAINT ak_dca_car_bonus_application_1 UNIQUE (market_mandant_id,order_number,order_number_index);
						 

ALTER TABLE dca_car_bonus_application_number_sequence RENAME COLUMN mandant_id to market_mandant_id;

begin transaction;

update dca_car_bonus_application_number_sequence
set market_mandant_id = (select mm.market_mandant_id from lsy_market_mandant mm where mm.mandant_id = dca_car_bonus_application_number_sequence.market_mandant_id and mm.market_id = 2);

commit;
						 
CREATE UNIQUE INDEX uidx_dca_car_bonus_application_number_sequence_1 ON dca_car_bonus_application_number_sequence (market_mandant_id);


ALTER TABLE dsy_system_contact_person RENAME COLUMN mandant_id to market_mandant_id;

begin transaction;

update dsy_system_contact_person
set market_mandant_id = (select mm.market_mandant_id from lsy_market_mandant mm where mm.mandant_id = dsy_system_contact_person.market_mandant_id and mm.market_id = 2);

commit;
						 
CREATE INDEX idx_dsy_system_contact_person_1 ON dsy_system_contact_person (market_mandant_id);


ALTER TABLE lca_car_model_set RENAME COLUMN mandant_id to market_mandant_id;

begin transaction;

update lca_car_model_set
set market_mandant_id = (select mm.market_mandant_id from lsy_market_mandant mm where mm.mandant_id = lca_car_model_set.market_mandant_id and mm.market_id = 2);

commit;

CREATE INDEX idx_lca_car_model_set_1 ON lca_car_model_set (market_mandant_id);
ALTER TABLE lca_car_model_set ADD CONSTRAINT ak_lca_car_model_set_1 UNIQUE (market_mandant_id,year,car_model_set_code);
ALTER TABLE lca_car_model_set ADD CONSTRAINT ak_lca_car_model_set_2 UNIQUE (market_mandant_id,year,car_model_set_name);


ALTER TABLE dca_car_model_number_sequence RENAME COLUMN mandant_id TO market_mandant_id;

begin transaction;

update dca_car_model_number_sequence
set market_mandant_id = (select mm.market_mandant_id from lsy_market_mandant mm where mm.mandant_id = dca_car_model_number_sequence.market_mandant_id and mm.market_id = 2);

commit;
						 
CREATE INDEX idx_dca_car_model_number_sequence_1 ON dca_car_model_number_sequence (market_mandant_id);
ALTER TABLE dca_car_model_number_sequence ADD CONSTRAINT ak_dca_car_model_number_sequence_1 UNIQUE (market_mandant_id,car_model_type,year);


ALTER TABLE eca_external_car_model_version RENAME COLUMN mandant_id TO market_mandant_id;

begin transaction;

update eca_external_car_model_version
set market_mandant_id = (select mm.market_mandant_id from lsy_market_mandant mm where mm.mandant_id = eca_external_car_model_version.market_mandant_id and mm.market_id = 2);

commit;
						 
CREATE INDEX idx_eca_external_car_model_version_1 ON eca_external_car_model_version (market_mandant_id);
ALTER TABLE eca_external_car_model_version ADD CONSTRAINT ak_eca_external_car_model_version_1 UNIQUE (market_mandant_id,lcdv_code);


ALTER TABLE eca_external_car_line RENAME COLUMN mandant_id TO market_mandant_id;

begin transaction;

update eca_external_car_line
set market_mandant_id = (select mm.market_mandant_id from lsy_market_mandant mm where mm.mandant_id = eca_external_car_line.market_mandant_id and mm.market_id = 2);

commit;

CREATE INDEX idx_eca_external_car_line_1 ON eca_external_car_line (market_mandant_id);
ALTER TABLE eca_external_car_line ADD CONSTRAINT ak_eca_external_car_line_1 UNIQUE (market_mandant_id,car_line_code);


ALTER TABLE eca_external_car_fuel RENAME COLUMN mandant_id TO market_mandant_id;

begin transaction;

update eca_external_car_fuel
set market_mandant_id = (select mm.market_mandant_id from lsy_market_mandant mm where mm.mandant_id = eca_external_car_fuel.market_mandant_id and mm.market_id = 2);

commit;
						 
CREATE INDEX idx_eca_external_car_fuel_1 ON eca_external_car_fuel (market_mandant_id);
ALTER TABLE eca_external_car_fuel ADD CONSTRAINT ak_eca_external_car_fuel_1 UNIQUE (market_mandant_id,car_fuel_code);


ALTER TABLE eca_external_car_tax RENAME COLUMN mandant_id TO market_mandant_id;

begin transaction;

update eca_external_car_tax
set market_mandant_id = (select mm.market_mandant_id from lsy_market_mandant mm where mm.mandant_id = eca_external_car_tax.market_mandant_id and mm.market_id = 2);

commit;
						 
CREATE INDEX idx_eca_external_car_tax_1 ON eca_external_car_tax (market_mandant_id);
ALTER TABLE eca_external_car_tax ADD CONSTRAINT ak_eca_external_car_tax_1 UNIQUE (market_mandant_id,car_tax_code);


ALTER TABLE eca_external_car_utilization RENAME COLUMN mandant_id TO market_mandant_id;

begin transaction;

update eca_external_car_utilization
set market_mandant_id = (select mm.market_mandant_id from lsy_market_mandant mm where mm.mandant_id = eca_external_car_utilization.market_mandant_id and mm.market_id = 2);

commit;

CREATE INDEX idx_eca_external_car_utilization_1 ON eca_external_car_utilization (market_mandant_id);
ALTER TABLE eca_external_car_utilization ADD CONSTRAINT ak_eca_external_car_utilization_1 UNIQUE (market_mandant_id,car_utilization_code);


ALTER TABLE eca_external_car_property RENAME COLUMN mandant_id TO market_mandant_id;

begin transaction;

update eca_external_car_property
set market_mandant_id = (select mm.market_mandant_id from lsy_market_mandant mm where mm.mandant_id = eca_external_car_property.market_mandant_id and mm.market_id = 2);

commit;
						 
CREATE INDEX idx_eca_external_car_property_1 ON eca_external_car_property (market_mandant_id);
ALTER TABLE eca_external_car_property ADD CONSTRAINT ak_eca_external_car_property_1 UNIQUE (market_mandant_id,car_property_code);


ALTER TABLE esy_external_bank_product RENAME COLUMN mandant_id TO market_mandant_id;

begin transaction;

update esy_external_bank_product
set market_mandant_id = (select mm.market_mandant_id from lsy_market_mandant mm where mm.mandant_id = esy_external_bank_product.market_mandant_id and mm.market_id = 2);

commit;
						 
CREATE INDEX idx_esy_external_bank_product_1 ON esy_external_bank_product (market_mandant_id);


ALTER TABLE eca_external_car_lcdv_code RENAME COLUMN mandant_id TO market_mandant_id;

begin transaction;

update eca_external_car_lcdv_code
set market_mandant_id = (select mm.market_mandant_id from lsy_market_mandant mm where mm.mandant_id = eca_external_car_lcdv_code.market_mandant_id and mm.market_id = 2);

commit;
						 
CREATE INDEX idx_eca_external_car_lcdv_code_1 ON eca_external_car_lcdv_code (market_mandant_id);
ALTER TABLE eca_external_car_lcdv_code ADD CONSTRAINT ak_eca_external_car_lcdv_code_1 UNIQUE (market_mandant_id,car_model_version_name,lcdv_code);

begin transaction;

update dsy_dealer
set sales_area_id = null
where sales_area_id in (select sales_area_id from lsy_sales_area where is_kam_sales_area = true);

delete from lsy_sales_area
where is_kam_sales_area = true;

commit;

ALTER TABLE lsy_sales_area RENAME COLUMN mandant_id TO market_mandant_id;
ALTER TABLE lsy_sales_area DROP COLUMN is_kam_sales_area;

begin transaction;

update lsy_sales_area
set market_mandant_id = (select mm.market_mandant_id from lsy_market_mandant mm where mm.mandant_id = lsy_sales_area.market_mandant_id and mm.market_id = 2);

commit;

CREATE INDEX idx_lsy_sales_area_1 ON lsy_sales_area (market_mandant_id);
ALTER TABLE lsy_sales_area ADD CONSTRAINT ak_lsy_sales_area_1 UNIQUE (market_mandant_id,sales_area_code);


ALTER TABLE lsy_region RENAME COLUMN mandant_id TO market_mandant_id;

begin transaction;

update lsy_region
set market_mandant_id = (select mm.market_mandant_id from lsy_market_mandant mm where mm.mandant_id = lsy_region.market_mandant_id and mm.market_id = 2);

commit;

CREATE INDEX idx_lsy_region_1 ON lsy_region (market_mandant_id);
ALTER TABLE lsy_region ADD CONSTRAINT ak_lsy_region_1 UNIQUE (market_mandant_id,region_code);


ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_3 FOREIGN KEY (preferred_sales_area_id) REFERENCES lsy_sales_area (sales_area_id) ON DELETE NO ACTION ON UPDATE NO ACTION;
ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_16 FOREIGN KEY (sales_area_id) REFERENCES lsy_sales_area (sales_area_id) ON DELETE NO ACTION ON UPDATE NO ACTION;
						 
ALTER TABLE lsy_region ADD CONSTRAINT rel_lsy_region_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION;
						 
ALTER TABLE lsy_sales_area ADD CONSTRAINT rel_lsy_sales_area_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION;
						 
ALTER TABLE lsy_kam_district ADD CONSTRAINT rel_lsy_kam_district_1 FOREIGN KEY (market_id) REFERENCES lsy_market (market_id) ON DELETE NO ACTION ON UPDATE NO ACTION;

ALTER TABLE lsy_zip_kam_district ADD CONSTRAINT rel_lsy_zip_kam_district_1 FOREIGN KEY (kam_district_id) REFERENCES lsy_kam_district (kam_district_id) ON DELETE NO ACTION ON UPDATE NO ACTION;
						 
ALTER TABLE dsy_user_kam_district ADD CONSTRAINT rel_dsy_user_kam_district_1 FOREIGN KEY (user_id) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION;
ALTER TABLE dsy_user_kam_district ADD CONSTRAINT rel_dsy_user_kam_district_2 FOREIGN KEY (kam_district_id) REFERENCES lsy_kam_district (kam_district_id) ON DELETE NO ACTION ON UPDATE NO ACTION;
						 
ALTER TABLE dsy_user_role_market_restriction ADD CONSTRAINT rel_dsy_user_role_market_restriction_1 FOREIGN KEY (user_role_id) REFERENCES dsy_user_role (user_role_id) ON DELETE NO ACTION ON UPDATE NO ACTION;
ALTER TABLE dsy_user_role_market_restriction ADD CONSTRAINT rel_dsy_user_role_market_restriction_2 FOREIGN KEY (market_id) REFERENCES lsy_market (market_id) ON DELETE NO ACTION ON UPDATE NO ACTION;

ALTER TABLE dsy_user_role_market_mandant_restriction ADD CONSTRAINT rel_dsy_user_role_market_mandant_restriction_1 FOREIGN KEY (user_role_market_restriction_id) REFERENCES dsy_user_role_market_restriction (user_role_market_restriction_id) ON DELETE NO ACTION ON UPDATE NO ACTION;
ALTER TABLE dsy_user_role_market_mandant_restriction ADD CONSTRAINT rel_dsy_user_role_market_mandant_restriction_2 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION;

ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_1 FOREIGN KEY (kam_district_id) REFERENCES lsy_kam_district (kam_district_id) ON DELETE NO ACTION ON UPDATE NO ACTION;
ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_2 FOREIGN KEY (preferred_kam_district_id) REFERENCES lsy_kam_district (kam_district_id) ON DELETE NO ACTION ON UPDATE NO ACTION;
						 
ALTER TABLE dca_car_model_number_sequence ADD CONSTRAINT rel_dca_car_model_number_sequence_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION;

ALTER TABLE lca_car_model_set ADD CONSTRAINT rel_lca_car_model_set_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION;

ALTER TABLE lca_car_model ADD CONSTRAINT rel_lca_car_model_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION;
						 
ALTER TABLE eca_external_car_model_version ADD CONSTRAINT rel_eca_external_car_model_version_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION;

ALTER TABLE eca_external_car_lcdv_code ADD CONSTRAINT rel_eca_external_car_lcdv_code_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION;

ALTER TABLE eca_external_car_line ADD CONSTRAINT rel_eca_external_car_line_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION;

ALTER TABLE eca_external_car_fuel ADD CONSTRAINT rel_eca_external_car_fuel_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION;

ALTER TABLE eca_external_car_property ADD CONSTRAINT rel_eca_external_car_property_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION;
						 
ALTER TABLE eca_external_car_utilization ADD CONSTRAINT rel_eca_external_car_utilization_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION;
						 
ALTER TABLE eca_external_car_tax ADD CONSTRAINT rel_eca_external_car_tax_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION;
						 
ALTER TABLE lcu_contract_type ADD CONSTRAINT rel_lcu_contract_type_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION;
						 
ALTER TABLE dsy_dealer ADD CONSTRAINT rel_dsy_dealer_2 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION;
ALTER TABLE dsy_dealer ADD CONSTRAINT rel_dsy_dealer_7 FOREIGN KEY (kam_district_id) REFERENCES lsy_kam_district (kam_district_id) ON DELETE NO ACTION ON UPDATE NO ACTION;
ALTER TABLE dsy_dealer ADD CONSTRAINT rel_dsy_dealer_8 FOREIGN KEY (preferred_kam_district_id) REFERENCES lsy_kam_district (kam_district_id) ON DELETE NO ACTION ON UPDATE NO ACTION;

ALTER TABLE dsy_system_configuration ADD CONSTRAINT rel_dsy_system_configuration_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION;

ALTER TABLE dco_contact_category ADD CONSTRAINT rel_dco_contact_category_1 FOREIGN KEY (market_id) REFERENCES lsy_market (market_id) ON DELETE NO ACTION ON UPDATE NO ACTION;

ALTER TABLE eca_external_car ADD CONSTRAINT rel_eca_external_car_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION;

ALTER TABLE dca_car_bonus_application ADD CONSTRAINT rel_dca_car_bonus_application_6 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION;

ALTER TABLE dca_car_bonus_application_number_sequence ADD CONSTRAINT rel_dca_car_bonus_application_number_sequence_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION;

ALTER TABLE dsy_system_contact_person ADD CONSTRAINT rel_dsy_system_contact_person_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION;

ALTER TABLE esy_external_bank_product ADD CONSTRAINT rel_esy_external_bank_product_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION;
