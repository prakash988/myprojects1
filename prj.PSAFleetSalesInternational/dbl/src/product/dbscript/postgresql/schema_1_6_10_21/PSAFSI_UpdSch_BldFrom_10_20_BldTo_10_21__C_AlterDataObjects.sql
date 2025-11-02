/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/


CREATE VIEW v_scoring_group_for_grid
 AS
select 
  sg.scoring_group_id as scoring_group_id,
  mm.market_id as market_id,
  mm.mandant_id as mandant_id,
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,        
  sg.scoring_group_code as scoring_group_code,
  sg.scoring_group_name as scoring_group_name,
  cms.car_model_set_id as car_model_set_id,
  cms.car_model_set_code as car_model_set_code,
  cms.car_model_set_name as car_model_set_name,
  sg.valid_since as valid_since,
  sg.valid_until as valid_until,
  sg.state as state,
  (select count(*) from dpr_scoring_group_protocol_type sgpt where sgpt.scoring_group_id = sg.scoring_group_id) as protocol_type_count,
  is_automatic_scoring_allowed as is_automatic_scoring_allowed,
  sg.default_protocol_validity_type as default_protocol_validity_type, 
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name, 
  sg.create_date as created_at,
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name, 
  sg.changed_at as changed_at

from dpr_scoring_group sg
     join lsy_market_mandant mm on (mm.market_mandant_id = sg.market_mandant_id)
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)
     join lca_car_model_set cms on (cms.car_model_set_id = sg.car_model_set_id)
     join dsy_user cru on (cru.user_id = sg.created_by)  
     join dsy_user chu on (chu.user_id = sg.changed_by)  

;
