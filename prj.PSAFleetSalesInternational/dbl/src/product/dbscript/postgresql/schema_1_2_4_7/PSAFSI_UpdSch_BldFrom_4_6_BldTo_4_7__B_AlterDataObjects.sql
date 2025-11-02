/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/


ALTER TABLE dpr_protocol_authorization_discount ADD is_conflict Boolean NOT NULL;
ALTER TABLE dpr_protocol_authorization_discount ADD is_import_error Boolean NOT NULL;


CREATE VIEW v_protocol_authorization_car_model_for_grid
 AS
select 
  pacm.protocol_authorization_car_model_id as protocol_authorization_car_model_id,
  pacm.protocol_authorization_id as protocol_authorization_id,
  cm.car_model_id as car_model_id,
  cm.car_model_code as car_model_code,
  cm.car_model_name as car_model_name,
  coalesce(cmecl.external_car_line_id, ecl.external_car_line_id) as external_car_line_id,
  coalesce(cmecl.car_line_code, ecl.car_line_code) as car_line_code,
  coalesce(cmecl.car_line_name, ecl.car_line_name) as car_line_name,
  ecu.external_car_utilization_id as external_car_utilization_id,
  ecu.car_utilization_code as car_utilization_code,
  ecu.car_utilization_name as car_utilization_name

from dpr_protocol_authorization_car_model pacm
     left outer join lca_car_model cm on (cm.car_model_id = pacm.car_model_id)
     left outer join lca_calculated_car_model_attribute_conditions cmc on (cmc.car_model_id = cm.car_model_id)	 
	 left outer join eca_external_car_line cmecl on (cmecl.market_mandant_id = cm.market_mandant_id and cmecl.car_line_code = coalesce(cmc.car_line_code, resolveCarModelAttributeValues(cm.car_model_id, 'L')))
     left outer join eca_external_car_line ecl on (ecl.external_car_line_id = pacm.external_car_line_id)
     left outer join eca_external_car_utilization ecu on (ecu.external_car_utilization_id = pacm.external_car_utilization_id)
;


CREATE VIEW v_protocol_authorization_discount_history_for_grid
 AS
select 
  padh.protocol_authorization_discount_history_id as protocol_authorization_discount_history_id,
  padh.protocol_authorization_discount_id as protocol_authorization_discount_id,
  padh.discount as discount,
  pad.discount_value_type as discount_value_type,
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  padh.changed_at as changed_at  

from dpr_protocol_authorization_discount_history padh
     join dpr_protocol_authorization_discount pad on (pad.protocol_authorization_discount_id = padh.protocol_authorization_discount_id) 
     join dsy_user chu on (chu.user_id = padh.changed_by) 
;

