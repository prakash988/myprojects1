/*
  Alter database objects

  (c) 2020 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_car_bonus_application_advertising_subsidy_for_grid;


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
  resolveDealerActivity(dst.status_code) as active,
  d.city as city,
  d.zip as zip,      
  kamd.kam_district_name as kam_district_name, 
  sa.sales_area_name as sales_area_name, 
  resolveDisplayName(kamu.first_name, kamu.last_name) as responsible_kam_user_name,
  resolveDisplayName(zmu.first_name, zmu.last_name) as responsible_zone_manager_user_name,
  dt.used_car_dealer_type_name as used_car_dealer_type_name
  
from dsy_dealer d
     join lsy_market_mandant mm on (mm.market_mandant_id = d.market_mandant_id)
	 join lsy_market mk on (mk.market_id = mm.market_id)
	 join lsy_mandant md on (md.mandant_id = mm.mandant_id)
     join lsy_dealer_status dst on (dst.dealer_status_id = d.dealer_status_id)  
     left outer join lsy_kam_district kamd on (kamd.kam_district_id = coalesce(d.preferred_kam_district_id, d.kam_district_id))
     left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(d.preferred_sales_area_id, d.sales_area_id))
     left outer join dsy_user_kam_district kamud on (kamud.kam_district_id = kamd.kam_district_id)
     left outer join dsy_user kamu on (kamu.user_id = kamud.user_id)   
     left outer join dsy_user_sales_area zmusa on (zmusa.sales_area_id = sa.sales_area_id)
     left outer join dsy_user zmu on (zmu.user_id = zmusa.user_id)   
     left outer join lsy_used_car_dealer_type dt on (dt.used_car_dealer_type_id = d.used_car_dealer_type_id)

;



CREATE VIEW v_contact_for_grid
 AS
select
  c.contact_id as contact_id,   
  coalesce(dmm.market_id, cu.market_id) as market_id, 
  coalesce(dmk.market_name, cumk.market_name) as market_name,
  dmd.mandant_code as mandant_code,
  d.dealer_id as dealer_id,                                                       
  cu.customer_id as customer_id,  
  case when d.dealer_id is not null then 'D' when cu.customer_id is not null then 'C' else null end as contact_target_type,                                                    
  cu.business_customer_number as contact_target_number,
  coalesce(d.dealer_name, cu.customer_name) as contact_target_name,
  coalesce(d.dealer_number, coalesce(cu.business_customer_number, substring(cu.customer_name, 1, 3))) as contact_target_title,
  coalesce(d.zip, cu.zip) as contact_target_zip,
  coalesce(d.city, cu.city) as contact_target_city,
  cuc.customer_classification_name as customer_classification_name,   
  resolveContactTrafficLight(c.contact_state, c.contact_start_date) as traffic_light,
  c.contact_type as contact_type,
  c.contact_state as contact_state,
  cc.contact_category_name as contact_category_name,
  c.contact_start_date as contact_start_date,
  c.contact_end_date as contact_end_date,
  c.responsible_user_id as responsible_user_id,     
  resolveDisplayName(cru.first_name, cru.last_name) as responsible_user_name,
  resolveDisplayName(ccu.first_name, ccu.last_name) as contact_created_by_user_name,
  c.contact_created_at as contact_created_at,
  resolveContactParticipants(c.contact_id) as contact_participants,
  cu.customer_buy_phase_state as customer_buy_phase_state, 
  c.is_confidential as is_confidential
   
from dco_contact c
     left outer join dsy_dealer d on (d.dealer_id = c.dealer_id)
	 left outer join lsy_market_mandant dmm on (dmm.market_mandant_id = d.market_mandant_id)
	 left outer join lsy_market dmk on (dmk.market_id = dmm.market_id)
	 left outer join lsy_mandant dmd on (dmd.mandant_id = dmm.mandant_id)
     left outer join dcu_customer cu on (cu.customer_id = c.customer_id)
	 left outer join lsy_market cumk on (cumk.market_id = cu.market_id)
     left outer join lcu_customer_classification cuc on (cuc.customer_classification_id = cu.customer_classification_id)     
     join dsy_user ccu on (ccu.user_id = c.contact_created_by)    
     join dsy_user cru on (cru.user_id = c.responsible_user_id)
     join dco_contact_category cc on (cc.contact_category_id = c.contact_category_id) 
;



DROP VIEW v_user_for_grid
;
CREATE VIEW v_user_for_grid
 AS
select 
  u.user_id as user_id,
  u.user_ident as user_ident,
  u.login_name as login_name,
  u.first_name as first_name,
  u.last_name as last_name,
  u.email as email,
  u.active as active,
  u.visible as visible
  
from dsy_user u

;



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
  resolveDisplayName(zmu.first_name, zmu.last_name) as responsible_zone_manager_user_name,
  kamd.kam_district_name as kam_district_name, 
  sa.sales_area_name as sales_area_name, 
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
     left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(c.preferred_sales_area_id, c.sales_area_id))
     left outer join dsy_user_kam_district kamud on (kamud.kam_district_id = kamd.kam_district_id)
     left outer join dsy_user kamu on (kamu.user_id = kamud.user_id)   
     left outer join dsy_user_sales_area zmusa on (zmusa.sales_area_id = sa.sales_area_id)
     left outer join dsy_user zmu on (zmu.user_id = zmusa.user_id)   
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
  resolveDisplayName(zmu.first_name, zmu.last_name) as responsible_zone_manager_user_name,
  kamd.kam_district_name as kam_district_name,
  sa.sales_area_name as sales_area_name,
  c.valid_since as valid_since,
  c.valid_until as valid_until,      
  ct.contract_type_name as contract_type_name,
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
     join lcu_contract_type ct on (ct.contract_type_id = ch.contract_type_id)
     join lsy_market_mandant mm on (mm.market_mandant_id = ct.market_mandant_id)	
	 join dsy_user csu on (csu.user_id = ch.contract_state_changed_by)
     left outer join lsy_user_role_def urd on (urd.user_role_def_id = ch.responsible_user_role_def_id)
     join dcu_customer cu on (cu.customer_id = c.customer_id)
     left outer join lsy_kam_district kamd on (kamd.kam_district_id = coalesce(cu.preferred_kam_district_id, cu.kam_district_id))
     left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(cu.preferred_sales_area_id, cu.sales_area_id))
     left outer join dsy_user_kam_district kamud on (kamud.kam_district_id = kamd.kam_district_id)
     left outer join dsy_user kamu on (kamu.user_id = kamud.user_id)  
     left outer join dsy_user_sales_area zmusa on (zmusa.sales_area_id = sa.sales_area_id)
     left outer join dsy_user zmu on (zmu.user_id = zmusa.user_id)  
     
where cu.master_customer_id is null     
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
  su.user_ident as application_created_by_user_ident,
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
     left outer join esy_sso_user su on (su.user_id = u.user_id)
     left outer join dsy_dealer_person dp on (dp.sso_user_id = su.sso_user_id)
     left outer join dsy_dealer dpd on (dpd.dealer_id = dp.dealer_id)
     left outer join lsy_sales_area dpdsa on (dpdsa.sales_area_id = coalesce(dpd.preferred_sales_area_id, dpd.sales_area_id))
     left outer join dsy_user ascu on (ascu.user_id = cba.application_state_changed_by)      
     left outer join dsy_external_system_log esl on (esl.external_system_log_id = cba.car_bonus_application_export_log_id)
     left outer join eca_external_car ec on (ec.external_car_id = cba.external_car_id)  

;



CREATE VIEW v_customer_selection_member_for_grid
 AS
select
  csm.customer_selection_member_id as customer_selection_member_id, 
  csm.customer_selection_id as customer_selection_id,
  csm.customer_id as customer_id, 
  csm.customer_person_id as customer_person_id,
  c.business_customer_number as business_customer_number, 
  c.customer_name as customer_name,    
  resolveDisplayName(cp.first_name, cp.last_name) as customer_person_name,
  case when csm.is_preferred_customer_person_address = true then cp.street else c.street end as street,
  case when csm.is_preferred_customer_person_address = true then cp.street_number else c.street_number end as street_number,
  case when csm.is_preferred_customer_person_address = true then cp.city else c.city end as city,
  case when csm.is_preferred_customer_person_address = true then cp.zip else c.zip end as zip,
  case when csm.is_preferred_customer_person_address = true then coalesce(cp.business_phone, cp.mobile) else c.phone end as phone,
  case when csm.is_preferred_customer_person_address = true then cp.email else c.email end as email,
  cb.customer_branch_name as customer_branch_name,
  case when csm.is_preferred_customer_person_interest = true then resolveCustomerInterests(null, cp.customer_person_id) else resolveCustomerInterests(c.customer_id, null) end as customer_interests
   
from dcu_customer_selection_member csm
     join dcu_customer c on (c.customer_id = csm.customer_id)
     left outer join dcu_customer_person cp on (cp.customer_person_id = csm.customer_person_id) 
     left outer join lcu_customer_branch cb on (cb.customer_branch_id = c.customer_branch_id)
;



CREATE VIEW v_customer_user_for_grid
 AS
select 
  cu.customer_user_id as customer_user_id,
  u.user_id as user_id,
  cu.customer_id as customer_id,   
  c.market_id as market_id,
  c.business_customer_number as business_customer_number,
  c.customer_name as customer_name,
  s.salutation_name as salutation,
  u.first_name as first_name,
  u.last_name as last_name,
  cu.job_name as job_name,
  cu.street as street,
  cu.street_number as street_number,
  cu.city as city,
  cu.zip as zip,
  cu.business_phone as business_phone,
  cu.fax as fax,
  u.email as email,
  ur.user_role_code as user_role_code,
  resolveDisplayName(cuu.first_name, cuu.last_name) as created_by_user_name,
  cu.create_date as created_at,
  case when u.active = true and cu.first_login_date is not null then true else false end as active
  
from dcu_customer_user cu
     join dsy_user u on (u.user_id = cu.user_id)
     join dcu_customer c on (c.customer_id = cu.customer_id)
     join lsy_salutation s on (s.salutation_id = cu.salutation_id)
     left outer join (
       select ur.user_id, urd.user_role_code, m.market_id
       from dsy_user_role ur
            join lsy_user_role_def urd on (urd.user_role_def_id = ur.user_role_def_id)
            join lsy_market m on (m.market_id = ur.market_id)
     ) ur on (ur.user_id = u.user_id and ur.market_id = c.market_id)
     left outer join dsy_user cuu on (cuu.user_id = cu.create_user_id)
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
  sa.sales_area_name as sales_area_name,
  c.is_new_customer as is_new_customer, 
  c.customer_type as customer_type,
  cc.customer_classification_name as customer_classification_name, 
  c.customer_buy_phase_state as customer_buy_phase_state,
  case when c.customer_care_type = 'K' then true else false end as is_direct_customer_care,
  resolveCustomerRelationType(c.customer_id) as customer_relation_type, 
  coalesce(pyfrcba.application_count, 0) as previous_year_first_registration_date_based_applications,
  coalesce(pysccba.application_count, 0) as previous_year_sales_contract_date_based_applications,
  qcst.sales_target as current_quarter_sales_target,
  coalesce(qfrcba.application_count, 0) as current_quarter_first_registration_date_based_applications,
  coalesce(qsccba.application_count, 0) as current_quarter_sales_contract_date_based_applications,
  cast(case when coalesce(qcst.sales_target, 0) = 0 then 0.00 else coalesce(qfrcba.application_count, 0)*100.0/qcst.sales_target end as numeric(8,2)) as current_quarter_first_registration_date_based_percentage,
  cast(case when coalesce(qcst.sales_target, 0) = 0 then 0.00 else coalesce(qsccba.application_count, 0)*100.0/qcst.sales_target end as numeric(8,2)) as current_quarter_sales_contract_date_based_percentage,
  ycst.sales_target as current_year_sales_target,
  coalesce(yfrcba.application_count, 0) as current_year_first_registration_date_based_applications,
  coalesce(ysccba.application_count, 0) as current_year_sales_contract_date_based_applications,
  cast(case when coalesce(ycst.sales_target, 0) = 0 then 0.00 else coalesce(yfrcba.application_count, 0)*100.0/ycst.sales_target end as numeric(8,2)) as current_year_first_registration_date_based_percentage,
  cast(case when coalesce(ycst.sales_target, 0) = 0 then 0.00 else coalesce(ysccba.application_count, 0)*100.0/ycst.sales_target end as numeric(8,2)) as current_year_sales_contract_date_based_percentage,
  nycst.sales_target as next_year_sales_target
  
from dcu_customer c 
     left outer join lsy_kam_district kamd on (kamd.kam_district_id = coalesce(c.preferred_kam_district_id, c.kam_district_id))
     left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(c.preferred_sales_area_id, c.sales_area_id))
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
       select cba.customer_id, count(cba.car_bonus_application_id) as application_count
       from dca_car_bonus_application cba
            left outer join eca_external_car ec on (ec.external_car_id = cba.external_car_id)
       where cba.deleted = false and date_part('quarter', coalesce(ec.sales_contract_date, cba.sales_contract_date)) = date_part('quarter', current_date)
       group by cba.customer_id
     ) qsccba on (c.customer_id = qsccba.customer_id)

     left outer join (
       select cba.customer_id, count(cba.car_bonus_application_id) as application_count
       from dca_car_bonus_application cba
            join eca_external_car ec on (ec.external_car_id = cba.external_car_id) 
       where cba.deleted = false and date_part('quarter', ec.registration_date) = date_part('quarter', current_date)
       group by cba.customer_id
     ) qfrcba on (c.customer_id = qfrcba.customer_id)

     left outer join (
       select cst.customer_id, sum(cst.sales_target) as sales_target
       from dcu_customer_sales_target cst
       where cst.year = date_part('year', current_date)
       group by cst.customer_id
     ) ycst on (c.customer_id = ycst.customer_id)

     left outer join (
       select cba.customer_id, count(cba.car_bonus_application_id) as application_count
       from dca_car_bonus_application cba
              left outer join eca_external_car ec on (ec.external_car_id = cba.external_car_id)
       where cba.deleted = false and date_part('year', coalesce(ec.sales_contract_date, cba.sales_contract_date)) = date_part('year', current_date)
       group by cba.customer_id
     ) ysccba on (c.customer_id = ysccba.customer_id)

     left outer join (
       select cba.customer_id, count(cba.car_bonus_application_id) as application_count
       from dca_car_bonus_application cba
            join eca_external_car ec on (ec.external_car_id = cba.external_car_id) 
       where cba.deleted = false and date_part('year', ec.registration_date) = date_part('year', current_date) 
       group by cba.customer_id
     ) yfrcba on (c.customer_id = yfrcba.customer_id)

      left outer join (
       select cba.customer_id, count(cba.car_bonus_application_id) as application_count
       from dca_car_bonus_application cba
            left outer join eca_external_car ec on (ec.external_car_id = cba.external_car_id)
       where cba.deleted = false and date_part('year', coalesce(ec.sales_contract_date, cba.sales_contract_date)) = date_part('year', current_date) - 1
       group by cba.customer_id
     ) pysccba on (c.customer_id = pysccba.customer_id)

     left outer join (
       select cba.customer_id, count(cba.car_bonus_application_id) as application_count
       from dca_car_bonus_application cba
            join eca_external_car ec on (ec.external_car_id = cba.external_car_id) 
       where cba.deleted = false and date_part('year', ec.registration_date) = date_part('year', current_date) - 1
       group by cba.customer_id
     ) pyfrcba on (c.customer_id = pyfrcba.customer_id)

     left outer join (
       select cst.customer_id, sum(cst.sales_target) as sales_target
       from dcu_customer_sales_target cst
       where cst.year = date_part('year', current_date) + 1
       group by cst.customer_id
     ) nycst on (c.customer_id = nycst.customer_id)


;



DROP VIEW v_car_model_set_for_grid
;
CREATE VIEW v_car_model_set_for_grid
 AS
select
  cms.car_model_set_id as car_model_set_id,
  mm.market_id as market_id,
  mm.mandant_id as mandant_id,
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,
  cms.year as year,
  cms.car_model_set_code,
  cms.car_model_set_name as car_model_set_name,
  cms.car_model_set_description as car_model_set_description, 
  cms.car_model_set_type as car_model_set_type, 
  cms.active as active, 
  case when exists (select 1 from lcu_contract_condition cc where cc.car_model_set_id = cms.car_model_set_id) then true else false end as is_used,   
  (select count(*) from lca_car_model_set_item cmsi where cmsi.car_model_set_id = cms.car_model_set_id) as car_model_count,
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  cms.created_at as created_at,
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  cms.changed_at as changed_at
 
 from lca_car_model_set cms   
      join lsy_market_mandant mm on (mm.market_mandant_id = cms.market_mandant_id)
      join lsy_market mk on (mk.market_id = mm.market_id)
      join lsy_mandant md on (md.mandant_id = mm.mandant_id)
      join dsy_user cru on (cru.user_id = cms.created_by)
      join dsy_user chu on (chu.user_id = cms.changed_by)
where cms.car_model_set_type in ('I', 'M')      
      
;



DROP VIEW v_car_model_for_grid
;
CREATE VIEW v_car_model_for_grid
 AS
select
  cm.car_model_id as car_model_id,
  mm.market_id as market_id,
  mm.mandant_id as mandant_id,
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,
  cm.year as year,
  cm.car_model_code as car_model_code,
  cm.car_model_name as car_model_name,
  cm.car_model_description as car_model_description,
  cm.car_model_type as car_model_type,
  cm.active as active,   
  case when exists (select 1 from lca_car_model_set_item cmsi where cmsi.car_model_id = cm.car_model_id) then true else false end as is_used,
  resolveCarModelAttributeValues(cm.car_model_id, 'L') as car_line_code,
  (select ecl.car_line_name from eca_external_car_line ecl where ecl.market_mandant_id = cm.market_mandant_id and ecl.car_line_code = resolveCarModelAttributeValues(cm.car_model_id, 'L')) as car_line_name,
  resolveCarModelAttributeValues(cm.car_model_id, 'B') as body_condition,
  resolveIsCarModelAttributeIncluded(cm.car_model_id, 'B') as is_body_condition_included,
  resolveCarModelAttributeValues(cm.car_model_id, 'D') as design_condition,
  resolveIsCarModelAttributeIncluded(cm.car_model_id, 'D') as is_design_condition_included,
  resolveCarModelAttributeValues(cm.car_model_id, 'E') as engine_condition,
  resolveIsCarModelAttributeIncluded(cm.car_model_id, 'E') as is_engine_condition_included,
  resolveCarModelAttributeValues(cm.car_model_id, 'G') as gear_box_condition,
  resolveIsCarModelAttributeIncluded(cm.car_model_id, 'G') as is_gear_box_condition_included,
  resolveCarModelAttributeValues(cm.car_model_id, 'O') as country_condition,
  resolveIsCarModelAttributeIncluded(cm.car_model_id, 'O') as is_country_condition_included,
  resolveCarModelAttributeValues(cm.car_model_id, 'C') as customer_segment_condition,
  resolveIsCarModelAttributeIncluded(cm.car_model_id, 'C') as is_customer_segment_condition_included,
  resolveCarModelAttributeValues(cm.car_model_id, 'M') as model_year_condition,
  resolveIsCarModelAttributeIncluded(cm.car_model_id, 'M') as is_model_year_condition_included,
  resolveCarModelAttributeValues(cm.car_model_id, 'F') as fuel_type_condition,
  resolveIsCarModelAttributeIncluded(cm.car_model_id, 'F') as is_fuel_type_condition_included,
  resolveCarModelAttributeValues(cm.car_model_id, 'U') as utilization_type_condition,
  resolveIsCarModelAttributeIncluded(cm.car_model_id, 'U') as is_utilization_type_condition_included, 
  cm.is_specific_car_model as is_specific_car_model,
  cm.lcdv_code as lcdv_code,   
  cm.state as state,
  cm.is_significant as is_significant,
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  cm.created_at as created_at,
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  cm.changed_at as changed_at

from lca_car_model cm
     join lsy_market_mandant mm on (mm.market_mandant_id = cm.market_mandant_id)
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)
     left outer join dsy_user cru on (cru.user_id = cm.created_by)
     left outer join dsy_user chu on (chu.user_id = cm.changed_by)     
where cm.car_model_type in ('I', 'M')     
;



DROP VIEW v_external_car_for_grid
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
  cba.car_bonus_application_id as car_bonus_application_id,
  cba.car_bonus_application_number as application_number,   
  cba.application_state as application_state,
  ct.contract_type_name as contract_type_name, 
  c.business_customer_number as business_customer_number,
  c.customer_name as customer_name,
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
     left outer join dca_car_bonus_application cba on (cba.external_car_id = ec.external_car_id)  
     left outer join dcu_customer c on (c.customer_id = cba.customer_id)
     left outer join dcu_contract_car_model_bonus ccmb on (ccmb.contract_car_model_bonus_id = cba.contract_car_model_bonus_id)
     left outer join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)
     left outer join lcu_contract_condition cc on (cc.contract_condition_id = cccm.contract_condition_id)
     left outer join lcu_contract_type ct on (ct.contract_type_id = cc.contract_type_id)
     left outer join eca_external_car_model_version ecmv on (ecmv.market_mandant_id = ec.market_mandant_id and ecmv.lcdv_code = (ec.car_line_code || ec.car_body_code || ec.car_design_code || ec.car_engine_type || ec.car_gear_type || ec.car_country_code || ec.car_customer_segment || ec.car_model_year || ec.car_model_year_version))

;



CREATE VIEW v_contract_condition_for_grid
 AS
select 
  cc.contract_condition_id as contract_condition_id,
  mm.market_id as market_id,
  mm.mandant_id as mandant_id,
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,
  ct.contract_type_name as contract_type_name,
  cms.car_model_set_id as car_model_set_id,
  cms.car_model_set_code as car_model_set_code,
  cms.car_model_set_name as car_model_set_name,
  case when current_timestamp between cc.valid_since and cc.valid_until then true else false end as active,
  cc.valid_since as valid_since,
  cc.valid_until as valid_until,
  (select count(*) from lcu_contract_condition_car_model cccm where cccm.contract_condition_id = cc.contract_condition_id and cccm.contract_period_id is null) as car_model_count,
  cc.create_date as created_at,
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name, 
  cc.document_id as document_id,
  d.name as document_name,
  (select count(distinct cp.contract_id) from dcu_contract_period cp where cp.contract_condition_id = cc.contract_condition_id) as contract_count,
  (select count(*) 
   from dca_car_bonus_application cba
        join dcu_contract_car_model_bonus ccmb on (ccmb.contract_car_model_bonus_id = cba.contract_car_model_bonus_id)
        join dcu_contract_period cp on (cp.contract_period_id = ccmb.contract_period_id)
    where cp.contract_condition_id = cc.contract_condition_id) as car_bonus_application_count

from lcu_contract_condition cc
     join lcu_contract_type ct on (ct.contract_type_id = cc.contract_type_id)
     join lsy_market_mandant mm on (mm.market_mandant_id = ct.market_mandant_id)
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)
     left outer join lca_car_model_set cms on (cms.car_model_set_id = cc.car_model_set_id)
     left outer join dsy_user cru on (cru.user_id = cc.create_user_id)  
     left outer join dre_document d on (d.document_id = cc.document_id)

;
