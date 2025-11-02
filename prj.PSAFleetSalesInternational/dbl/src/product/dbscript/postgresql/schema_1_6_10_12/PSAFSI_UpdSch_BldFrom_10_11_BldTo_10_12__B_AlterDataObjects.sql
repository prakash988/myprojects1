/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dfa_financial_approval DROP CONSTRAINT check_dfa_financial_approval_3;

ALTER TABLE dfa_financial_approval RENAME COLUMN payment_terms_in_days TO payment_term_lead_time_in_days; 
ALTER TABLE dfa_financial_approval ADD payment_term_lead_time_type_id Integer;
ALTER TABLE dfa_financial_approval ADD payment_term_lead_time_type_name Character varying(100);
ALTER TABLE dfa_financial_approval ADD payment_term_lead_time_id Integer;

begin transaction;

update dfa_financial_approval
set payment_term_lead_time_type_name = 'cash'
where payment_term_lead_time_in_days = 0;

update dfa_financial_approval
set payment_term_lead_time_type_name = 'unknown'
where payment_term_lead_time_in_days is not null and payment_term_lead_time_in_days <> 0;

commit;
	
ALTER TABLE dfa_financial_approval ADD CONSTRAINT check_dfa_financial_approval_3 CHECK ((origin_type <> 'A') or (
total_car_count is not null and
ice_car_count is not null and
bev_percentage is not null and
bev_car_count is not null and
phev_percentage is not null and
phev_car_count is not null and
gross_profit_per_car is not null and
gross_profit_ratio is not null and
gross_profit_gap is not null and
exchange_rate is not null and
financial_approval_customer_category_id is not null and
sales_type is not null and
financing_type is not null and
((payment_term_lead_time_type_name is not null and payment_term_lead_time_in_days is not null and payment_term_lead_time_type_id is null and payment_term_lead_time_id is null) or
 (payment_term_lead_time_type_name is null and payment_term_lead_time_type_id is not null and 
   ((payment_term_lead_time_in_days is null and payment_term_lead_time_id is not null) or (payment_term_lead_time_in_days is not null and payment_term_lead_time_id is null)))) and
price_guarantee_in_months is not null and
discount_guarantee_in_months is not null and
car_utilization_type is not null and
buyback_type is not null and
scheduled_delivery_since is not null and
scheduled_delivery_until is not null and
market_type is not null and
comment is not null));



DROP VIEW v_customer_for_grid;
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
  coalesce(cpt.payment_term_lead_time_type_id, dptltt.payment_term_lead_time_type_id) as payment_term_lead_time_type_id,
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



DROP VIEW v_promo_code_for_grid;
CREATE VIEW v_promo_code_for_grid
 AS
select
  pc.promo_code_id as promo_code_id,
  mm.market_id as market_id,
  mm.mandant_id as mandant_id,
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,  
  pc.origin_type as origin_type, 
  pc.promo_code as promo_code,   
  pc.promo_code_name as promo_code_name,   
  pcg.promo_code_group_name as promo_code_group_name,
  pc.valid_since as valid_since,
  pc.valid_until as valid_until,      
  resolveDataLifecycleState(pc.valid_since, pc.valid_until, true) as state,  
  (select string_agg(ssc.sub_sub_channel_name, ', ') from dpr_promo_code_sub_sub_channel pcssc join dpr_sub_sub_channel ssc on (ssc.sub_sub_channel_id = pcssc.sub_sub_channel_id) where pcssc.promo_code_id = pc.promo_code_id) as sub_sub_channel_names, 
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



DROP VIEW v_protocol_for_grid;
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
  coalesce(cpt.payment_term_lead_time_type_id, dptltt.payment_term_lead_time_type_id) as payment_term_lead_time_type_id,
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



DROP VIEW v_protocol_request_for_grid;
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
  coalesce(cpt.payment_term_lead_time_type_id, dptltt.payment_term_lead_time_type_id) as payment_term_lead_time_type_id,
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

ALTER TABLE dfa_financial_approval ADD CONSTRAINT rel_dfa_financial_approval_12 FOREIGN KEY (payment_term_lead_time_type_id) REFERENCES lsy_payment_term_lead_time_type (payment_term_lead_time_type_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval ADD CONSTRAINT rel_dfa_financial_approval_13 FOREIGN KEY (payment_term_lead_time_id) REFERENCES lsy_payment_term_lead_time (payment_term_lead_time_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
