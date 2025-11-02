/*
  Alter database objects

  (c) 2024 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_protocol_modification_descriptor_car_model_for_grid;

CREATE VIEW v_protocol_modification_descriptor_car_model_for_grid AS
  select
    pmdcm.protocol_modification_descriptor_car_model_id as protocol_modification_descriptor_car_model_id,
    pmdcm.protocol_modification_descriptor_id as protocol_modification_descriptor_id,
    pmdcm.original_car_model_id as original_car_model_id,
    ocm.car_model_code as original_car_model_code,  
    ocm.car_model_name as original_car_model_name,  
    pmdcm.replacing_car_model_id as replacing_car_model_id,
    rcm.car_model_code as replacing_car_model_code,  
    rcm.car_model_name as replacing_car_model_name,  
    pmdcm.car_model_update_rule as car_model_update_rule
  from dpr_protocol_modification_descriptor_car_model pmdcm
       join lca_car_model ocm on (ocm.car_model_id = pmdcm.original_car_model_id)
       left outer join lca_car_model rcm on (rcm.car_model_id = pmdcm.replacing_car_model_id)
  
;
