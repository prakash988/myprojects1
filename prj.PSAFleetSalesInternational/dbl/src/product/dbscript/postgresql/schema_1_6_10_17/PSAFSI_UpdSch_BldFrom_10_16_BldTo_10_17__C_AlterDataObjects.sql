/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dsy_email_template_configuration DROP CONSTRAINT email_template_type_check;

ALTER TABLE dsy_email_template_configuration ADD CONSTRAINT email_template_type_check CHECK (email_template_type in ('FANV', 'FAIV', 'FAVA', 'FAC', 'FAA', 'FAR', 'FARC', 'FAPA',
                        'CPTC', 'CPTIV', 'CPTACR', 'CPTACA', 'CPTAA', 'CPTAR', 'CPTAV', 'CPTAIV'));


ALTER TABLE dsy_email_notification_event_type DROP CONSTRAINT email_notification_event_type_check;
ALTER TABLE dsy_email_notification_event_type ADD CONSTRAINT email_notification_event_type_check CHECK (event_type in ('CPTC', 'CPTIV', 'CPTACR', 'CPTACA'));


DROP VIEW v_customer_for_grid
;
CREATE VIEW v_customer_for_grid
 AS

select 
  c.customer_id as customer_id,    
  c.market_id as market_id,       
  mk.market_name as market_name, 
  c.customer_code as customer_code,
  c.customer_national_ident as customer_national_ident,
  c.customer_vat_ident as customer_vat_ident,
  c.customer_legal_name as customer_legal_name,   
  c.duns_number as duns_number,
  c.street as street,
  c.street_number as street_number,
  c.city as city,
  c.zip as zip,     
  c.customer_care_type as customer_care_type, 
  resolveDisplayName(kamu.first_name, kamu.last_name) as responsible_kam_user_name,
  kamd.kam_district_name as kam_district_name,  
  c.customer_type as customer_type,  
  c.is_leaser as is_leaser,  
  c.leaser_type as leaser_type, 
  cbt.customer_business_type_name as customer_business_type_name, 
  cc.customer_classification_name as customer_classification_name, 
  c.customer_buy_phase_state as customer_buy_phase_state,
  case when c.customer_care_type = 'K' then true else false end as is_direct_customer_care,
  c.customer_relation_type as customer_relation_type, 
  c.master_customer_id as master_customer_id,
  mc.customer_legal_name as master_customer_legal_name,
  ptltt.payment_term_lead_time_type_id as payment_term_lead_time_type_id,
  ptltt.payment_term_lead_time_type_name as payment_term_lead_time_type_name,
  ptltt.resource_key_id as payment_term_lead_time_type_resource_key_id,
  ptlt.lead_time_in_days as payment_term_lead_time_in_days,
  ccpp.total_annual_demand as total_annual_demand, 
  ccpp.peugeot_annual_demand as peugeot_annual_demand,  
  ccpp.citroen_annual_demand as citroen_annual_demand,  
  ccpp.ds_annual_demand as ds_annual_demand,  
  ccpp.opel_annual_demand as opel_annual_demand,
  ccpp.car_pool_car_count as car_count,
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
     left outer join dcu_customer mc on (mc.customer_id = c.master_customer_id)
     left outer join lsy_kam_district kamd on (kamd.kam_district_id = coalesce(c.preferred_kam_district_id, c.kam_district_id))
     left outer join dsy_user kamu on (kamu.user_id = kamd.responsible_user_id)   
     left outer join lcu_customer_classification cc on (cc.customer_classification_id = c.customer_classification_id)
     left outer join lcu_customer_business_type cbt on (cbt.customer_business_type_id = c.customer_business_type_id)
     left outer join dcu_customer_car_pool_profile ccpp on (ccpp.customer_id = c.customer_id and ccpp.year = date_part('year', currentTimestamp())) 
     left outer join dcu_customer_payment_term cpt on (cpt.customer_payment_term_id = c.current_customer_payment_term_id)
     left outer join lsy_payment_term_lead_time_type dptltt on (dptltt.is_default = true)
     left outer join lsy_payment_term_lead_time_type ptltt on (ptltt.payment_term_lead_time_type_id = coalesce(cpt.payment_term_lead_time_type_id, dptltt.payment_term_lead_time_type_id))
     left outer join lsy_payment_term_lead_time ptlt on (ptlt.payment_term_lead_time_id = cpt.payment_term_lead_time_id)
     left outer join lsy_market_mandant pmm on (pmm.market_id = c.market_id and pmm.mandant_id = 1)
     left outer join dcu_customer_protocol_statistics pcps on (pcps.customer_id = c.customer_id and pcps.market_mandant_id = pmm.market_mandant_id) 
     left outer join lsy_market_mandant cmm on (cmm.market_id = c.market_id and cmm.mandant_id = 2)
     left outer join dcu_customer_protocol_statistics ccps on (ccps.customer_id = c.customer_id and ccps.market_mandant_id = cmm.market_mandant_id) 
     left outer join lsy_market_mandant dmm on (dmm.market_id = c.market_id and dmm.mandant_id = 3)
     left outer join dcu_customer_protocol_statistics dcps on (dcps.customer_id = c.customer_id and dcps.market_mandant_id = dmm.market_mandant_id) 
     left outer join lsy_market_mandant omm on (omm.market_id = c.market_id and omm.mandant_id = 4)
     left outer join dcu_customer_protocol_statistics ocps on (ocps.customer_id = c.customer_id and ocps.market_mandant_id = omm.market_mandant_id) 
     left outer join lsy_market_mandant vmm on (vmm.market_id = c.market_id and vmm.mandant_id = 5)
     left outer join dcu_customer_protocol_statistics vcps on (vcps.customer_id = c.customer_id and vcps.market_mandant_id = vmm.market_mandant_id) 
     left outer join dsy_user cru on (cru.user_id = c.create_user_id)
     left outer join dsy_user chu on (chu.user_id = c.change_user_id)

