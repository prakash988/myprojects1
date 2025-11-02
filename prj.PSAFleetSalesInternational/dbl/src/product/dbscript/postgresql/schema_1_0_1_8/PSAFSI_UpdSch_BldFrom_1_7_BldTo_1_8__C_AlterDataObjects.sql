/*
  Alter database objects

  (c) 2020 Baader Computer, Roman Kunovsky

*/


DROP VIEW v_user_for_grid;

CREATE VIEW v_user_for_grid
 AS
select 
  u.user_id as user_id,
  u.user_ident as user_ident,
  u.login_name as login_name,
  u.first_name as first_name,
  u.last_name as last_name,
  u.email as email,
  u.active as active,
  u.visible as visible,
  (select string_agg(urd.user_role_code || '.' || ma.market_code, ', ' order by urd.user_role_def_id, ma.market_id )
   from dsy_user_role ur
        join lsy_user_role_def urd on (urd.user_role_def_id = ur.user_role_def_id)
        join lsy_market ma on (ma.market_id = ur.market_id)
   where ur.user_id = u.user_id) as user_roles
  
from dsy_user u;



DROP VIEW v_protocol_base_condition_for_grid;


CREATE VIEW v_protocol_base_condition_for_grid
 AS
select 
  pbc.protocol_base_condition_id as protocol_base_condition_id,
  mm.market_id as market_id,
  mm.mandant_id as mandant_id,
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,
  pt.protocol_type_name as protocol_type_name,    
  pt.protocol_level as protocol_level,
  pt.protocol_sales_type as protocol_sales_type,
  cms.car_model_set_id as car_model_set_id,
  cms.car_model_set_code as car_model_set_code,
  cms.car_model_set_name as car_model_set_name,
  pbc.is_buyback as is_buyback,                 
  (select string_agg(pc.promo_code, ', ') from dpr_protocol_base_condition_promo_code pbcpc join dpr_promo_code pc on (pc.promo_code_id = pbcpc.promo_code_id) where pbcpc.protocol_base_condition_id = pbc.protocol_base_condition_id and pbcpc.is_default = true) as default_promo_codes, 
  (select string_agg(pc.promo_code, ', ') from dpr_protocol_base_condition_promo_code pbcpc join dpr_promo_code pc on (pc.promo_code_id = pbcpc.promo_code_id) where pbcpc.protocol_base_condition_id = pbc.protocol_base_condition_id and pbcpc.is_default = false) as available_promo_codes, 
  case when current_timestamp between pbc.valid_since and pbc.valid_until then true else false end as active,
  pbc.valid_since as valid_since,
  pbc.valid_until as valid_until,
  resolveDataLifecycleState(pbc.valid_since, pbc.valid_until) as state,
  (select count(*) from dpr_protocol_base_condition_car_model pbccm where pbccm.protocol_base_condition_id = pbc.protocol_base_condition_id and pbccm.contract_period_id is null) as car_model_count,
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name, 
  pbc.create_date as created_at,
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name, 
  pbc.changed_at as changed_at,
  pbc.document_id as document_id,
  d.name as document_name,
  (select count(distinct cp.contract_id) from dcu_contract_period cp where cp.protocol_base_condition_id = pbc.protocol_base_condition_id) as contract_count,
  0 as car_bonus_application_count

from dpr_protocol_base_condition pbc
     join dpr_protocol_type pt on (pt.protocol_type_id = pbc.protocol_type_id)
     join lsy_market_mandant mm on (mm.market_mandant_id = pt.market_mandant_id)
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)
     left outer join lca_car_model_set cms on (cms.car_model_set_id = pbc.car_model_set_id)
     left outer join dsy_user cru on (cru.user_id = pbc.created_by)  
     left outer join dsy_user chu on (chu.user_id = pbc.changed_by)  
     left outer join dre_document d on (d.document_id = pbc.document_id);
