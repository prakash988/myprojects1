/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

begin transaction;

update dpr_protocol_base_condition_car_model
set
   default_discount = (select pbccmb.dependent_value_from from dpr_protocol_base_condition_car_model_bonus pbccmb where pbccmb.is_default 
					  and pbccmb.protocol_base_condition_car_model_id = dpr_protocol_base_condition_car_model.protocol_base_condition_car_model_id),
   default_dealer_rest_margin = (select pbccmb.dealer_rest_margin from dpr_protocol_base_condition_car_model_bonus pbccmb where pbccmb.is_default 
					  and pbccmb.protocol_base_condition_car_model_id = dpr_protocol_base_condition_car_model.protocol_base_condition_car_model_id), 
   default_dealer_rest_margin_amount = (select pbccmb.dealer_rest_margin_amount from dpr_protocol_base_condition_car_model_bonus pbccmb where pbccmb.is_default 
					  and pbccmb.protocol_base_condition_car_model_id = dpr_protocol_base_condition_car_model.protocol_base_condition_car_model_id) 
where default_discount is null 
      and default_dealer_rest_margin is null 
	  and default_dealer_rest_margin_amount is null
	  and not exists (select 1 from dpr_protocol_base_condition_car_model_bonus pbccmb where pbccmb.is_default 
					  and pbccmb.protocol_base_condition_car_model_id = dpr_protocol_base_condition_car_model.protocol_base_condition_car_model_id);

commit;

DROP VIEW v_protocol_authorization_inconsistency_for_grid;
DROP VIEW v_protocol_request_car_model_for_grid;
DROP VIEW v_protocol_base_condition_car_model_for_grid;
DROP VIEW v_protocol_base_condition_for_grid;

ALTER TABLE dpr_protocol_base_condition_special_bonus DROP CONSTRAINT rel_dpr_protocol_base_condition_special_bonus_1;
ALTER TABLE dpr_protocol_base_condition_volume_bonus DROP CONSTRAINT rel_dpr_protocol_base_condition_volume_bonus_1;
ALTER TABLE dpr_protocol_base_condition_car_model_bonus DROP CONSTRAINT rel_dpr_protocol_base_condition_car_model_bonus_1;

DROP TRIGGER tu_dpr_protocol_base_condition_special_bonus ON dpr_protocol_base_condition_special_bonus;
DROP TRIGGER ti_dpr_protocol_base_condition_special_bonus ON dpr_protocol_base_condition_special_bonus;

DROP INDEX idx_dpr_protocol_base_condition_special_bonus_1;
ALTER TABLE dpr_protocol_base_condition_special_bonus DROP CONSTRAINT ak_dpr_protocol_base_condition_special_bonus_1;
ALTER TABLE dpr_protocol_base_condition_special_bonus DROP CONSTRAINT pk_dpr_protocol_base_condition_special_bonus;
DROP TABLE dpr_protocol_base_condition_special_bonus;

ALTER TABLE ONLY dpr_protocol_base_condition_volume_bonus DROP CONSTRAINT check_dpr_protocol_base_condition_volume_bonus_1;
DROP TRIGGER tu_dpr_protocol_base_condition_volume_bonus ON dpr_protocol_base_condition_volume_bonus;
DROP TRIGGER ti_dpr_protocol_base_condition_volume_bonus ON dpr_protocol_base_condition_volume_bonus;
DROP INDEX idx_dpr_protocol_base_condition_volume_bonus_1;
ALTER TABLE dpr_protocol_base_condition_volume_bonus DROP CONSTRAINT ak_dpr_protocol_base_condition_volume_bonus_2;
ALTER TABLE dpr_protocol_base_condition_volume_bonus DROP CONSTRAINT ak_dpr_protocol_base_condition_volume_bonus_1;
ALTER TABLE dpr_protocol_base_condition_volume_bonus DROP CONSTRAINT pk_dpr_protocol_base_condition_volume_bonus;
DROP TABLE dpr_protocol_base_condition_volume_bonus;