;



DROP VIEW v_protocol_for_grid
;
CREATE VIEW v_protocol_for_grid
 AS
select
  p.protocol_id as protocol_id,       
  mm.market_id as market_id, 
  mm.mandant_id as mandant_id,  
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,   
  p.origin_type as origin_type, 
  c.customer_id as customer_id,           
  c.customer_code as customer_code,
  c.customer_national_ident as customer_national_ident,
  c.customer_legal_name as customer_legal_name,
  null as parent_customer_id,
  null as parent_customer_name,  
  p.protocol_code as protocol_code,  
  pt.protocol_type_name as protocol_type_name,
  pt.protocol_level as protocol_level,
  pt.protocol_sales_type as protocol_sales_type,   
  resolveProtocolBehaviorType(pt.car_model_set_type) as protocol_behavior_type, 
  ptltt.payment_term_lead_time_type_id as payment_term_lead_time_type_id,
  ptltt.payment_term_lead_time_type_name as payment_term_lead_time_type_name,
  ptltt.resource_key_id as payment_term_lead_time_type_resource_key_id,
  ptlt.lead_time_in_days as payment_term_lead_time_in_days,  
  (select string_agg(pc.promo_code, ', ' order by pc.promo_code)
   from dpr_protocol_promo_code ppc       
        join dpr_promo_code pc on (pc.promo_code_id = ppc.promo_code_id) 
   where ppc.protocol_id = p.protocol_id) as promo_codes,
  (select string_agg(pc.promo_code_name, ', ' order by pc.promo_code)
   from dpr_protocol_promo_code ppc       
        join dpr_promo_code pc on (pc.promo_code_id = ppc.promo_code_id) 
   where ppc.protocol_id = p.protocol_id) as promo_code_names,   
  p.kam_district_id as kam_district_id,  
  p.sales_area_id as sales_area_id,
  sa.sales_area_type as sales_area_type,
  resolveProtocolOwnerUserId(p.kam_district_id, p.sales_area_id) as owner_user_id,
  resolveProtocolOwnerUserName(p.kam_district_id, p.sales_area_id) as owner_user_name,
  resolveProtocolOwnerAreaName(p.kam_district_id, p.sales_area_id) as owner_area_name,
  resolveProtocolOwnerAreaType(p.kam_district_id, p.sales_area_id) as owner_area_type,
  p.valid_since as valid_since,
  p.valid_until as valid_until,      
  p.protocol_state as protocol_state,
  resolveDisplayName(psu.first_name, psu.last_name) as protocol_state_changed_by_user_name,
  p.protocol_state_changed_at as protocol_state_changed_at,    
  case when p.protocol_state in ('P', 'B', 'O', 'D', 'W') then true else false end as is_open_protocol_state, 
  p.responsible_user_group as responsible_user_group,  
  p.financing_type as financing_type, 
  resolveProtocolProfitabilityStudyState(cps.profitability_study_id, cps.state) as current_profitability_study_state,
  0 as current_car_count,
  0 as target_car_count,
  p.comment as comment,     
  p.dealer_access_type as dealer_access_type, 
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  p.created_at as created_at, 
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  p.changed_at as changed_at 
  
