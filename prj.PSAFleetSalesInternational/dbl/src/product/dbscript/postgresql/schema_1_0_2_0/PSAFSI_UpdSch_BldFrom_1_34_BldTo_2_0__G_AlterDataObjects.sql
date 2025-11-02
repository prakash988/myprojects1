/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_dealer_for_grid;
DROP VIEW v_customer_for_grid;
DROP VIEW v_customer_user_for_grid;
DROP VIEW v_contact_for_grid;
DROP VIEW v_customer_selection_member_for_grid;
DROP VIEW v_sales_analysis_for_grid;


ALTER TABLE dsy_dealer
  ALTER COLUMN street TYPE Character varying(100)
;

ALTER TABLE dsy_dealer
  ALTER COLUMN city TYPE Character varying(100)
;

ALTER TABLE dcu_customer
  ALTER COLUMN street TYPE Character varying(100)
;

ALTER TABLE dcu_customer
  ALTER COLUMN city TYPE Character varying(100)
;

ALTER TABLE dcu_customer_person
  ALTER COLUMN street TYPE Character varying(100)
;

ALTER TABLE dcu_customer_person
  ALTER COLUMN city TYPE Character varying(100)
;

ALTER TABLE dcu_customer_user
  ALTER COLUMN street TYPE Character varying(100)
;

ALTER TABLE dcu_customer_user
  ALTER COLUMN city TYPE Character varying(100)
;

ALTER TABLE dsa_sale
  ALTER COLUMN b2b_discount TYPE Numeric(5,2)
;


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
  sa.sales_area_name as sales_area_name, 
  resolveDisplayName(zmu.first_name, zmu.last_name) as responsible_zone_manager_user_name
  
from dsy_dealer d
     join lsy_market_mandant mm on (mm.market_mandant_id = d.market_mandant_id)
	 join lsy_market mk on (mk.market_id = mm.market_id)
	 join lsy_mandant md on (md.mandant_id = mm.mandant_id)
     left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(d.preferred_sales_area_id, d.sales_area_id))
     left outer join dsy_user_sales_area zmusa on (zmusa.sales_area_id = sa.sales_area_id)
     left outer join dsy_user zmu on (zmu.user_id = zmusa.user_id);


CREATE VIEW v_customer_for_grid
 AS
select 
  c.customer_id as customer_id,    
  c.market_id as market_id,       
  mk.market_name as market_name, 
  c.customer_code as customer_code,
  c.customer_national_ident as customer_national_ident,
  c.customer_legal_name as customer_legal_name,
  c.street as street,
  c.street_number as street_number,
  c.city as city,
  c.zip as zip,     
  c.customer_care_type as customer_care_type, 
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
  c.is_leaser as is_leaser, 
  cbt.customer_business_type_name as customer_business_type_name, 
  cc.customer_classification_name as customer_classification_name, 
  c.customer_buy_phase_state as customer_buy_phase_state,
  case when c.customer_care_type = 'K' then true else false end as is_direct_customer_care,
  resolveCustomerRelationType(c.customer_id) as customer_relation_type, 
  ccpp.total_annual_demand as total_annual_demand, 
  ccpp.peugeot_annual_demand as peugeot_annual_demand,  
  ccpp.citroen_annual_demand as citroen_annual_demand,  
  ccpp.ds_annual_demand as ds_annual_demand,  
  ccpp.opel_annual_demand as opel_annual_demand,  
  coalesce(
	  (select sum(ccp.car_count)
      from dcu_customer_car_pool ccp
	       join lca_car_segment cs on (cs.car_segment_id = ccp.car_segment_id)
      where ccp.customer_car_pool_profile_id = ccpp.customer_car_pool_profile_id and ccp.is_total = true and cs.is_estimated_total =true),
	  (select sum(ccp.car_count)
      from dcu_customer_car_pool ccp
	       join lca_car_segment cs on (cs.car_segment_id = ccp.car_segment_id)
      where ccp.customer_car_pool_profile_id = ccpp.customer_car_pool_profile_id and ccp.is_total = true and cs.is_estimated_total = false)
   ) as car_count,
   pcps.last_protocol_remaining_days as peugeot_protocol_remaining_days, 
   ccps.last_protocol_remaining_days as citroen_protocol_remaining_days, 
   dcps.last_protocol_remaining_days as ds_protocol_remaining_days, 
   ocps.last_protocol_remaining_days as opel_protocol_remaining_days, 
   vcps.last_protocol_remaining_days as vauxhall_protocol_remaining_days, 
   resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
   c.create_date as created_at, 
   resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
   c.change_date as changed_at 
  