ALTER TABLE ONLY dpr_protocol_base_condition_car_model_bonus DROP CONSTRAINT check_dpr_protocol_base_condition_car_model_bonus_2;
ALTER TABLE ONLY dpr_protocol_base_condition_car_model_bonus DROP CONSTRAINT check_dpr_protocol_base_condition_car_model_bonus_1;
DROP TRIGGER tu_dpr_protocol_base_condition_car_model_bonus ON dpr_protocol_base_condition_car_model_bonus;
DROP TRIGGER ti_dpr_protocol_base_condition_car_model_bonus ON dpr_protocol_base_condition_car_model_bonus;
DROP INDEX idx_dpr_protocol_base_condition_car_model_bonus_1;
ALTER TABLE dpr_protocol_base_condition_car_model_bonus DROP CONSTRAINT ak_dpr_protocol_base_condition_car_model_bonus_2;
ALTER TABLE dpr_protocol_base_condition_car_model_bonus DROP CONSTRAINT ak_dpr_protocol_base_condition_car_model_bonus_1;
ALTER TABLE dpr_protocol_base_condition_car_model_bonus DROP CONSTRAINT pk_dpr_protocol_base_condition_car_model_bonus;
DROP TABLE dpr_protocol_base_condition_car_model_bonus;

DROP SEQUENCE s_dpr_protocol_base_condition_special_bonus;
DROP SEQUENCE s_dpr_protocol_base_condition_volume_bonus;
DROP SEQUENCE s_dpr_protocol_base_condition_car_model_bonus;


ALTER TABLE dpr_protocol_base_condition ADD state Character(1) 
        CONSTRAINT protocol_base_condition_state_check CHECK (state in ('P', 'R', 'A', 'E'));

begin transaction;

update dpr_protocol_base_condition
set state = case when is_prepared then 
                   case
				     when valid_since > current_timestamp then 'R' 
				     when valid_until < current_timestamp then 'E' 
					 else 'A'
				   end
                 else 'P'
            end;

commit;

ALTER TABLE dpr_protocol_base_condition ALTER COLUMN state SET NOT NULL; 


CREATE VIEW v_protocol_base_condition_for_grid
 AS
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
     left outer join dsy_user cru on (cru.user_id = pbc.created_by)  
     left outer join dsy_user chu on (chu.user_id = pbc.changed_by)  
     left outer join dre_document d on (d.document_id = pbc.document_id)
;


CREATE VIEW v_protocol_base_condition_car_model_for_grid
 AS
select 
  pbccm.protocol_base_condition_car_model_id as protocol_base_condition_car_model_id,
  pbccm.protocol_base_condition_id as protocol_base_condition_id,
  cm.car_model_id as car_model_id,
  cm.car_model_code as car_model_code,
  cm.car_model_name as car_model_name,
  pbccm.default_discount as default_discount,
  pbccm.default_dealer_rest_margin as default_dealer_rest_margin,
  pbccm.default_dealer_rest_margin_amount as default_dealer_rest_margin_amount,
  dcmv.car_model_version_id as default_car_model_version_id,
  ecmv.car_model_version_code as default_car_model_version_code,  
  ecmv.car_model_version_name as default_car_model_version_name, 
  pbccm.sort_order as sort_order,
  pbccm.change_date as change_date
  
from dpr_protocol_base_condition_car_model pbccm
     join lca_car_model cm on (cm.car_model_id = pbccm.car_model_id)
     left outer join lca_car_model_version dcmv on (dcmv.car_model_version_id = coalesce(pbccm.default_car_model_version_id, cm.default_car_model_version_id))
     left outer join eca_external_car_model_version ecmv on (ecmv.external_car_model_version_id = dcmv.external_car_model_version_id)
