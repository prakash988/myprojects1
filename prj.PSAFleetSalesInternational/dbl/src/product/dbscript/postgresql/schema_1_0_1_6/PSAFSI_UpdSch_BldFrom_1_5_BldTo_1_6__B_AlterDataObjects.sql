/*
  Alter database objects

  (c) 2020 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_promo_code_for_grid;

ALTER TABLE dpr_promo_code DROP CONSTRAINT rel_dpr_promo_code_5;

DROP INDEX idx_dpr_promo_code_5;

ALTER TABLE dpr_promo_code DROP COLUMN market_id;

begin transaction;

delete from dpr_promo_code
where market_mandant_id is null;

commit;

ALTER TABLE dpr_promo_code ALTER COLUMN market_mandant_id SET NOT NULL;


ALTER TABLE dsy_user ADD time_zone Character varying(50);


ALTER TABLE lsy_market ADD time_zone Character varying(50);

begin transaction;

update lsy_market
set time_zone = 'CET';

commit;

ALTER TABLE lsy_market ALTER COLUMN time_zone SET NOT NULL;


ALTER TABLE dsy_dealer_person DROP CONSTRAINT rel_dsy_dealer_person_2;

DROP INDEX idx_dsy_dealer_person_2;

ALTER TABLE dsy_dealer_person ADD user_id Integer;

begin transaction;

update dsy_dealer_person
set user_id = (select e.user_id from esy_sso_user e where e.sso_user_id = dsy_dealer_person.sso_user_id);

commit;


DROP VIEW v_dealer_person_for_grid;
DROP VIEW v_car_bonus_application_for_grid;


ALTER TABLE dsy_dealer_person DROP COLUMN sso_user_id;

CREATE INDEX idx_dsy_dealer_person_2 ON dsy_dealer_person (user_id);

ALTER TABLE dsy_dealer_person ADD CONSTRAINT rel_dsy_dealer_person_2 FOREIGN KEY (user_id) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION;


ALTER TABLE esy_sso_user DROP CONSTRAINT rel_esy_sso_user_2;

ALTER TABLE esy_sso_user DROP CONSTRAINT rel_esy_sso_user_1;

DROP TRIGGER tu_esy_sso_user ON esy_sso_user;

DROP TRIGGER ti_esy_sso_user ON esy_sso_user;

DROP INDEX idx_esy_sso_user_2;

DROP INDEX idx_esy_sso_user_1;

ALTER TABLE esy_sso_user DROP CONSTRAINT ak_esy_sso_user_1;

ALTER TABLE esy_sso_user DROP CONSTRAINT pk_esy_sso_user;

DROP TABLE esy_sso_user;


CREATE FUNCTION resolveDataLifecycleState(aValidSince timestamp without time zone,
aValidUntil timestamp without time zone)
RETURNS Character(1)
 LANGUAGE plpgsql
 VOLATILE
AS
$$
declare 
  loc_current_timestamp TIMESTAMP(3); 
begin 
  loc_current_timestamp := current_timestamp; 
  if (aValidUntil < loc_current_timestamp) then 
    return 'I'; 
  end if; 

  if (aValidSince > loc_current_timestamp) then 
    return 'C'; 
  end if; 
 
  return 'A';
end;
$$
;



CREATE VIEW v_promo_code_for_grid
 AS
select
  pc.promo_code_id as promo_code_id,
  mm.market_id as market_id,
  mm.mandant_id as mandant_id,
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,
  pc.promo_code as promo_code,   
  pc.promo_code_name as promo_code_name,   
  pcg.promo_code_group_name as promo_code_group_name,
  pc.valid_since as valid_since,
  pc.valid_until as valid_until,      
  resolveDataLifecycleState(pc.valid_since, pc.valid_until) as state,
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  pc.created_at as created_at, 
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  pc.changed_at as changed_at 

from dpr_promo_code pc
     join lsy_market_mandant mm on (mm.market_mandant_id = pc.market_mandant_id)
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)  
     left outer join dpr_promo_code_group pcg on (pcg.promo_code_group_id = pc.promo_code_group_id)   
     join dsy_user cru on (cru.user_id = pc.created_by)
     join dsy_user chu on (chu.user_id = pc.changed_by)
;

CREATE VIEW v_dealer_person_for_grid
 AS
select
  dp.dealer_person_id as dealer_person_id,
  dp.dealer_id as dealer_id,
  u.user_ident as sso_user_ident,
  j.job_name as job_name,
  s.salutation_name as salutation,
  dp.first_name as first_name,
  dp.last_name as last_name,
  dp.email as email,
  dp.phone as phone,
  dp.mobile as mobile,
  dp.active as active
   
from dsy_dealer_person dp
     left outer join lsy_job j on (j.job_id = dp.job_id)
     left outer join lsy_salutation s on (s.salutation_id = dp.salutation_id)
     left outer join dsy_user u on (u.user_id = dp.user_id)
;



CREATE VIEW v_car_bonus_application_for_grid
 AS
select
  cba.car_bonus_application_id as car_bonus_application_id,
  mm.market_id as market_id,
  mm.mandant_id as mandant_id,
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,
  d.dealer_id as dealer_id,
  c.customer_id as customer_id, 
  c.business_customer_number as business_customer_number,
  c.customer_name as customer_name,
  resolveDisplayName(kamu.first_name, kamu.last_name) as responsible_kam_user_name,
  resolveDisplayName(zmu.first_name, zmu.last_name) as responsible_zone_manager_user_name,
  (select sum(cvs.total_vehicle_count) from dcu_customer_vehicle_segment cvs join lca_vehicle_segment vs on (cvs.vehicle_segment_id = vs.vehicle_segment_id) where cvs.customer_id = c.customer_id and vs.is_estimated_total = false) as total_vehicle_count,
  (select cvs.total_vehicle_count from dcu_customer_vehicle_segment cvs join lca_vehicle_segment vs on (cvs.vehicle_segment_id = vs.vehicle_segment_id) where cvs.customer_id = c.customer_id and vs.is_estimated_total = true) as estimated_total_vehicle_count,
  d.dealer_number as dealer_number,
  d.dealer_name as dealer_name,
  cba.car_bonus_application_number as application_number,   
  cba.application_state as application_state,
  resolveDisplayName(ascu.first_name, ascu.last_name) as application_state_changed_by_user_name,  
  cba.application_state_changed_at as application_state_changed_at,  
  case cba.application_state
    when 'E' then resolveCarBonusApplicationFaults(cba.car_bonus_application_id)
    else null
  end as application_faults,
  cba.is_charged_back as is_charged_back,    
  esl.performed_at as application_exported_at,
  cba.create_date as application_created_at,   
  resolveDisplayName(u.first_name, u.last_name) as application_created_by_user_name,  
  u.user_ident as application_created_by_user_ident,
  dpd.dealer_number as application_created_by_dealer_number,
  dpdsa.sales_area_name as application_created_by_sales_area_name, 
  ct.contract_type_name as contract_type_name, 
  cba.sales_contract_date as sales_contract_date,
  coalesce(ec.sales_contract_date, cba.sales_contract_date) as current_sales_contract_date,
  cba.short_vin as short_vin,
  cba.order_number as order_number,
  cm.car_model_name as car_model_name,
  cba.discount as discount,
  cba.bonus as bonus,
  cba.employee_certificate_number as employee_certificate_number,   
  cba.bank_product_number as bank_product_number, 
  (select sum(cbap.amount) from dca_car_bonus_application_payment cbap where cbap.car_bonus_application_id = cba.car_bonus_application_id and cbap.payment_type = 'C') as amount,   
  (select cbap.payment_number from dca_car_bonus_application_payment cbap where cbap.car_bonus_application_payment_id = (select max(cbap2.car_bonus_application_payment_id) from dca_car_bonus_application_payment cbap2 where cbap2.car_bonus_application_id = cba.car_bonus_application_id and cbap.payment_type = 'C' and 
        (cbap2.payment_date = (select max(cbap3.payment_date) from dca_car_bonus_application_payment cbap3 where cbap3.car_bonus_application_id = cba.car_bonus_application_id and cbap3.payment_type = 'C')))) as payment_number,
  (select max(cbap.payment_date) from dca_car_bonus_application_payment cbap where cbap.car_bonus_application_id = cba.car_bonus_application_id and cbap.payment_type = 'C') as payment_date,
  case when ((select count(cbap.car_bonus_application_payment_id) from dca_car_bonus_application_payment cbap where cbap.car_bonus_application_id = cba.car_bonus_application_id and cbap.payment_type = 'C') > 1) then 1 else 0 end as is_more_payments,
  ec.external_car_id as external_car_id,
  ec.order_number as external_order_number,
  ec.production_order_number as external_production_order_number,
  ec.order_date as external_order_date,
  ec.sales_contract_number as external_sales_contract_number,
  ec.sales_contract_date as external_sales_contract_date,
  ec.registration_date as external_registration_date,
  ec.vin as external_vin,
  ec.car_line_code as external_car_line_code,
  ec.car_line_name as external_car_line_name,
  ec.car_body_code as external_car_body_code,
  ec.car_design_code as external_car_design_code,
  ec.car_engine_type as external_car_engine_type,
  ec.car_gear_type as external_car_gear_type,
  ec.car_country_code as external_car_country_code,
  ec.car_customer_segment as external_car_customer_segment,
  ec.car_model_year as external_car_model_year,
  ec.car_model_year_version as external_car_model_year_version,
  ec.car_model_version as external_car_model_version,
  ec.car_external_equipment as external_car_external_equipment,
  ec.car_external_equipment_name as external_car_external_equipment_name,
  ec.car_external_colour_code as external_car_external_colour_code,
  ec.car_external_colour_name as external_car_external_colour_name,
  ec.car_internal_equipment as external_car_internal_equipment,
  ec.car_internal_equipment_name as external_car_internal_equipment_name,
  ec.car_internal_colour_code as external_car_internal_colour_code,
  ec.car_internal_colour_name as external_car_internal_colour_name,
  (ec.car_line_code || ec.car_body_code || ec.car_design_code || ec.car_engine_type || ec.car_gear_type || ec.car_country_code || ec.car_customer_segment || ec.car_model_year || ec.car_model_version) as external_car_version,
  ec.car_licence_plate as external_car_licence_plate,
  ec.customer_contract_usage_type as external_customer_contract_usage_type,
  ec.customer_care_type as external_customer_car_type,
  ec.customer_salutation_type as external_customer_salutation_type,
  resolveDisplayName(ec.customer_name_2, ec.customer_name_1) as external_customer_name,  
  ec.customer_name_1 as external_customer_name_1,
  ec.customer_name_2 as external_customer_name_2,
  ec.street_and_number as external_customer_street_and_number,
  ec.street_and_number_2 as external_customer_street_and_number_2,
  ec.city as external_customer_city,
  ec.zip as external_customer_zip,
  ec.region as external_customer_region,
  ec.country as external_customer_country,
  ec.phone as external_customer_phone,
  ec.birthday as external_customer_birthday,
  ec.dealer_number as external_dealer_number,
  ec.dealer_subsidiary_number as external_dealer_subsidiary_number,
  ec.salesman_number as external_salesman_number
   
from dca_car_bonus_application cba
     join lsy_market_mandant mm on (mm.market_mandant_id = cba.market_mandant_id)
	 join lsy_market mk on (mk.market_id = mm.market_id)
	 join lsy_mandant md on (md.mandant_id = mm.mandant_id)
     join dcu_customer c on (c.customer_id = cba.customer_id)
     join dsy_dealer d on (d.dealer_id = cba.dealer_id)
     join dcu_contract_car_model_bonus ccmb on (ccmb.contract_car_model_bonus_id = cba.contract_car_model_bonus_id)
     join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)
     join lcu_contract_condition cc on (cc.contract_condition_id = cccm.contract_condition_id)
     join lcu_contract_type ct on (ct.contract_type_id = cc.contract_type_id)
     join lca_car_model cm on (cm.car_model_id = cccm.car_model_id)
     left outer join lsy_kam_district kamd on (kamd.kam_district_id = coalesce(c.preferred_kam_district_id, c.kam_district_id))
     left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(c.preferred_sales_area_id, c.sales_area_id))
     left outer join dsy_user_kam_district kamud on (kamud.kam_district_id = kamd.kam_district_id)
     left outer join dsy_user kamu on (kamu.user_id = kamud.user_id)   
     left outer join dsy_user_sales_area zmusa on (zmusa.sales_area_id = sa.sales_area_id)
     left outer join dsy_user zmu on (zmu.user_id = zmusa.user_id)   
     left outer join dsy_user u on (u.user_id = cba.create_user_id)    
     left outer join dsy_dealer_person dp on (dp.user_id = u.user_id)
     left outer join dsy_dealer dpd on (dpd.dealer_id = dp.dealer_id)
     left outer join lsy_sales_area dpdsa on (dpdsa.sales_area_id = coalesce(dpd.preferred_sales_area_id, dpd.sales_area_id))
     left outer join dsy_user ascu on (ascu.user_id = cba.application_state_changed_by)      
     left outer join dsy_external_system_log esl on (esl.external_system_log_id = cba.car_bonus_application_export_log_id)
     left outer join eca_external_car ec on (ec.external_car_id = cba.external_car_id)  
;