from dcu_customer c 
     join lsy_market mk on (mk.market_id = c.market_id)
     left outer join lsy_kam_district kamd on (kamd.kam_district_id = coalesce(c.preferred_kam_district_id, c.kam_district_id))
     left outer join dsy_user_kam_district kamud on (kamud.kam_district_id = kamd.kam_district_id)
     left outer join dsy_user kamu on (kamu.user_id = kamud.user_id)   
     left outer join lcu_customer_classification cc on (cc.customer_classification_id = c.customer_classification_id)
     left outer join lcu_customer_business_type cbt on (cbt.customer_business_type_id = c.customer_business_type_id)
     left outer join dcu_customer_car_pool_profile ccpp on (ccpp.customer_id = c.customer_id and ccpp.year = date_part('year', currentTimestamp()))
     left outer join lsy_market_mandant pmm on (pmm.market_id = c.market_id and pmm.mandant_id = 1)
     left outer join dcu_customer_protocol_statistics pcps on (pcps.customer_id = c.customer_id and pcps.market_mandant_id = pmm.market_mandant_id) 
     left outer join lsy_market_mandant cmm on (cmm.market_id = c.market_id and cmm.mandant_id = 2)
     left outer join dcu_customer_protocol_statistics ccps on (ccps.customer_id = c.customer_id and ccps.market_mandant_id = cmm.market_mandant_id) 
     left outer join lsy_market_mandant dmm on (dmm.market_id = c.market_id and dmm.mandant_id = 3)
     left outer join dcu_customer_protocol_statistics dcps on (dcps.customer_id = c.customer_id and dcps.market_mandant_id = dmm.market_mandant_id) 
     left outer join lsy_market_mandant omm on (omm.market_id = c.market_id and omm.mandant_id = 4)
     left outer join dcu_customer_protocol_statistics ocps on (ocps.customer_id = c.customer_id and ocps.market_mandant_id = omm.market_mandant_id) 
     left outer join lsy_market_mandant vmm on (omm.market_id = c.market_id and vmm.mandant_id = 5)
     left outer join dcu_customer_protocol_statistics vcps on (vcps.customer_id = c.customer_id and vcps.market_mandant_id = vmm.market_mandant_id) 
     left outer join dsy_user cru on (cru.user_id = c.create_user_id)
     left outer join dsy_user chu on (chu.user_id = c.change_user_id)
;


CREATE VIEW v_customer_user_for_grid
 AS
select 
  cu.customer_user_id as customer_user_id,
  u.user_id as user_id,
  cu.customer_id as customer_id,   
  c.market_id as market_id,        
  c.customer_code as customer_code,
  c.customer_national_ident as customer_national_ident,
  c.customer_legal_name as customer_legal_name,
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


CREATE VIEW v_contact_for_grid
 AS
select
  c.contact_id as contact_id,   
  coalesce(dmm.market_id, cu.market_id) as market_id,        
  dmm.mandant_id as mandant_id,
  dmm.market_mandant_id as market_mandant_id,
  coalesce(dmk.market_name, cumk.market_name) as market_name,
  dmd.mandant_code as mandant_code,
  d.dealer_id as dealer_id,                                                       
  cu.customer_id as customer_id,  
  case when d.dealer_id is not null then 'D' when cu.customer_id is not null then 'C' else null end as contact_target_type,                                                    
  cu.customer_national_ident as contact_target_number,
  coalesce(d.dealer_name, cu.customer_legal_name) as contact_target_name,
  coalesce(d.dealer_number, coalesce(cu.customer_national_ident, substring(cu.customer_legal_name, 1, 3))) as contact_target_title,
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


CREATE VIEW v_customer_selection_member_for_grid
 AS
select
  csm.customer_selection_member_id as customer_selection_member_id, 
  csm.customer_selection_id as customer_selection_id,
  csm.customer_id as customer_id, 
  csm.customer_person_id as customer_person_id,     
  c.customer_code as customer_code,
  c.customer_national_ident as customer_national_ident,
  c.customer_legal_name as customer_legal_name,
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


CREATE VIEW v_sales_analysis_for_grid
 AS
