/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_car_model_history_for_grid;


DROP FUNCTION resolveCarModelHistoryAttributeValues(aCarModelHistoryId Integer,
aAttributeType character(1));


CREATE FUNCTION resolveCarModelHistoryAttributeValues(aCarModelHistoryId Integer,
aAttributeType character(1))
RETURNS Text
 LANGUAGE plpgsql
 VOLATILE
AS
$$
DECLARE carModelAttributeValues Text;     

BEGIN
  select
    string_agg(cma.value, ', ') 
  into carModelAttributeValues    
  from lca_car_model_attribute_history cma
  where cma.car_model_history_id = aCarModelHistoryId and cma.attribute_type = aAttributeType;
         
  return carModelAttributeValues;
END
$$
;


CREATE VIEW v_car_model_history_for_grid
 AS
select
  cmh.car_model_history_id as car_model_history_id,
  cmh.car_model_id as car_model_id,
  cmh.car_model_name as car_model_name,
  cmh.car_model_description as car_model_description,
  resolveCarModelHistoryAttributeValues(cmh.car_model_history_id, 'L') as car_line_code,
  (select ecl.car_line_name from eca_external_car_line ecl where ecl.market_mandant_id = cm.market_mandant_id and ecl.car_line_code = resolveCarModelHistoryAttributeValues(cmh.car_model_history_id, 'L')) as car_line_name,
  resolveCarModelHistoryAttributeValues(cmh.car_model_history_id, 'B') as body_condition,
  resolveIsCarModelHistoryAttributeIncluded(cmh.car_model_history_id, 'B') as is_body_condition_included,
  resolveCarModelHistoryAttributeValues(cmh.car_model_history_id, 'D') as design_condition,
  resolveIsCarModelHistoryAttributeIncluded(cmh.car_model_history_id, 'D') as is_design_condition_included,
  resolveCarModelHistoryAttributeValues(cmh.car_model_history_id, 'E') as engine_condition,
  resolveIsCarModelHistoryAttributeIncluded(cmh.car_model_history_id, 'E') as is_engine_condition_included,
  resolveCarModelHistoryAttributeValues(cmh.car_model_history_id, 'G') as gear_box_condition,
  resolveIsCarModelHistoryAttributeIncluded(cmh.car_model_history_id, 'G') as is_gear_box_condition_included,
  resolveCarModelHistoryAttributeValues(cmh.car_model_history_id, 'O') as country_condition,
  resolveIsCarModelHistoryAttributeIncluded(cmh.car_model_history_id, 'O') as is_country_condition_included,
  resolveCarModelHistoryAttributeValues(cmh.car_model_history_id, 'C') as customer_segment_condition,
  resolveIsCarModelHistoryAttributeIncluded(cmh.car_model_history_id, 'C') as is_customer_segment_condition_included,
  resolveCarModelHistoryAttributeValues(cmh.car_model_history_id, 'M') as model_year_condition,
  resolveIsCarModelHistoryAttributeIncluded(cmh.car_model_history_id, 'M') as is_model_year_condition_included,
  resolveCarModelHistoryAttributeValues(cmh.car_model_history_id, 'F') as fuel_type_condition,
  resolveIsCarModelHistoryAttributeIncluded(cmh.car_model_history_id, 'F') as is_fuel_type_condition_included,
  resolveCarModelHistoryAttributeValues(cmh.car_model_history_id, 'U') as utilization_type_condition,
  resolveIsCarModelHistoryAttributeIncluded(cmh.car_model_history_id, 'U') as is_utilization_type_condition_included, 
  resolveDisplayName(cmhu.first_name, cmhu.last_name) as changed_by_user_name,
  cmh.changed_at as changed_at

from lca_car_model_history cmh
     join lca_car_model cm on (cm.car_model_id = cmh.car_model_id)
     join dsy_user cmhu on (cmhu.user_id = cmh.changed_by)     

;
