/*
  Alter database objects

  (c) 2024 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_news_for_grid;
DROP VIEW v_protocol_base_condition_for_grid;


ALTER TABLE dre_document ALTER COLUMN name TYPE Character varying(300);

CREATE VIEW v_protocol_base_condition_for_grid AS
  select 
    pbc.protocol_base_condition_id as protocol_base_condition_id,
    mm.market_id as market_id,
    mm.mandant_id as mandant_id,
    mm.market_mandant_id as market_mandant_id,
    mk.market_name as market_name,
    md.mandant_code as mandant_code,        
    pbc.origin_type as origin_type,
    pbc.protocol_base_condition_code as protocol_base_condition_code,
    pbc.protocol_base_condition_name as protocol_base_condition_name,
    pt.protocol_type_name as protocol_type_name,    
    pt.protocol_level as protocol_level,
    pt.protocol_sales_type as protocol_sales_type,     
    resolveProtocolBehaviorType(pt.car_model_set_type) as protocol_behavior_type, 
    cms.car_model_set_id as car_model_set_id,
    cms.car_model_set_code as car_model_set_code,
    cms.car_model_set_name as car_model_set_name,
    (select string_agg(pc.promo_code, ', ') from dpr_protocol_base_condition_promo_code pbcpc join dpr_promo_code pc on (pc.promo_code_id = pbcpc.promo_code_id) where pbcpc.protocol_base_condition_id = pbc.protocol_base_condition_id and pbcpc.is_default = true) as default_promo_codes, 
    (select string_agg(pc.promo_code, ', ') from dpr_protocol_base_condition_promo_code pbcpc join dpr_promo_code pc on (pc.promo_code_id = pbcpc.promo_code_id) where pbcpc.protocol_base_condition_id = pbc.protocol_base_condition_id and pbcpc.is_default = false) as available_promo_codes, 
    pbc.valid_since as valid_since,
    pbc.valid_until as valid_until,
    pbc.state as state,
    (select count(*) from dpr_protocol_base_condition_car_model pbccm where pbccm.protocol_base_condition_id = pbc.protocol_base_condition_id and pbccm.protocol_id is null) as car_model_count,
    sg.scoring_group_id as scoring_group_id,
    sg.scoring_group_name as scoring_group_name,
    sgpt.scoring_level as scoring_level,
    resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name, 
    pbc.create_date as created_at,
    resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name, 
    pbc.changed_at as changed_at,
    pbc.document_id as document_id,
    d.name as document_name
  
  from dpr_protocol_base_condition pbc
       join dpr_protocol_type pt on (pt.protocol_type_id = pbc.protocol_type_id)
       join lsy_market_mandant mm on (mm.market_mandant_id = pt.market_mandant_id)
       join lsy_market mk on (mk.market_id = mm.market_id)
       join lsy_mandant md on (md.mandant_id = mm.mandant_id)
       left outer join lca_car_model_set cms on (cms.car_model_set_id = pbc.car_model_set_id)
       left outer join dpr_scoring_group_protocol_base_condition sgpbc on (sgpbc.protocol_base_condition_id = pbc.protocol_base_condition_id)
       left outer join dpr_scoring_group_protocol_type sgpt on (sgpt.scoring_group_protocol_type_id = sgpbc.scoring_group_protocol_type_id)
       left outer join dpr_scoring_group sg on (sg.scoring_group_id = sgpt.scoring_group_id)
       left outer join dsy_user cru on (cru.user_id = pbc.created_by)  
       left outer join dsy_user chu on (chu.user_id = pbc.changed_by)  
       left outer join dre_document d on (d.document_id = pbc.document_id)
 
;

CREATE VIEW v_news_for_grid AS
  select
    n.news_id as news_id,
    n.mandant_id as mandant_id,
    n.title as title,
    n.description as description,
    n.active as active,
    n.valid_since as valid_since,
    n.valid_until as valid_until,      
    n.create_user_id as created_by_user_id,
    n.change_user_id as changed_by_user_id,
    case when d.document_id is null then false else true end as is_document_attached,
    d.name as document_name
    
  from dsy_news n
       left outer join dsy_news_document nd on (nd.news_id = n.news_id)
       left outer join dre_document d on (d.document_id = nd.document_id)
;

