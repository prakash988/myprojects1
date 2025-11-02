/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dpr_scoring_kpi_level DROP CONSTRAINT rel_dpr_scoring_kpi_level_2;
ALTER TABLE dpr_scoring_kpi_level DROP CONSTRAINT rel_dpr_scoring_kpi_level_1;

ALTER TABLE dpr_scoring_group_protocol_type DROP CONSTRAINT rel_dpr_scoring_group_protocol_type_2;

ALTER TABLE dpr_scoring_level DROP CONSTRAINT rel_dpr_scoring_level_1;

DROP TRIGGER tu_dpr_scoring_kpi_level ON dpr_scoring_kpi_level;
DROP TRIGGER ti_dpr_scoring_kpi_level ON dpr_scoring_kpi_level;

DROP INDEX idx_dpr_scoring_kpi_level_2;
DROP INDEX idx_dpr_scoring_kpi_level_1;

ALTER TABLE dpr_scoring_kpi_level DROP CONSTRAINT ak_dpr_scoring_kpi_level_1;
ALTER TABLE dpr_scoring_kpi_level DROP CONSTRAINT pk_dpr_scoring_kpi_level;

DROP TABLE dpr_scoring_kpi_level;

DROP INDEX idx_dpr_scoring_group_protocol_type_2;

ALTER TABLE dpr_scoring_group_protocol_type DROP CONSTRAINT ak_dpr_scoring_group_protocol_type_1;



DROP TRIGGER tu_dpr_scoring_level ON dpr_scoring_level;
DROP TRIGGER ti_dpr_scoring_level ON dpr_scoring_level;

DROP INDEX idx_dpr_scoring_level_1;

ALTER TABLE dpr_scoring_level DROP CONSTRAINT ak_dpr_scoring_level_1;
ALTER TABLE dpr_scoring_level DROP CONSTRAINT pk_dpr_scoring_level;

DROP TABLE dpr_scoring_level;

DROP SEQUENCE s_dpr_scoring_kpi_level;
DROP SEQUENCE s_dpr_scoring_level;


ALTER TABLE dpr_scoring_group_protocol_type ADD scoring_level Integer NOT NULL;
ALTER TABLE dpr_scoring_group_protocol_type ADD points_from Integer NOT NULL;
ALTER TABLE dpr_scoring_group_protocol_type ADD points_to Integer NOT NULL;

ALTER TABLE dpr_scoring_group_protocol_type ADD CONSTRAINT ak_dpr_scoring_group_protocol_type_1 UNIQUE (scoring_group_id,scoring_level);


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
  (select string_agg(d.dealer_number, ', ' order by d.dealer_number)
   from dpr_protocol_dealer_access pda       
        join dsy_dealer d on (d.dealer_id = pda.dealer_id)
   where pda.protocol_id = p.protocol_id and pda.is_deleted = false and pda.is_particular_dealer = true) as protocol_dealers,
  (select string_agg(c.customer_national_ident, ', ' order by c.customer_national_ident)
   from dpr_protocol_leaser pl       
        join dcu_customer_leaser cl on (cl.customer_leaser_id = pl.customer_leaser_id)
        join dcu_customer c on (c.customer_id = cl.leaser_customer_id)
   where pl.protocol_id = p.protocol_id and pl.is_deleted = false) as protocol_leasers,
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