from dpr_protocol p
     join dcu_customer c on (c.customer_id = p.customer_id)   
     left outer join lsy_sales_area sa on (sa.sales_area_id = p.sales_area_id)
     left outer join dcu_customer_payment_term cpt on (cpt.customer_payment_term_id = c.current_customer_payment_term_id)
     left outer join lsy_payment_term_lead_time_type dptltt on (dptltt.is_default = true)
     left outer join lsy_payment_term_lead_time_type ptltt on (ptltt.payment_term_lead_time_type_id = coalesce(cpt.payment_term_lead_time_type_id, dptltt.payment_term_lead_time_type_id))
     left outer join lsy_payment_term_lead_time ptlt on (ptlt.payment_term_lead_time_id = cpt.payment_term_lead_time_id)
     join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = p.protocol_base_condition_id)
     join dpr_protocol_type pt on (pt.protocol_type_id = pbc.protocol_type_id) 
     join lsy_market_mandant mm on (mm.market_mandant_id = pt.market_mandant_id)  
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)
     left outer join dpr_profitability_study cps on (cps.profitability_study_id = p.current_profitability_study_id)   
     join dsy_user psu on (psu.user_id = p.protocol_state_changed_by)
     join dsy_user cru on (cru.user_id = p.created_by)
     join dsy_user chu on (chu.user_id = p.changed_by)    
     
;



DROP VIEW v_protocol_request_for_grid
;
CREATE VIEW v_protocol_request_for_grid
 AS
select
  pr.protocol_request_id as protocol_request_id,
  mm.market_id as market_id,
  mm.mandant_id as mandant_id,
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,
  pr.protocol_request_code as protocol_request_code,
  pr.protocol_request_type as protocol_request_type,  
  p.protocol_id as protocol_id, 
  pt.protocol_type_name as  protocol_type_name,
  pt.protocol_level as protocol_level,
  pt.protocol_sales_type as protocol_sales_type,
   ptltt.payment_term_lead_time_type_id as payment_term_lead_time_type_id,
  ptltt.payment_term_lead_time_type_name as payment_term_lead_time_type_name,
  ptltt.resource_key_id as payment_term_lead_time_type_resource_key_id,
  ptlt.lead_time_in_days as payment_term_lead_time_in_days,  
  (select string_agg(pc.promo_code, ', ' order by pc.promo_code)
   from dpr_protocol_promo_code ppc       
        join dpr_promo_code pc on (pc.promo_code_id = ppc.promo_code_id) 
   where ppc.protocol_id = p.protocol_id) as promo_codes,
  (select string_agg(pc.promo_code_name, ', ' order by pc.promo_code)
   from dpr_protocol_promo_code ppc       
        join dpr_promo_code pc on (pc.promo_code_id = ppc.promo_code_id) 
   where ppc.protocol_id = p.protocol_id) as promo_code_names,     
  p.kam_district_id as kam_district_id,  
  p.sales_area_id as sales_area_id,
  sa.sales_area_type as sales_area_type,
  resolveProtocolOwnerUserId(p.kam_district_id, p.sales_area_id) as owner_user_id,
  resolveProtocolOwnerUserName(p.kam_district_id, p.sales_area_id) as owner_user_name,   
  resolveProtocolOwnerAreaName(p.kam_district_id, p.sales_area_id) as owner_area_name,  
  resolveProtocolOwnerAreaType(p.kam_district_id, p.sales_area_id) as owner_area_type,
  c.customer_id as customer_id,           
  c.customer_code as customer_code,
  c.customer_national_ident as customer_national_ident,
  c.customer_legal_name as customer_legal_name,
  d.dealer_id as dealer_id,
  d.dealer_number as dealer_number,
  d.dealer_name as dealer_name,
  (select count(*) from dpr_protocol_request_car_model prcm where prcm.protocol_request_id = pr.protocol_request_id and prcm.state in ('P', 'A')) as car_model_count,
  ccpp.total_annual_demand as total_annual_demand,
  pr.comment as comment,
  pr.protocol_request_state as protocol_request_state,
  (case when pr.protocol_request_state in ('A', 'R') then true else false end) as is_processed,
  coalesce(prs.financing_type, p.financing_type) as financing_type,       
  resolveProtocolProfitabilityStudyState(cps.profitability_study_id, cps.state) as current_profitability_study_state, 
  resolveDisplayName(cu.first_name, cu.last_name) as created_by_user_name,
  pr.created_at as created_at,                 
  pr.responsible_user_id as responsible_user_id, 
  resolveDisplayName(ru.first_name, ru.last_name) as responsible_user_name,
  pr.responsible_user_group

