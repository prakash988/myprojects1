/*
  Alter database objects

  (c) 2020 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_customer_performance_for_grid;
DROP VIEW v_car_bonus_application_for_grid;
DROP VIEW v_external_car_for_grid;
DROP VIEW v_contract_for_grid;
DROP VIEW v_customer_for_grid;


CREATE SEQUENCE s_dcu_customer_sales_area
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


CREATE TABLE dcu_customer_sales_area(
 customer_sales_area_id Integer NOT NULL,
 customer_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 sales_area_id Integer,
 preferred_sales_area_id Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dcu_customer_sales_area_1 ON dcu_customer_sales_area (customer_id)
;

CREATE INDEX idx_dcu_customer_sales_area_2 ON dcu_customer_sales_area (market_mandant_id)
;

CREATE INDEX idx_dcu_customer_sales_area_3 ON dcu_customer_sales_area (sales_area_id)
;

CREATE INDEX idx_dcu_customer_sales_area_4 ON dcu_customer_sales_area (preferred_sales_area_id)
;

ALTER TABLE dcu_customer_sales_area ADD CONSTRAINT pk_dcu_customer_sales_area PRIMARY KEY (customer_sales_area_id)
;

ALTER TABLE dcu_customer_sales_area ADD CONSTRAINT ak_dcu_customer_sales_area_1 UNIQUE (customer_id,market_mandant_id)
;

CREATE TRIGGER ti_dcu_customer_sales_area
  BEFORE INSERT
  ON dcu_customer_sales_area
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dcu_customer_sales_area
  BEFORE UPDATE
  ON dcu_customer_sales_area
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

begin transaction;

insert into dcu_customer_sales_area (
  customer_sales_area_id,
  customer_id,
  market_mandant_id,
  sales_area_id,
  preferred_sales_area_id
)
select 
  (case when c.customer_id < 1000000 then c.customer_id*10 + 1 else nextval('s_dcu_customer') end),
  c.customer_id,
  coalesce(sa.market_mandant_id, psa.market_mandant_id),
  c.sales_area_id,
  c.preferred_sales_area_id

from dcu_customer c
     left outer join lsy_sales_area sa on (sa.sales_area_id = c.sales_area_id)
     left outer join lsy_sales_area psa on (psa.sales_area_id = c.preferred_sales_area_id)
where c.sales_area_id is not null or c.preferred_sales_area_id is not null;

commit;



ALTER TABLE esy_external_bank_product DROP CONSTRAINT rel_esy_external_bank_product_1;

ALTER TABLE dca_car_bonus_application_number_sequence DROP CONSTRAINT rel_dca_car_bonus_application_number_sequence_1;

ALTER TABLE dca_car_bonus_application_bank_product DROP CONSTRAINT rel_dca_car_bonus_application_bank_product_2;
ALTER TABLE dca_car_bonus_application_bank_product DROP CONSTRAINT rel_dca_car_bonus_application_bank_product_1;

ALTER TABLE dca_car_bonus_application_fault DROP CONSTRAINT rel_dca_car_bonus_application_fault_1;

ALTER TABLE dca_car_bonus_application_special_bonus DROP CONSTRAINT rel_dca_car_bonus_application_special_bonus_2;
ALTER TABLE dca_car_bonus_application_special_bonus DROP CONSTRAINT rel_dca_car_bonus_application_special_bonus_1;

ALTER TABLE dca_car_bonus_application_log DROP CONSTRAINT rel_dca_car_bonus_application_log_1;

ALTER TABLE dca_car_bonus_application_advertising_subsidy_export DROP CONSTRAINT rel_dca_car_bonus_application_advertising_subsidy_export_2;
ALTER TABLE dca_car_bonus_application_advertising_subsidy_export DROP CONSTRAINT rel_dca_car_bonus_application_advertising_subsidy_export_1;

ALTER TABLE dca_car_bonus_application_payment DROP CONSTRAINT rel_car_bonus_application_payment_1;

ALTER TABLE dca_car_bonus_application DROP CONSTRAINT rel_dca_car_bonus_application_11;
ALTER TABLE dca_car_bonus_application DROP CONSTRAINT rel_dca_car_bonus_application_10;
ALTER TABLE dca_car_bonus_application DROP CONSTRAINT rel_dca_car_bonus_application_9;
ALTER TABLE dca_car_bonus_application DROP CONSTRAINT rel_dca_car_bonus_application_8;
ALTER TABLE dca_car_bonus_application DROP CONSTRAINT rel_dca_car_bonus_application_7;
ALTER TABLE dca_car_bonus_application DROP CONSTRAINT rel_dca_car_bonus_application_6;
ALTER TABLE dca_car_bonus_application DROP CONSTRAINT rel_dca_car_bonus_application_5;
ALTER TABLE dca_car_bonus_application DROP CONSTRAINT rel_dca_car_bonus_application_4;
ALTER TABLE dca_car_bonus_application DROP CONSTRAINT rel_dca_car_bonus_application_3;
ALTER TABLE dca_car_bonus_application DROP CONSTRAINT rel_dca_car_bonus_application_2;
ALTER TABLE dca_car_bonus_application DROP CONSTRAINT rel_dca_car_bonus_application_1;


ALTER TABLE dcu_customer DROP CONSTRAINT rel_dcu_customer_3;
ALTER TABLE dcu_customer DROP CONSTRAINT rel_dcu_customer_16;


DROP TRIGGER tu_dca_car_bonus_application_bank_product ON dca_car_bonus_application_bank_product;
DROP TRIGGER ti_dca_car_bonus_application_bank_product ON dca_car_bonus_application_bank_product;
DROP INDEX uidx_dca_car_bonus_application_bank_product_1;
DROP INDEX idx_dca_car_bonus_application_bank_product_1;
ALTER TABLE dca_car_bonus_application_bank_product DROP CONSTRAINT pk_dca_car_bonus_application_bank_product;
DROP TABLE dca_car_bonus_application_bank_product;


ALTER TABLE ONLY esy_external_bank_product DROP CONSTRAINT check_esy_external_bank_product_1;
DROP TRIGGER tu_esy_external_bank_product ON esy_external_bank_product;
DROP TRIGGER ti_esy_external_bank_product ON esy_external_bank_product;
DROP INDEX idx_esy_external_bank_product_1;
ALTER TABLE esy_external_bank_product DROP CONSTRAINT ak_esy_external_bank_product_1;
ALTER TABLE esy_external_bank_product DROP CONSTRAINT pk_esy_external_bank_product;
DROP TABLE esy_external_bank_product;


DROP TRIGGER tu_dca_car_bonus_application_fault ON dca_car_bonus_application_fault;
DROP TRIGGER ti_dca_car_bonus_application_fault ON dca_car_bonus_application_fault;
DROP INDEX idx_dca_car_bonus_application_fault_1;
ALTER TABLE dca_car_bonus_application_fault DROP CONSTRAINT ak_dca_car_bonus_application_fault_1;
ALTER TABLE dca_car_bonus_application_fault DROP CONSTRAINT pk_dca_car_bonus_application_fault;
DROP TABLE dca_car_bonus_application_fault;


DROP TRIGGER tu_dca_car_bonus_application_special_bonus ON dca_car_bonus_application_special_bonus;
DROP TRIGGER ti_dca_car_bonus_application_special_bonus ON dca_car_bonus_application_special_bonus;
DROP INDEX idx_dca_car_bonus_application_special_bonus_2;
DROP INDEX idx_dca_car_bonus_application_special_bonus_1;
ALTER TABLE dca_car_bonus_application_special_bonus DROP CONSTRAINT pk_dca_car_bonus_application_special_bonus;
DROP TABLE dca_car_bonus_application_special_bonus;


DROP TRIGGER tu_dca_car_bonus_application_log ON dca_car_bonus_application_log;
DROP TRIGGER ti_dca_car_bonus_application_log ON dca_car_bonus_application_log;
DROP INDEX idx_dca_car_bonus_application_log_1;
ALTER TABLE dca_car_bonus_application_log DROP CONSTRAINT pk_dca_car_bonus_application_log;
DROP TABLE dca_car_bonus_application_log;


DROP TRIGGER tu_dca_car_bonus_application_advertising_subsidy_export ON dca_car_bonus_application_advertising_subsidy_export;
DROP TRIGGER ti_dca_car_bonus_application_advertising_subsidy_export ON dca_car_bonus_application_advertising_subsidy_export;
DROP INDEX idx_dca_car_bonus_application_advertising_subsidy_export_2;
DROP INDEX idx_dca_car_bonus_application_advertising_subsidy_export_1;
ALTER TABLE dca_car_bonus_application_advertising_subsidy_export DROP CONSTRAINT ak_dca_car_bonus_application_advertising_subsidy_export_1;
ALTER TABLE dca_car_bonus_application_advertising_subsidy_export DROP CONSTRAINT pk_dca_car_bonus_application_advertising_subsidy_export;
DROP TABLE dca_car_bonus_application_advertising_subsidy_export;


DROP TRIGGER tu_dca_car_bonus_application_number_sequence ON dca_car_bonus_application_number_sequence;
DROP TRIGGER ti_dca_car_bonus_application_number_sequence ON dca_car_bonus_application_number_sequence;
DROP INDEX uidx_dca_car_bonus_application_number_sequence_1;
ALTER TABLE dca_car_bonus_application_number_sequence DROP CONSTRAINT pk_dca_car_bonus_application_number_sequence;
DROP TABLE dca_car_bonus_application_number_sequence;


DROP TRIGGER tu_dca_car_bonus_application_payment ON dca_car_bonus_application_payment;
DROP TRIGGER ti_dca_car_bonus_application_payment ON dca_car_bonus_application_payment;
DROP INDEX idx_car_bonus_application_payment_1;
ALTER TABLE dca_car_bonus_application_payment DROP CONSTRAINT ak_dca_car_bonus_application_payment_1;
ALTER TABLE dca_car_bonus_application_payment DROP CONSTRAINT pk_dca_car_bonus_application_payment;
DROP TABLE dca_car_bonus_application_payment;


ALTER TABLE ONLY dca_car_bonus_application DROP CONSTRAINT check_dca_car_bonus_application_3;
ALTER TABLE ONLY dca_car_bonus_application DROP CONSTRAINT check_dca_car_bonus_application_2;
ALTER TABLE ONLY dca_car_bonus_application DROP CONSTRAINT check_dca_car_bonus_application_1;
DROP TRIGGER tu_dca_car_bonus_application ON dca_car_bonus_application;
DROP TRIGGER ti_dca_car_bonus_application ON dca_car_bonus_application;
DROP INDEX idx_dca_car_bonus_application_11;
DROP INDEX idx_dca_car_bonus_application_10;
DROP INDEX idx_dca_car_bonus_application_9;
DROP INDEX idx_dca_car_bonus_application_8;
DROP INDEX idx_dca_car_bonus_application_7;
DROP INDEX idx_dca_car_bonus_application_6;
DROP INDEX idx_dca_car_bonus_application_5;
DROP INDEX idx_dca_car_bonus_application_4;
DROP INDEX idx_dca_car_bonus_application_3;
DROP INDEX idx_dca_car_bonus_application_2;
DROP INDEX idx_dca_car_bonus_application_1;
ALTER TABLE dca_car_bonus_application DROP CONSTRAINT ak_dca_car_bonus_application_1;
ALTER TABLE dca_car_bonus_application DROP CONSTRAINT pk_dca_car_bonus_application;


DROP VIEW v_protocol_base_condition_for_grid;

DROP TABLE dca_car_bonus_application;

DROP INDEX idx_dcu_customer_16;
DROP INDEX idx_dcu_customer_3;

ALTER TABLE dcu_customer
  DROP COLUMN sales_area_id,
  DROP COLUMN preferred_sales_area_id
;

DROP SEQUENCE s_dca_car_bonus_application_bank_product;
DROP SEQUENCE s_esy_external_bank_product;
DROP SEQUENCE s_dca_car_bonus_application_fault;
DROP SEQUENCE s_dca_car_bonus_application_special_bonus;
DROP SEQUENCE s_dca_car_bonus_application_log;
DROP SEQUENCE s_dca_car_bonus_application_advertising_subsidy_export;
DROP SEQUENCE s_dca_car_bonus_application_number_sequence;
DROP SEQUENCE s_dca_car_bonus_application_payment;
DROP SEQUENCE s_dca_car_bonus_application;



CREATE VIEW v_customer_for_grid
 AS
select 
  c.customer_id as customer_id,    
  c.market_id as market_id,
  c.business_customer_number as business_customer_number,
  c.customer_name as customer_name,
  c.street as street,
  c.street_number as street_number,
  c.city as city,
  c.zip as zip,
  resolveDisplayName(kamu.first_name, kamu.last_name) as responsible_kam_user_name,
  (select string_agg(resolveDisplayName(zmu.first_name, zmu.last_name), ', ' order by csa.market_mandant_id) 
   from dcu_customer_sales_area csa 
        left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(csa.preferred_sales_area_id, csa.sales_area_id))
        left outer join dsy_user_sales_area zmusa on (zmusa.sales_area_id = sa.sales_area_id)
        left outer join dsy_user zmu on (zmu.user_id = zmusa.user_id)   
   where csa.customer_id = c.customer_id) as responsible_zone_manager_user_names,
  kamd.kam_district_name as kam_district_name,  
  (select string_agg(sa.sales_area_name, ', ' order by csa.market_mandant_id) 
   from dcu_customer_sales_area csa 
        left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(csa.preferred_sales_area_id, csa.sales_area_id))  
   where csa.customer_id = c.customer_id) as sales_area_names, 
  c.customer_type as customer_type,
  cc.customer_classification_name as customer_classification_name, 
  c.customer_buy_phase_state as customer_buy_phase_state,
  case when c.customer_care_type = 'K' then true else false end as is_direct_customer_care,
  resolveCustomerRelationType(c.customer_id) as customer_relation_type, 
  c.vehicle_annual_demand as vehicle_annual_demand, 
  c.vehicle_annual_demand_for_mandant as vehicle_annual_demand_for_mandant,  
  (select sum(cvs.total_vehicle_count) from dcu_customer_vehicle_segment cvs where cvs.customer_id = c.customer_id) as vehicle_count
  
from dcu_customer c 
     left outer join lsy_kam_district kamd on (kamd.kam_district_id = coalesce(c.preferred_kam_district_id, c.kam_district_id))
     left outer join dsy_user_kam_district kamud on (kamud.kam_district_id = kamd.kam_district_id)
     left outer join dsy_user kamu on (kamu.user_id = kamud.user_id)   
     left outer join lcu_customer_classification cc on (cc.customer_classification_id = c.customer_classification_id)
;



CREATE VIEW v_contract_for_grid
 AS
select
  c.contract_id as contract_id,       
  mm.market_id as market_id, 
  mm.mandant_id as mandant_id, 
  cu.customer_id as customer_id, 
  cu.business_customer_number as business_customer_number,
  cu.customer_name as customer_name,     
  resolveDisplayName(kamu.first_name, kamu.last_name) as responsible_kam_user_name,
  (select string_agg(resolveDisplayName(zmu.first_name, zmu.last_name), ', ' order by csa.market_mandant_id) 
   from dcu_customer_sales_area csa 
        left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(csa.preferred_sales_area_id, csa.sales_area_id))
        left outer join dsy_user_sales_area zmusa on (zmusa.sales_area_id = sa.sales_area_id)
        left outer join dsy_user zmu on (zmu.user_id = zmusa.user_id)   
   where csa.customer_id = c.customer_id) as responsible_zone_manager_user_name,
  kamd.kam_district_name as kam_district_name,  
  (select string_agg(sa.sales_area_name, ', ' order by csa.market_mandant_id) 
   from dcu_customer_sales_area csa 
        left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(csa.preferred_sales_area_id, csa.sales_area_id))  
   where csa.customer_id = c.customer_id) as sales_area_names, 
  c.valid_since as valid_since,
  c.valid_until as valid_until,      
  pt.protocol_type_name as contract_type_name,
  ch.contract_usage_type as contract_usage_type, 
  ch.contract_state as contract_state,
  resolveContractExtensionType(c.follow_up_contract_id, ch.contract_state, ch.new_contract_not_required) as contract_extension_type,
  resolveDisplayName(csu.first_name, csu.last_name) as contract_state_changed_by_user_name,
  ch.contract_state_changed_at as contract_state_changed_at,
  urd.user_role_code as responsible_user_role_code,
  (select sum(ccmb.car_count) from dcu_contract_car_model_bonus ccmb where ccmb.contract_period_id = 
    (select max(cp.contract_period_id) from dcu_contract_period cp where (cp.contract_id = c.contract_id) and
    ((cp.valid_since <= CURRENT_TIMESTAMP and cp.valid_until <= CURRENT_TIMESTAMP) or 
     (not (cp.valid_since <= CURRENT_TIMESTAMP and cp.valid_until <= CURRENT_TIMESTAMP) and (cp.valid_until = (select max(cpm.valid_until) from dcu_contract_period cpm where cpm.contract_id = c.contract_id )) )))
  )  as car_count   
  
from dcu_contract c
     join dcu_contract_history ch on (ch.contract_history_id = c.last_contract_history_id)
     join dpr_protocol_type pt on (pt.protocol_type_id = ch.protocol_type_id)
     join lsy_market_mandant mm on (mm.market_mandant_id = pt.market_mandant_id)	
	 join dsy_user csu on (csu.user_id = ch.contract_state_changed_by)
     left outer join lsy_user_role_def urd on (urd.user_role_def_id = ch.responsible_user_role_def_id)
     join dcu_customer cu on (cu.customer_id = c.customer_id)
     left outer join lsy_kam_district kamd on (kamd.kam_district_id = coalesce(cu.preferred_kam_district_id, cu.kam_district_id))
     left outer join dsy_user_kam_district kamud on (kamud.kam_district_id = kamd.kam_district_id)
     left outer join dsy_user kamu on (kamu.user_id = kamud.user_id)  
     
where cu.master_customer_id is null     
;



CREATE VIEW v_customer_performance_for_grid
 AS

select 
  c.customer_id as customer_id,  
  c.market_id as market_id,
  c.business_customer_number as business_customer_number,
  c.customer_name as customer_name,
  c.street as street,
  c.street_number as street_number,
  c.city as city,
  c.zip as zip,
  resolveDisplayName(kamu.first_name, kamu.last_name) as responsible_kam_user_name,
  kamd.kam_district_name as kam_district_name,  
  (select string_agg(sa.sales_area_name, ', ' order by csa.market_mandant_id) 
   from dcu_customer_sales_area csa 
        left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(csa.preferred_sales_area_id, csa.sales_area_id))  
   where csa.customer_id = c.customer_id) as sales_area_names, 
  c.is_new_customer as is_new_customer, 
  c.customer_type as customer_type,
  cc.customer_classification_name as customer_classification_name, 
  c.customer_buy_phase_state as customer_buy_phase_state,
  case when c.customer_care_type = 'K' then true else false end as is_direct_customer_care,
  resolveCustomerRelationType(c.customer_id) as customer_relation_type, 
  0 as previous_year_first_registration_date_based_applications,
  0 as previous_year_sales_contract_date_based_applications,
  qcst.sales_target as current_quarter_sales_target,
  0 as current_quarter_first_registration_date_based_applications,
  0 as current_quarter_sales_contract_date_based_applications,
  cast(case when coalesce(qcst.sales_target, 0) = 0 then 0.00 else 0*100.0/qcst.sales_target end as numeric(8,2)) as current_quarter_first_registration_date_based_percentage,
  cast(case when coalesce(qcst.sales_target, 0) = 0 then 0.00 else 0*100.0/qcst.sales_target end as numeric(8,2)) as current_quarter_sales_contract_date_based_percentage,
  ycst.sales_target as current_year_sales_target,
  0 as current_year_first_registration_date_based_applications,
  0 as current_year_sales_contract_date_based_applications,
  cast(case when coalesce(ycst.sales_target, 0) = 0 then 0.00 else 0*100.0/ycst.sales_target end as numeric(8,2)) as current_year_first_registration_date_based_percentage,
  cast(case when coalesce(ycst.sales_target, 0) = 0 then 0.00 else 0*100.0/ycst.sales_target end as numeric(8,2)) as current_year_sales_contract_date_based_percentage,
  nycst.sales_target as next_year_sales_target
  
from dcu_customer c 
     left outer join lsy_kam_district kamd on (kamd.kam_district_id = coalesce(c.preferred_kam_district_id, c.kam_district_id))
     left outer join dsy_user_kam_district kamud on (kamud.kam_district_id = kamd.kam_district_id)
     left outer join dsy_user kamu on (kamu.user_id = kamud.user_id)   
     left outer join lcu_customer_classification cc on (cc.customer_classification_id = c.customer_classification_id)

     left outer join (
       select cst.customer_id, sum(cst.sales_target) as sales_target
       from dcu_customer_sales_target cst
       where cst.year = date_part('year', current_date) and cst.month = any(resolveQuarterMonths(current_date))
       group by cst.customer_id
     ) qcst on (c.customer_id = qcst.customer_id)

     left outer join (
       select cst.customer_id, sum(cst.sales_target) as sales_target
       from dcu_customer_sales_target cst
       where cst.year = date_part('year', current_date)
       group by cst.customer_id
     ) ycst on (c.customer_id = ycst.customer_id)

     left outer join (
       select cst.customer_id, sum(cst.sales_target) as sales_target
       from dcu_customer_sales_target cst
       where cst.year = date_part('year', current_date) + 1
       group by cst.customer_id
     ) nycst on (c.customer_id = nycst.customer_id)
;



CREATE VIEW v_external_car_for_grid
 AS
select
  ec.external_car_id as external_car_id,
  mm.market_id as market_id,
  mm.mandant_id as mandant_id,
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,
  null as car_bonus_application_id,
  null as application_number,   
  null as application_state,
  null as contract_type_name, 
  null as business_customer_number,
  null as customer_name,
  ec.order_number as order_number,
  ec.order_date as order_date,
  ec.production_order_number as production_order_number,
  ec.sales_contract_number as sales_contract_number,
  ec.sales_contract_date as sales_contract_date,
  ec.registration_date as registration_date,
  ec.vin as vin,
  ec.car_line_code as car_line_code,
  ec.car_line_name as car_line_name,
  ec.car_body_code as car_body_code,
  ec.car_design_code as car_design_code,
  ec.car_engine_type as car_engine_type,
  ec.car_gear_type as car_gear_type,
  ec.car_country_code as car_country_code,
  ec.car_customer_segment as car_customer_segment,
  ec.car_model_year as car_model_year,
  ec.car_model_year_version as car_model_year_version,
  ec.car_model_version as car_model_version,
  ec.car_external_equipment as car_external_equipment,
  ec.car_external_equipment_name as car_external_equipment_name,
  ec.car_external_colour_code as car_external_colour_code,
  ec.car_external_colour_name as car_external_colour_name,
  ec.car_internal_equipment as car_internal_equipment,
  ec.car_internal_equipment_name as car_internal_equipment_name,
  ec.car_internal_colour_code as car_internal_colour_code,
  ec.car_internal_colour_name as car_internal_colour_name,
  ecmv.car_fuel_code as car_fuel_code,
  ecmv.car_tax_code as car_tax_code,   
  ecmv.car_utilization_code as car_utilization_code, 
  (ec.car_line_code || ec.car_body_code || ec.car_design_code || ec.car_engine_type || ec.car_gear_type || ec.car_country_code || ec.car_customer_segment || ec.car_model_year || ec.car_model_year_version) as lcdv_code,
  ec.car_licence_plate as car_licence_plate,
  ec.customer_contract_usage_type as customer_contract_usage_type,
  ec.customer_care_type as customer_car_type,
  ec.customer_salutation_type as customer_salutation_type,
  ec.customer_name_1 as customer_name_1,
  ec.customer_name_2 as customer_name_2,
  ec.street_and_number as customer_street_and_number,
  ec.street_and_number_2 as customer_street_and_number_2,
  ec.city as customer_city,
  ec.zip as customer_zip,
  ec.region as customer_region,
  ec.country as customer_country,
  ec.phone as customer_phone,
  ec.birthday as customer_birthday,
  ec.dealer_number as dealer_number,
  ec.dealer_subsidiary_number as dealer_subsidiary_number,
  ec.salesman_number as salesman_number,
  ec.export_date as export_date
   
from eca_external_car ec  
     join lsy_market_mandant mm on (mm.market_mandant_id = ec.market_mandant_id)
	 join lsy_market mk on (mk.market_id = mm.market_id)
	 join lsy_mandant md on (md.mandant_id = mm.mandant_id)
     left outer join eca_external_car_model_version ecmv on (ecmv.market_mandant_id = ec.market_mandant_id and ecmv.lcdv_code = (ec.car_line_code || ec.car_body_code || ec.car_design_code || ec.car_engine_type || ec.car_gear_type || ec.car_country_code || ec.car_customer_segment || ec.car_model_year || ec.car_model_year_version))

;



CREATE VIEW v_protocol_base_condition_for_grid
 AS
select 
  pbc.protocol_base_condition_id as protocol_base_condition_id,
  mm.market_id as market_id,
  mm.mandant_id as mandant_id,
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,
  pt.protocol_type_name as protocol_type_name,
  cms.car_model_set_id as car_model_set_id,
  cms.car_model_set_code as car_model_set_code,
  cms.car_model_set_name as car_model_set_name,
  pbc.is_buyback as is_buyback,                 
  (select string_agg(pc.promo_code, ', ') from dpr_protocol_base_condition_promo_code pbcpc join dpr_promo_code pc on (pc.promo_code_id = pbcpc.promo_code_id) where pbcpc.protocol_base_condition_id = pbc.protocol_base_condition_id and pbcpc.is_default = true) as default_promo_codes, 
  (select string_agg(pc.promo_code, ', ') from dpr_protocol_base_condition_promo_code pbcpc join dpr_promo_code pc on (pc.promo_code_id = pbcpc.promo_code_id) where pbcpc.protocol_base_condition_id = pbc.protocol_base_condition_id and pbcpc.is_default = false) as available_promo_codes, 
  case when current_timestamp between pbc.valid_since and pbc.valid_until then true else false end as active,
  pbc.valid_since as valid_since,
  pbc.valid_until as valid_until,
  resolveDataLifecycleState(pbc.valid_since, pbc.valid_until) as state,
  (select count(*) from dpr_protocol_base_condition_car_model pbccm where pbccm.protocol_base_condition_id = pbc.protocol_base_condition_id and pbccm.contract_period_id is null) as car_model_count,
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name, 
  pbc.create_date as created_at,
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name, 
  pbc.changed_at as changed_at,
  pbc.document_id as document_id,
  d.name as document_name,
  (select count(distinct cp.contract_id) from dcu_contract_period cp where cp.protocol_base_condition_id = pbc.protocol_base_condition_id) as contract_count,
  0 as car_bonus_application_count

from dpr_protocol_base_condition pbc
     join dpr_protocol_type pt on (pt.protocol_type_id = pbc.protocol_type_id)
     join lsy_market_mandant mm on (mm.market_mandant_id = pt.market_mandant_id)
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)
     left outer join lca_car_model_set cms on (cms.car_model_set_id = pbc.car_model_set_id)
     left outer join dsy_user cru on (cru.user_id = pbc.created_by)  
     left outer join dsy_user chu on (chu.user_id = pbc.changed_by)  
     left outer join dre_document d on (d.document_id = pbc.document_id)

;



ALTER TABLE dcu_customer_sales_area ADD CONSTRAINT rel_dcu_customer_sales_area_1 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer_sales_area ADD CONSTRAINT rel_dcu_customer_sales_area_2 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer_sales_area ADD CONSTRAINT rel_dcu_customer_sales_area_3 FOREIGN KEY (sales_area_id) REFERENCES lsy_sales_area (sales_area_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer_sales_area ADD CONSTRAINT rel_dcu_customer_sales_area_4 FOREIGN KEY (preferred_sales_area_id) REFERENCES lsy_sales_area (sales_area_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;


