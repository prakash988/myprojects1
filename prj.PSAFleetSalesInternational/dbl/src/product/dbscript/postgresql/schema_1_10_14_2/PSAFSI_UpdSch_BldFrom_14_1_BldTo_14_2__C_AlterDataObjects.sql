/*
  Alter database objects

  (c) 2024 Baader Computer, Roman Kunovsky

*/

CREATE VIEW v_protocol_mass_modif_car_model_discount_ref_for_grid AS
  select 
    df.protocol_mass_modification_car_model_discount_ref_id as protocol_mass_modification_car_model_discount_ref_id,
    df.protocol_mass_modification_car_model_id as protocol_mass_modification_car_model_id,
    df.protocol_base_condition_car_model_id as protocol_base_condition_car_model_id,
    cm.car_model_id as car_model_id,
    cm.car_model_code as car_model_code,
    cm.car_model_name as car_model_name,
    df.is_selected as is_selected,
    df.discount as discount,
    df.protocol_base_condition_sort_order as protocol_base_condition_sort_order,
    df.sort_order as sort_order
  
  from dpr_protocol_mass_modification_car_model_discount_ref df
       left outer join dpr_protocol_base_condition_car_model pbccm on (pbccm.protocol_base_condition_car_model_id = df.protocol_base_condition_car_model_id)
       join lca_car_model cm on (cm.car_model_id = coalesce(df.car_model_id, pbccm.car_model_id))
;

CREATE VIEW v_protocol_mass_modif_car_model_discount_ref_trn_for_grid AS
  select 
    dft.protocol_mass_modification_car_model_discount_ref_trn_id as protocol_mass_modification_car_model_discount_ref_trn_id,
    dft.transaction_id as transaction_id,
    dft.protocol_mass_modification_car_model_id as protocol_mass_modification_car_model_id,
    dft.protocol_base_condition_car_model_id as protocol_base_condition_car_model_id,
    cm.car_model_id as car_model_id,
    cm.car_model_code as car_model_code,
    cm.car_model_name as car_model_name,
    dft.is_selected as is_selected,
    dft.discount as discount,
    dft.protocol_base_condition_sort_order as protocol_base_condition_sort_order,
    dft.sort_order as sort_order,
    dft.original_change_date as original_change_date
  
  from dpr_protocol_mass_modification_car_model_discount_ref_trn dft
       left outer join dpr_protocol_base_condition_car_model pbccm on (pbccm.protocol_base_condition_car_model_id = dft.protocol_base_condition_car_model_id)
       join lca_car_model cm on (cm.car_model_id = coalesce(dft.car_model_id, pbccm.car_model_id))
;