select
  s.sale_id as sale_id,
  mm.market_id as market_id, 
  mm.mandant_id as mandant_id,  
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,
  s.customer_id as customer_id,
  s.leaser_customer_id as leaser_customer_id,
  s.protocol_id as protocol_id,
  s.protocol_car_model_id as protocol_car_model_id,
  s.dealer_id as dealer_id,
  case when s.deal_number is null then 'Indirect' else 'Direct' end as sales_type,
  case when s.deal_number is not null or pc.promo_code_id is not null then true else false end as is_b2b_sale,
  s.order_number as order_number,
  s.order_date as order_date,
  s.protocol_code as protocol_code,
  s.dealer_number as dealer_number,
  s.promo_code_1 as promo_code_1,
  s.promo_code_2 as promo_code_2,
  s.channel as channel,
  s.sub_channel as sub_channel,
  s.sub_sub_channel as sub_sub_channel,
  s.b2b_discount as b2b_discount,
  s.deal_number as deal_number,
  s.buyback_type as buyback_type,
  s.caf as caf,
  s.vin as vin,
  s.lcdv_code as lcdv_code,
  s.registration_number as registration_number,
  s.registration_date as registration_date,
  s.sales_date as sales_date,
  s.sales_cancellation_date as sales_cancellation_date,

  ecmv.car_model_version_name as car_model_version_name,
  ecmv.car_line_code as car_line_code,
  ecl.car_line_name as car_line_name,
  ecmv.car_body_code as car_body_code,
  ecmv.car_design_code as car_design_code,
  ecmv.car_engine_code as car_engine_code,
  ecmv.car_gear_box_code as car_gear_box_code,
  ecmv.car_country_code as car_country_code,
  ecmv.car_customer_segment_code as car_customer_segment_code,
  ecmv.car_model_year_code as car_model_year_code,
  ecmv.car_utilization_code as car_utilization_code,
  ecmv.car_fuel_code as car_fuel_code,

  s.contact_company_name as contact_company_name,
  s.contact_tva as contact_tva,          
  case when s.contact_customer_id is not null then true else false end as is_contact_customer_exists,
  s.contact_customer_id as contact_customer_id, 
  cc.customer_code as contact_customer_code,
  cc.customer_legal_name as contact_customer_legal_name,
  case when s.contact_protocol_id is not null then true else false end as is_contact_protocol_exists,
  s.contact_protocol_id as contact_protocol_id, 
  cp.protocol_code as contact_protocol_code,
  cpt.protocol_type_name as contact_protocol_type_name,
  case when s.protocol_id = cp.protocol_id then true else false end as is_contact_protocol_matches,
  case when s.contact_protocol_car_model_id is not null then true else false end as is_contact_protocol_car_model_exists,

  s.r_contact_company_name as r_contact_company_name,
  s.r_contact_tva as r_contact_tva,
  case when s.r_contact_customer_id is not null then true else false end as is_r_contact_customer_exists,
  s.r_contact_customer_id as r_contact_customer_id, 
  rcc.customer_code as r_contact_customer_code,
  rcc.customer_legal_name as r_contact_customer_legal_name,
  case when s.r_contact_protocol_id is not null then true else false end as is_r_contact_protocol_exists,
  s.r_contact_protocol_id as r_contact_protocol_id, 
  rcp.protocol_code as r_contact_protocol_code,
  rcpt.protocol_type_name as r_contact_protocol_type_name,
  case when s.protocol_id = rcp.protocol_id then true else false end as is_r_contact_protocol_matches,
  case when s.r_contact_protocol_car_model_id is not null then true else false end as is_r_contact_protocol_car_model_exists,

  s.direct_customer_rrdi as direct_customer_rrdi,
  case when s.direct_customer_id is not null then true else false end as is_direct_customer_exists,
  s.direct_customer_id as direct_customer_id, 
  dc.customer_code as direct_customer_code,
  dc.customer_legal_name as direct_customer_legal_name,
  case when s.direct_protocol_id is not null then true else false end as is_direct_protocol_exists,
  s.direct_protocol_id as direct_protocol_id, 
  dp.protocol_code as direct_protocol_code,
  dpt.protocol_type_name as direct_protocol_type_name,
  case when s.protocol_id = dp.protocol_id then true else false end as is_direct_protocol_matches,
  case when s.direct_protocol_car_model_id is not null then true else false end as is_direct_protocol_car_model_exists,

  s.direct_leaser_customer_rrdi as direct_leaser_customer_rrdi,
  case when s.direct_leaser_customer_id is not null then true else false end as is_direct_leaser_customer_exists,
  s.direct_leaser_customer_id as direct_leaser_customer_id, 
  dlc.customer_code as direct_leaser_customer_code,
  dlc.customer_legal_name as direct_leaser_customer_legal_name,
  case when s.direct_leaser_protocol_id is not null then true else false end as is_direct_leaser_protocol_exists,
  s.direct_leaser_protocol_id as direct_leaser_protocol_id, 
  dlp.protocol_code as direct_leaser_protocol_code,
  dlpt.protocol_type_name as direct_leaser_protocol_type_name,
  case when s.protocol_id = dlp.protocol_id then true else false end as is_direct_leaser_protocol_matches,
  case when s.direct_leaser_protocol_car_model_id is not null then true else false end as is_direct_leaser_protocol_car_model_exists,

  s.subscriber_direct_customer_rrdi as subscriber_direct_customer_rrdi,
  case when s.subscriber_direct_customer_id is not null then true else false end as is_subscriber_direct_customer_exists,
  s.subscriber_direct_customer_id as subscriber_direct_customer_id, 
  sdc.customer_code as subscriber_direct_customer_code,
  sdc.customer_legal_name as subscriber_direct_customer_legal_name,
  case when s.subscriber_direct_protocol_id is not null then true else false end as is_subscriber_direct_protocol_exists,
  s.subscriber_direct_protocol_id as subscriber_direct_protocol_id, 
  sdp.protocol_code as subscriber_direct_protocol_code,
  sdpt.protocol_type_name as subscriber_direct_protocol_type_name,
  case when s.protocol_id = sdp.protocol_id then true else false end as is_subscriber_direct_protocol_matches,
  case when s.subscriber_direct_protocol_car_model_id is not null then true else false end as is_subscriber_direct_protocol_car_model_exists,
  
  case when s.direct_customer_rrdi = s.subscriber_direct_customer_rrdi then true else false end as subscriber_direct_is_customer,
  case when s.direct_leaser_customer_rrdi = s.subscriber_direct_customer_rrdi then true else false end as subscriber_direct_is_leaser

