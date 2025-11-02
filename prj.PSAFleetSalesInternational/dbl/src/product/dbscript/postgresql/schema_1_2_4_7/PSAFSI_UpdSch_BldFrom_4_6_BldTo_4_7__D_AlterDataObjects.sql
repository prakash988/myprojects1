/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/

ALTER TABLE lsy_market ADD is_login_enabled Boolean;

begin transaction;

update lsy_market 
set is_login_enabled = true; 

commit;

ALTER TABLE lsy_market ALTER COLUMN is_login_enabled SET NOT NULL;




CREATE VIEW v_protocol_authorization_inconsistency_for_grid
 AS
select 
  pad.protocol_authorization_discount_id || '_' || pbccmb.protocol_base_condition_car_model_bonus_id as protocol_authorization_inconsistency_ident,       
  mm.market_id as market_id, 
  mm.mandant_id as mandant_id,  
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,
  pa.protocol_authorization_id as protocol_authorization_id,
  pa.protocol_authorization_level as protocol_authorization_level, 
  cm.car_model_id as car_model_id, 
  cm.car_model_code as car_model_code,
  cm.car_model_name as car_model_name,
  pc.promo_code as promo_code,
  pbccmb.dependent_value_from as discount_by_protocol_base_condition,
  pbc.protocol_base_condition_name as protocol_base_condition_name,
  pad.protocol_authorization_discount_id as protocol_authorization_discount_id,       
  pad.discount as discount_by_protocol_authorization
  
from dpr_protocol_authorization pa
     join lsy_market_mandant mm on (mm.market_mandant_id = pa.market_mandant_id)
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)  
     join dpr_protocol_authorization_car_model pacm on (pacm.protocol_authorization_id = pa.protocol_authorization_id)
     join lca_car_model cm on (cm.car_model_id = pacm.car_model_id)
     join dpr_protocol_authorization_discount pad on (pad.protocol_authorization_car_model_id = pacm.protocol_authorization_car_model_id)
     join dpr_promo_code pc on (pc.promo_code_id = pad.promo_code_id)
     join dpr_protocol_base_condition_promo_code pbcpc on (pbcpc.promo_code_id = pc.promo_code_id)
     join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = pbcpc.protocol_base_condition_id)
     join dpr_protocol_base_condition_car_model pbccm on (pbccm.protocol_base_condition_id = pbc.protocol_base_condition_id and pbccm.car_model_id = pacm.car_model_id)
     join dpr_protocol_base_condition_car_model_bonus pbccmb on (pbccmb.protocol_base_condition_car_model_id = pbccm.protocol_base_condition_car_model_id and pbccmb.is_default)
where pad.discount < pbccmb.dependent_value_from
;
