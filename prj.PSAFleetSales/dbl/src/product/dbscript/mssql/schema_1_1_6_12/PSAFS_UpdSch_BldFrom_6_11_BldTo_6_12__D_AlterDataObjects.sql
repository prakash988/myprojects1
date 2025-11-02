/*
  Alter database objects

  (c) 2018 Baader Computer, Roman Kunovsky

*/

ALTER VIEW v_car_model_for_grid
 AS
  select
  cm.car_model_id as car_model_id,
  cm.mandant_id as mandant_id,
  cm.year as year,
  cm.car_model_code as car_model_code,
  cm.car_model_name as car_model_name,
  cm.car_model_description as car_model_description,
  cm.car_model_type as car_model_type,
  cm.active as active,
  case when exists (select 1 from lca_car_model_set_item cmsi where cmsi.car_model_id = cm.car_model_id) then 1 else 0 end as is_used,
  dbo.resolveCarModelAttributeValues(cm.car_model_id, 'L') as car_line_code,
  (select ecl.car_line_name from eca_external_car_line ecl where ecl.mandant_id = cm.mandant_id and ecl.car_line_code = dbo.resolveCarModelAttributeValues(cm.car_model_id, 'L')) as car_line_name,
  dbo.resolveCarModelAttributeValues(cm.car_model_id, 'B') as body_condition,
  dbo.resolveIsCarModelAttributeIncluded(cm.car_model_id, 'B') as is_body_condition_included,
  dbo.resolveCarModelAttributeValues(cm.car_model_id, 'D') as design_condition,
  dbo.resolveIsCarModelAttributeIncluded(cm.car_model_id, 'D') as is_design_condition_included,
  dbo.resolveCarModelAttributeValues(cm.car_model_id, 'E') as engine_condition,
  dbo.resolveIsCarModelAttributeIncluded(cm.car_model_id, 'E') as is_engine_condition_included,
  dbo.resolveCarModelAttributeValues(cm.car_model_id, 'G') as gear_box_condition,
  dbo.resolveIsCarModelAttributeIncluded(cm.car_model_id, 'G') as is_gear_box_condition_included,
  dbo.resolveCarModelAttributeValues(cm.car_model_id, 'O') as country_condition,
  dbo.resolveIsCarModelAttributeIncluded(cm.car_model_id, 'O') as is_country_condition_included,
  dbo.resolveCarModelAttributeValues(cm.car_model_id, 'C') as customer_segment_condition,
  dbo.resolveIsCarModelAttributeIncluded(cm.car_model_id, 'C') as is_customer_segment_condition_included,
  dbo.resolveCarModelAttributeValues(cm.car_model_id, 'M') as model_year_condition,
  dbo.resolveIsCarModelAttributeIncluded(cm.car_model_id, 'M') as is_model_year_condition_included,
  dbo.resolveCarModelAttributeValues(cm.car_model_id, 'F') as fuel_type_condition,
  dbo.resolveIsCarModelAttributeIncluded(cm.car_model_id, 'F') as is_fuel_type_condition_included,
  dbo.resolveCarModelAttributeValues(cm.car_model_id, 'U') as utilization_type_condition,
  dbo.resolveIsCarModelAttributeIncluded(cm.car_model_id, 'U') as is_utilization_type_condition_included, 
  cm.is_specific_car_model as is_specific_car_model,
  cm.lcdv_code as lcdv_code,  
  dbo.resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  cm.created_at as created_at,
  dbo.resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  cm.changed_at as changed_at

from lca_car_model cm
     left outer join dsy_user cru on (cru.user_id = cm.created_by)
     left outer join dsy_user chu on (chu.user_id = cm.changed_by)     
where cm.car_model_type in ('I', 'M')     

go