from dpr_protocol_request pr
     join dpr_protocol p on (p.protocol_id = pr.protocol_id)
     join dcu_customer c on (c.customer_id = p.customer_id)     
     left outer join dcu_customer_payment_term cpt on (cpt.customer_payment_term_id = c.current_customer_payment_term_id)
     left outer join lsy_payment_term_lead_time_type dptltt on (dptltt.is_default = true)             
     left outer join lsy_payment_term_lead_time_type ptltt on (ptltt.payment_term_lead_time_type_id = coalesce(cpt.payment_term_lead_time_type_id, dptltt.payment_term_lead_time_type_id))
     left outer join lsy_payment_term_lead_time ptlt on (ptlt.payment_term_lead_time_id = cpt.payment_term_lead_time_id)
     left outer join dpr_protocol_request_solicitation prs on (prs.protocol_request_id = pr.protocol_request_id)
     left outer join dcu_customer_car_pool_profile ccpp on (ccpp.customer_id = c.customer_id and ccpp.year = date_part('year', currentTimestamp()))
     left outer join dsy_dealer d on (d.dealer_id = pr.dealer_id)  
     left outer join lsy_sales_area sa on (sa.sales_area_id = p.sales_area_id)
     join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = p.protocol_base_condition_id)
     join dpr_protocol_type pt on (pt.protocol_type_id = pbc.protocol_type_id)
     join lsy_market_mandant mm on (mm.market_mandant_id = pt.market_mandant_id)  
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)         
     left outer join dpr_profitability_study cps on (cps.profitability_study_id = pr.current_profitability_study_id)        
     join dsy_user cu on (cu.user_id = pr.created_by)
     left outer join dsy_user ru on (ru.user_id = pr.responsible_user_id)  
;



DROP VIEW v_payment_term_lead_time_type_for_grid
;
CREATE VIEW v_payment_term_lead_time_type_for_grid
 AS
select 
  ptltt.payment_term_lead_time_type_id as payment_term_lead_time_type_id,
  ptltt.payment_term_lead_time_type_code as payment_term_lead_time_type_code,
  ptltt.payment_term_lead_time_type_name as payment_term_lead_time_type_name,   
  ptltt.resource_key_id as resource_key_id,
  ptltt.active as active,
  ptltt.is_default as is_default,
  (select string_agg(m.market_code, ', ' order by m.market_code)
   from lsy_payment_term_lead_time_type_restriction ptlttr
        join lsy_market m on (m.market_id = ptlttr.market_id)
   where ptlttr.payment_term_lead_time_type_id = ptltt.payment_term_lead_time_type_id) as market_codes,
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  ptltt.created_at as created_at, 
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  ptltt.changed_at as changed_at 
  
from lsy_payment_term_lead_time_type ptltt 
     join dsy_user cru on (cru.user_id = ptltt.created_by)
     join dsy_user chu on (chu.user_id = ptltt.changed_by)

;