where pbccm.protocol_id is null    
;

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
  prcm.current_discount_type as current_discount_type,    
  prcm.current_dealer_rest_margin as current_dealer_rest_margin,
  prcm.current_dealer_rest_margin_amount as current_dealer_rest_margin_amount,
  case when prcm.state = 'N' then null else pcm.valid_since end as original_valid_since,
  case when prcm.state = 'N' then null else pcm.valid_until end as original_valid_until,
  prcm.valid_since as valid_since,  
  prcm.valid_until as valid_until,  
  prcm.transform_type as transform_type,  
  prcm.is_car_model_option_data_changed as is_car_model_option_data_changed, 
  prcm.is_car_model_version_data_changed as is_car_model_version_data_changed, 
  prcm.original_requested_car_count as original_requested_car_count,  
  prcm.original_requested_discount as original_requested_discount,
  prcm.requested_car_count as requested_car_count, 
  prcm.requested_discount_type as requested_discount_type, 
  prcm.requested_discount as requested_discount,
  pscm.discount_amount as requested_discount_amount, 
  npbccm.default_discount as default_discount,    
  prcm.requested_dealer_rest_margin as requested_dealer_rest_margin,
  prcm.requested_dealer_rest_margin_amount as requested_dealer_rest_margin_amount,   
  pscm.estimated_rbcv_per_car_percentage as estimated_rbcv_per_car_percentage,  
  pscm.estimated_rbcv_per_car_amount as estimated_rbcv_per_car_amount,
  psc.currency_symbol as profitability_study_currency_symbol,    
  (select count(*) from lca_car_model_version cmv where cmv.car_model_id = cm.car_model_id) as car_model_version_count,
  (select count(*) from dpr_protocol_request_car_model_version prcmv where prcmv.protocol_request_car_model_id = prcm.protocol_request_car_model_id and prcmv.is_selected = true) as protocol_request_car_model_version_count,
  (select count(*) from lca_car_model_option cmo where cmo.car_model_id = cm.car_model_id) as car_model_option_count,
  (select count(*) from dpr_protocol_request_car_model_option prcmo where prcmo.protocol_request_car_model_id = prcm.protocol_request_car_model_id and prcmo.is_deleted = false) as protocol_request_car_model_option_count,
  prcm.comment as comment,    
  prcm.is_fleet_sales_inconsistency as is_fleet_sales_inconsistency, 
  prcm.is_profleets_inconsistency as is_profleets_inconsistency, 
  prcm.state as state,
  prcm.change_date  

from dpr_protocol_request_car_model prcm
     join dpr_protocol_request pr on (pr.protocol_request_id = prcm.protocol_request_id)
     left outer join dpr_protocol_car_model pcm on (pcm.protocol_car_model_id = prcm.protocol_car_model_id)
     left outer join dpr_protocol_base_condition_car_model pbccm on (pbccm.protocol_base_condition_car_model_id = coalesce(prcm.protocol_base_condition_car_model_id, pcm.protocol_base_condition_car_model_id))
     left outer join lca_car_model cm on (cm.car_model_id = coalesce(prcm.car_model_id, pbccm.car_model_id))        
     left outer join dpr_protocol_base_condition_car_model npbccm on (npbccm.protocol_base_condition_id = pr.protocol_base_condition_id and npbccm.car_model_id = cm.car_model_id and (npbccm.protocol_id is null or npbccm.protocol_id = pr.protocol_id))
     left outer join dpr_profitability_study_car_model pscm on (pscm.profitability_study_car_model_id = prcm.profitability_study_car_model_id)
     left outer join dpr_profitability_study ps on (ps.profitability_study_id = pscm.profitability_study_id)
     left outer join lsy_currency psc on (psc.currency_id = ps.currency_id)  
   
;

CREATE VIEW v_protocol_authorization_inconsistency_for_grid
 AS
select 
  par.protocol_authorization_restriction_id || '_' || pbccm.protocol_base_condition_car_model_id as protocol_authorization_inconsistency_ident,       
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
  pbccm.default_discount as discount_by_protocol_base_condition,
  pbc.protocol_base_condition_name as protocol_base_condition_name,
  par.protocol_authorization_restriction_id as protocol_authorization_restriction_id,       
  par.restriction_value as discount_by_protocol_authorization
  
from dpr_protocol_authorization pa
     join lsy_market_mandant mm on (mm.market_mandant_id = pa.market_mandant_id)
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)  
     join dpr_protocol_authorization_car_model pacm on (pacm.protocol_authorization_id = pa.protocol_authorization_id)
     join lca_car_model cm on (cm.car_model_id = pacm.car_model_id)
     join dpr_protocol_authorization_restriction par on (par.protocol_authorization_car_model_id = pacm.protocol_authorization_car_model_id)
     join dpr_promo_code pc on (pc.promo_code_id = par.promo_code_id)
     join dpr_protocol_base_condition_promo_code pbcpc on (pbcpc.promo_code_id = pc.promo_code_id)
     join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = pbcpc.protocol_base_condition_id)
     join dpr_protocol_base_condition_car_model pbccm on (pbccm.protocol_base_condition_id = pbc.protocol_base_condition_id and pbccm.car_model_id = pacm.car_model_id)
where pa.protocol_authorization_type = 'D' and par.restriction_value < pbccm.default_discount     
;

