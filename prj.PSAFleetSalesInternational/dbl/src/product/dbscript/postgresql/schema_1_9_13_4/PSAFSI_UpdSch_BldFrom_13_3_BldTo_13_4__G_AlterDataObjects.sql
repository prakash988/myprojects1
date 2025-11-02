/*
  Alter database objects

  (c) 2024 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_protocol_mass_modification_car_model_for_grid;

CREATE VIEW v_protocol_mass_modification_car_model_for_grid AS
  select 
    pmmcm.protocol_mass_modification_car_model_id as protocol_mass_modification_car_model_id,
    pmmcm.protocol_mass_operation_id as protocol_mass_operation_id,
    pbccm.protocol_base_condition_car_model_id as protocol_base_condition_car_model_id, 
    cm.car_model_id as car_model_id,
    cm.car_model_code as car_model_code,
    cm.car_model_name as car_model_name,
    cmsi.sort_order as car_model_sort_order,
    pmmcm.car_model_update_rule as car_model_update_rule,
    pmmcm.discount_basis_type as discount_basis_type,
    pmmcm.discount as discount,
    pmmcm.change_date as change_date
    
  from dpr_protocol_mass_modification_car_model pmmcm
       join lca_car_model cm on (cm.car_model_id = pmmcm.car_model_id)
       join dpr_protocol_mass_operation pmo on (pmo.protocol_mass_operation_id = pmmcm.protocol_mass_operation_id)
       left outer join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = pmo.protocol_base_condition_id)
       left outer join dpr_protocol_base_condition_car_model pbccm on (pbccm.protocol_base_condition_id = pbc.protocol_base_condition_id and pbccm.car_model_id = cm.car_model_id and pbccm.protocol_id is null)
       left outer join lca_car_model_set_item cmsi on (cmsi.car_model_set_id = pbc.car_model_set_id and cmsi.car_model_id = cm.car_model_id)
       
       
;
