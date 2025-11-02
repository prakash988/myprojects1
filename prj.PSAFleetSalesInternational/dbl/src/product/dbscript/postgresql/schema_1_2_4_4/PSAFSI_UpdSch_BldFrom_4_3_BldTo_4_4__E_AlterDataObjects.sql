/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/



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
  cms.origin_type as origin_type, 
  cms.year as year,
  cms.car_model_set_code,
  cms.car_model_set_name as car_model_set_name,
  cms.car_model_set_description as car_model_set_description, 
  cms.car_model_set_type as car_model_set_type, 
  cms.active as active, 
  case when exists (select 1 from dpr_protocol_base_condition pbc where pbc.car_model_set_id = cms.car_model_set_id) then true else false end as is_used, 
  cms.is_available_for_dealers as is_available_for_dealers,   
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
  cm.origin_type as origin_type,
  cm.year as year,
  cm.car_model_code as car_model_code,
  cm.car_model_name as car_model_name,
  cm.car_model_description as car_model_description,
  cm.car_model_type as car_model_type,
  cm.active as active,   
  case when exists (select 1 from lca_car_model_set_item cmsi where cmsi.car_model_id = cm.car_model_id) then true else false end as is_used,
  case when cmc.car_model_id is not null then cmc.car_line_code else resolveCarModelAttributeValues(cm.car_model_id, 'L') end as car_line_code,
  (select ecl.car_line_name from eca_external_car_line ecl where ecl.market_mandant_id = cm.market_mandant_id and ecl.car_line_code = coalesce(cmc.car_line_code, resolveCarModelAttributeValues(cm.car_model_id, 'L'))) as car_line_name,
  case when cmc.car_model_id is not null then cmc.body_condition else resolveCarModelAttributeValues(cm.car_model_id, 'B') end as body_condition,
  case when cmc.car_model_id is not null then cmc.is_body_condition_included else resolveIsCarModelAttributeIncluded(cm.car_model_id, 'B') end as is_body_condition_included,
  case when cmc.car_model_id is not null then cmc.design_condition else resolveCarModelAttributeValues(cm.car_model_id, 'D') end as design_condition,
  case when cmc.car_model_id is not null then cmc.is_design_condition_included else resolveIsCarModelAttributeIncluded(cm.car_model_id, 'D') end as is_design_condition_included,
  case when cmc.car_model_id is not null then cmc.engine_condition else resolveCarModelAttributeValues(cm.car_model_id, 'E') end as engine_condition,
  case when cmc.car_model_id is not null then cmc.is_engine_condition_included else resolveIsCarModelAttributeIncluded(cm.car_model_id, 'E') end as is_engine_condition_included,
  case when cmc.car_model_id is not null then cmc.gear_box_condition else resolveCarModelAttributeValues(cm.car_model_id, 'G') end as gear_box_condition,
  case when cmc.car_model_id is not null then cmc.is_gear_box_condition_included else resolveIsCarModelAttributeIncluded(cm.car_model_id, 'G') end as is_gear_box_condition_included,
  case when cmc.car_model_id is not null then cmc.country_condition else resolveCarModelAttributeValues(cm.car_model_id, 'O') end as country_condition,
  case when cmc.car_model_id is not null then cmc.is_country_condition_included else resolveIsCarModelAttributeIncluded(cm.car_model_id, 'O') end as is_country_condition_included,
  case when cmc.car_model_id is not null then cmc.customer_segment_condition else resolveCarModelAttributeValues(cm.car_model_id, 'C') end as customer_segment_condition,
  case when cmc.car_model_id is not null then cmc.is_customer_segment_condition_included else resolveIsCarModelAttributeIncluded(cm.car_model_id, 'C') end as is_customer_segment_condition_included,
  case when cmc.car_model_id is not null then cmc.model_year_condition else resolveCarModelAttributeValues(cm.car_model_id, 'M') end as model_year_condition,
  case when cmc.car_model_id is not null then cmc.is_model_year_condition_included else resolveIsCarModelAttributeIncluded(cm.car_model_id, 'M') end as is_model_year_condition_included,
  case when cmc.car_model_id is not null then cmc.fuel_type_condition else resolveCarModelAttributeValues(cm.car_model_id, 'F') end as fuel_type_condition,
  case when cmc.car_model_id is not null then cmc.is_fuel_type_condition_included else resolveIsCarModelAttributeIncluded(cm.car_model_id, 'F') end as is_fuel_type_condition_included,
  case when cmc.car_model_id is not null then cmc.utilization_type_condition else resolveCarModelAttributeValues(cm.car_model_id, 'U') end as utilization_type_condition,
  case when cmc.car_model_id is not null then cmc.is_utilization_type_condition_included else resolveIsCarModelAttributeIncluded(cm.car_model_id, 'U') end as is_utilization_type_condition_included, 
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
     left outer join lca_calculated_car_model_attribute_conditions cmc on (cmc.car_model_id = cm.car_model_id)
     left outer join dsy_user cru on (cru.user_id = cm.created_by)
     left outer join dsy_user chu on (chu.user_id = cm.changed_by)     
where cm.car_model_type in ('I', 'M')     
;



