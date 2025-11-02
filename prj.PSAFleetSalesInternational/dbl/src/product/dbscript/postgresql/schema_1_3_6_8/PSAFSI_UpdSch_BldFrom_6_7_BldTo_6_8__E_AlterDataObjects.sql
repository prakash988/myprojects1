/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_protocol_car_model_option_for_grid;


ALTER TABLE dpr_protocol_car_model_option
  ALTER COLUMN discount TYPE Numeric(5,2)
;


ALTER TABLE dpr_protocol_car_model_option_trn
  ALTER COLUMN discount TYPE Numeric(5,2)
;


ALTER TABLE dpr_protocol_request_car_model_option
  ALTER COLUMN current_discount TYPE Numeric(5,2)
;


ALTER TABLE dpr_protocol_request_car_model_option
  ALTER COLUMN discount TYPE Numeric(5,2)
;


ALTER TABLE dpr_protocol_request_car_model_option_trn
  ALTER COLUMN discount TYPE Numeric(5,2)
;



CREATE VIEW v_protocol_car_model_option_for_grid
 AS
select
  pcmo.protocol_car_model_option_id as protocol_car_model_option_id,
  pcmo.protocol_car_model_id as protocol_car_model_id,   
  cmo.car_model_option_id as car_model_option_id, 
  cmo.car_model_option_code as car_model_option_code, 
  cmo.car_model_option_name as car_model_option_name, 
  cmo.car_model_option_type as car_model_option_type,
  cmo.car_model_option_category_name as car_model_option_category_name,
  cmo.valid_since as valid_since,
  cmo.valid_until as valid_until,
  cmo.minimal_price as minimal_price,
  cmo.maximal_price as maximal_price,
  pcmo.discount as discount, 
  pcmo.discount_amount as discount_amount,
  pcmo.change_date as protocol_car_model_option_change_date    
  
from dpr_protocol_car_model_option pcmo
     join v_car_model_option_for_grid cmo on (cmo.car_model_option_id = pcmo.car_model_option_id)
;
