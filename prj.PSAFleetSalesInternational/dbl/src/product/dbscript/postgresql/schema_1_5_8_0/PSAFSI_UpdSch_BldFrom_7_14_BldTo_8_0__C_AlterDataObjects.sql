/*
  Alter database objects

  (c) 2022 Baader Computer, Simon Kohout

*/

DROP VIEW v_protocol_base_condition_car_model_for_grid;
CREATE VIEW v_protocol_base_condition_car_model_for_grid
 AS
select 
  pbccm.protocol_base_condition_car_model_id as protocol_base_condition_car_model_id,
  pbccm.protocol_base_condition_id as protocol_base_condition_id,
  cm.car_model_id as car_model_id,
  cm.car_model_code as car_model_code,
  cm.car_model_name as car_model_name,
  coalesce(pbccm.default_discount, pbccmb.dependent_value_from) as default_discount,
  coalesce(pbccm.default_dealer_rest_margin, pbccmb.dealer_rest_margin) as default_dealer_rest_margin,
  coalesce(pbccm.default_dealer_rest_margin_amount, pbccmb.dealer_rest_margin_amount) as default_dealer_rest_margin_amount,
  dcmv.car_model_version_id as default_car_model_version_id,
  ecmv.lcdv_code as default_lcdv_code,  
  ecmv.car_model_version_name as default_car_model_version_name, 
  pbccm.sort_order as sort_order,
  pbccm.change_date as change_date
  
from dpr_protocol_base_condition_car_model pbccm
     join lca_car_model cm on (cm.car_model_id = pbccm.car_model_id)
     left outer join dpr_protocol_base_condition_car_model_bonus pbccmb on (pbccmb.protocol_base_condition_car_model_id = pbccm.protocol_base_condition_car_model_id and pbccmb.is_default = true)
     left outer join lca_car_model_version dcmv on (dcmv.car_model_version_id = coalesce(pbccm.default_car_model_version_id, cm.default_car_model_version_id))
     left outer join eca_external_car_model_version ecmv on (ecmv.external_car_model_version_id = dcmv.external_car_model_version_id)
where pbccm.protocol_id is null;


CREATE VIEW v_protocol_base_condition_car_model_trn_for_grid
 AS
select 
    pbccmt.protocol_base_condition_car_model_trn_id as protocol_base_condition_car_model_trn_id,
    coalesce(pbccm.protocol_base_condition_id, pbccmt.protocol_base_condition_id) as protocol_base_condition_id,
    pbccm.protocol_base_condition_car_model_id as protocol_base_condition_car_model_id,
    pbccmt.transaction_id as transaction_id,
    cm.car_model_id as car_model_id,
    cm.car_model_code as car_model_code,
    cm.car_model_name as car_model_name,
    pbccmt.default_discount as default_discount,
    pbccmt.default_dealer_rest_margin as default_dealer_rest_margin,
    pbccmt.default_dealer_rest_margin_amount as default_dealer_rest_margin_amount,
    dcmv.car_model_version_id as default_car_model_version_id,
    ecmv.lcdv_code as default_lcdv_code,  
    ecmv.car_model_version_name as default_car_model_version_name,
    pbccmt.is_deleted as is_deleted,
    pbccmt.original_change_date as original_change_date

from    dpr_protocol_base_condition_car_model_trn pbccmt
        left join dpr_protocol_base_condition_car_model pbccm on (pbccm.protocol_base_condition_id = pbccmt.protocol_base_condition_id)
        left outer join lca_car_model cm on (cm.car_model_id = coalesce(pbccmt.car_model_id, pbccm.car_model_id))
        left outer join lca_car_model_version dcmv on (dcmv.car_model_version_id = coalesce(pbccmt.default_car_model_version_id, cm.default_car_model_version_id))
        left outer join eca_external_car_model_version ecmv on (ecmv.external_car_model_version_id = dcmv.external_car_model_version_id);