DROP VIEW v_protocol_base_condition_for_grid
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
  pbc.origin_type as origin_type,
  pbc.protocol_base_condition_code as protocol_base_condition_code,
  pbc.protocol_base_condition_name as protocol_base_condition_name,
  pt.protocol_type_name as protocol_type_name,    
  pt.protocol_level as protocol_level,
  pt.protocol_sales_type as protocol_sales_type,     
  resolveProtocolBehaviorType(pt.car_model_set_type) as protocol_behavior_type, 
  cms.car_model_set_id as car_model_set_id,
  cms.car_model_set_code as car_model_set_code,
  cms.car_model_set_name as car_model_set_name,
  (select string_agg(pc.promo_code, ', ') from dpr_protocol_base_condition_promo_code pbcpc join dpr_promo_code pc on (pc.promo_code_id = pbcpc.promo_code_id) where pbcpc.protocol_base_condition_id = pbc.protocol_base_condition_id and pbcpc.is_default = true) as default_promo_codes, 
  (select string_agg(pc.promo_code, ', ') from dpr_protocol_base_condition_promo_code pbcpc join dpr_promo_code pc on (pc.promo_code_id = pbcpc.promo_code_id) where pbcpc.protocol_base_condition_id = pbc.protocol_base_condition_id and pbcpc.is_default = false) as available_promo_codes, 
  pbc.valid_since as valid_since,
  pbc.valid_until as valid_until,
  resolveProtocolBaseConditionLifecycleState(pbc.valid_since, pbc.valid_until, pbc.is_prepared) as state,
  (select count(*) from dpr_protocol_base_condition_car_model pbccm where pbccm.protocol_base_condition_id = pbc.protocol_base_condition_id and pbccm.protocol_id is null) as car_model_count,
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name, 
  pbc.create_date as created_at,
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name, 
  pbc.changed_at as changed_at,
  pbc.document_id as document_id,
  d.name as document_name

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



DROP VIEW v_promo_code_for_grid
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
  pc.origin_type as origin_type, 
  pc.promo_code as promo_code,   
  pc.promo_code_name as promo_code_name,   
  pcg.promo_code_group_name as promo_code_group_name,
  pc.valid_since as valid_since,
  pc.valid_until as valid_until,      
  resolveDataLifecycleState(pc.valid_since, pc.valid_until, true) as state,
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



DROP VIEW v_protocol_type_for_grid
;
CREATE VIEW v_protocol_type_for_grid
 AS
select 
  pt.protocol_type_id as protocol_type_id,
  mm.market_id as market_id,
  mm.mandant_id as mandant_id,
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,     
  pt.origin_type as origin_type,        
  pt.protocol_type_code as protocol_type_code,
  pt.protocol_type_name as protocol_type_name,
  pt.protocol_level as protocol_level,
  pt.protocol_sales_type as protocol_sales_type,  
  pt.protocol_buyback_type as protocol_buyback_type,    
  resolveProtocolBehaviorType(pt.car_model_set_type) as protocol_behavior_type, 
  (case pt.active when true then 'A' else 'I' end) as state, 
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  pt.created_at as created_at, 
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  pt.changed_at as changed_at   

from dpr_protocol_type pt 
     join lsy_market_mandant mm on (mm.market_mandant_id = pt.market_mandant_id)
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)
     left outer join dsy_user cru on (cru.user_id = pt.created_by)  
     left outer join dsy_user chu on (chu.user_id = pt.changed_by)  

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
  (select string_agg(pc.promo_code, ', ' order by pc.promo_code)
   from dpr_protocol_promo_code ppc       
        join dpr_promo_code pc on (pc.promo_code_id = ppc.promo_code_id) 
   where ppc.protocol_id = p.protocol_id) as promo_codes,
  (select string_agg(pc.promo_code_name, ', ' order by pc.promo_code)
   from dpr_protocol_promo_code ppc       
        join dpr_promo_code pc on (pc.promo_code_id = ppc.promo_code_id) 
   where ppc.protocol_id = p.protocol_id) as promo_code_names,     
  resolveProtocolOwnerUserId(p.kam_district_id, p.sales_area_id) as owner_user_id,
  resolveProtocolOwnerUserName(p.kam_district_id, p.sales_area_id) as owner_user_name,
  resolveProtocolOwnerAreaName(p.kam_district_id, p.sales_area_id) as owner_area_name,
  p.valid_since as valid_since,
  p.valid_until as valid_until,      
  p.protocol_state as protocol_state,
  resolveDisplayName(psu.first_name, psu.last_name) as protocol_state_changed_by_user_name,
  p.protocol_state_changed_at as protocol_state_changed_at,    
  case when p.protocol_state in ('P', 'B', 'W') then true else false end as is_open_protocol_state, 
  p.responsible_user_group as responsible_user_group, 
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
     join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = p.protocol_base_condition_id)
     join dpr_protocol_type pt on (pt.protocol_type_id = pbc.protocol_type_id)
     join lsy_market_mandant mm on (mm.market_mandant_id = pt.market_mandant_id)  
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)  
     join dsy_user psu on (psu.user_id = p.protocol_state_changed_by)
     join dsy_user cru on (cru.user_id = p.created_by)
     join dsy_user chu on (chu.user_id = p.changed_by)

;



