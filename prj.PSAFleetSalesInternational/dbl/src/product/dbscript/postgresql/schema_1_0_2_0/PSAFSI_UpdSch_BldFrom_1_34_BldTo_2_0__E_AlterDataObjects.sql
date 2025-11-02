/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_car_model_for_grid;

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