from dsa_sale s
     join lsy_market_mandant mm on (mm.market_mandant_id = s.market_mandant_id)  
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)  
     left outer join dpr_promo_code pc on (pc.market_mandant_id = s.market_mandant_id and pc.promo_code = s.promo_code_1 and s.order_date between pc.valid_since and pc.valid_until)
     left outer join eca_external_car_model_version ecmv on (ecmv.market_mandant_id = s.market_mandant_id and ecmv.lcdv_code = s.lcdv_code)
     left outer join eca_external_car_line ecl on (ecl.market_mandant_id = ecmv.market_mandant_id and ecl.car_line_code = ecmv.car_line_code)
     left outer join dcu_customer cc on (cc.customer_id = s.contact_customer_id)
     left outer join dpr_protocol cp on (cp.protocol_id = s.contact_protocol_id)
     left outer join dpr_protocol_base_condition cpbc on (cpbc.protocol_base_condition_id = cp.protocol_base_condition_id)
     left outer join dpr_protocol_type cpt on (cpt.protocol_type_id = cpbc.protocol_type_id)
     left outer join dcu_customer rcc on (rcc.customer_id = s.r_contact_customer_id)
     left outer join dpr_protocol rcp on (rcp.protocol_id = s.r_contact_protocol_id)
     left outer join dpr_protocol_base_condition rcpbc on (rcpbc.protocol_base_condition_id = rcp.protocol_base_condition_id)
     left outer join dpr_protocol_type rcpt on (rcpt.protocol_type_id = rcpbc.protocol_type_id)
     left outer join dcu_customer dc on (dc.customer_id = s.direct_customer_id)
     left outer join dpr_protocol dp on (dp.protocol_id = s.direct_protocol_id)
     left outer join dpr_protocol_base_condition dpbc on (dpbc.protocol_base_condition_id = dp.protocol_base_condition_id)
     left outer join dpr_protocol_type dpt on (dpt.protocol_type_id = dpbc.protocol_type_id)
     left outer join dcu_customer dlc on (dlc.customer_id = s.direct_leaser_customer_id)
     left outer join dpr_protocol dlp on (dlp.protocol_id = s.direct_leaser_protocol_id)
     left outer join dpr_protocol_base_condition dlpbc on (dlpbc.protocol_base_condition_id = dlp.protocol_base_condition_id)
     left outer join dpr_protocol_type dlpt on (dlpt.protocol_type_id = dlpbc.protocol_type_id)
     left outer join dcu_customer sdc on (sdc.customer_id = s.subscriber_direct_customer_id)
     left outer join dpr_protocol sdp on (sdp.protocol_id = s.subscriber_direct_protocol_id)
     left outer join dpr_protocol_base_condition sdpbc on (sdpbc.protocol_base_condition_id = sdp.protocol_base_condition_id)
     left outer join dpr_protocol_type sdpt on (sdpt.protocol_type_id = sdpbc.protocol_type_id)

;
