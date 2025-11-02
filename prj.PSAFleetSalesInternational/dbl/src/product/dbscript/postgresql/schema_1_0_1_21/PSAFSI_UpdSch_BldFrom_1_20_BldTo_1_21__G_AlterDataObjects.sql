/*
  Alter database objects

  (c) 2020 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_protocol_request_car_model_for_grid;

ALTER TABLE dpr_protocol_request_car_model ALTER COLUMN transform_type TYPE Character(1);

ALTER TABLE dpr_protocol_request_car_model ADD CONSTRAINT protocol_request_transform_type_check CHECK (transform_type in ('V', 'N', 'D'));

CREATE VIEW v_protocol_request_car_model_for_grid
 AS
select
  prcm.protocol_request_car_model_id as protocol_request_car_model_id,
  prcm.protocol_request_id as protocol_request_id,    
  prcm.protocol_request_car_model_code as protocol_request_car_model_code,             
  cm.car_model_code as car_model_code, 
  cm.car_model_name as car_model_name,
  prcm.current_car_count as current_car_count,  
  prcm.current_discount as current_discount,  
  prcm.valid_since as valid_since,  
  prcm.valid_until as valid_until,  
  prcm.transform_type as transform_type,  
  prcm.requested_car_count as requested_car_count,  
  prcm.requested_discount as requested_discount,
  npbccmb.dependent_value_from as default_discount,  
  prcm.comment as comment,  
  prcm.state as state  

from dpr_protocol_request_car_model prcm
     join dpr_protocol_request pr on (pr.protocol_request_id = prcm.protocol_request_id)
     left outer join dpr_protocol_car_model pcm on (pcm.protocol_car_model_id = prcm.protocol_car_model_id)
     left outer join dpr_protocol_base_condition_car_model pbccm on (pbccm.protocol_base_condition_car_model_id = coalesce(pcm.protocol_base_condition_car_model_id, prcm.protocol_base_condition_car_model_id))
     left outer join lca_car_model cm on (cm.car_model_id = pbccm.car_model_id)        
     left outer join dpr_protocol_base_condition_car_model npbccm on (npbccm.protocol_base_condition_id = pr.protocol_base_condition_id and npbccm.car_model_id = cm.car_model_id)
     left outer join dpr_protocol_base_condition_car_model_bonus npbccmb on (npbccmb.protocol_base_condition_car_model_id = npbccm.protocol_base_condition_car_model_id and npbccmb.is_default = true) 
;
