/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/


DROP VIEW v_bonus_payment_for_grid;
DROP VIEW v_protocol_authorization_car_model_for_grid;
DROP VIEW v_protocol_authorization_inconsistency_for_grid;
DROP VIEW v_sales_analysis_for_grid;
DROP VIEW v_protocol_request_car_model_for_grid;
DROP VIEW v_protocol_car_model_for_grid;
DROP VIEW v_protocol_history_for_grid;
DROP VIEW v_car_model_for_grid;
DROP VIEW v_protocol_request_car_model_version_for_grid;
DROP VIEW v_protocol_car_model_version_for_grid;
DROP VIEW v_protocol_base_condition_car_model_trn_for_grid;
DROP VIEW v_protocol_base_condition_car_model_for_grid;
DROP VIEW v_protocol_base_condition_car_model_version_for_grid;
DROP VIEW v_car_model_version_for_grid;


ALTER TABLE lca_car_model
  ALTER COLUMN car_model_name TYPE Character varying(255)
;


ALTER TABLE lca_car_model_trn
  ALTER COLUMN car_model_name TYPE Character varying(255)
;


ALTER TABLE eca_external_car_model_version
  ALTER COLUMN car_model_version_name TYPE Character varying(255)
;



CREATE VIEW v_car_model_version_for_grid
 AS
select
  cmv.car_model_version_id as car_model_version_id,
  cmv.car_model_id as car_model_id,
  cmv.car_model_trn_id as car_model_trn_id,  
  ecmv.external_car_model_version_id as external_car_model_version_id,   
  ecmv.lcdv_code as lcdv_code,
  ecmv.car_model_version_name as car_model_version_name,
  ecmv.state as state,  
  ecmv.is_significant as is_significant,
  case when coalesce(cm.default_car_model_version_id, cmt.default_car_model_version_id) = cmv.car_model_version_id then true else false end as is_default_version,
  ecmv.car_line_code as car_line_code,
  ecmv.car_body_code as car_body_code,
  ecmv.car_design_code as car_design_code,
  ecmv.car_engine_code as car_engine_code,
  ecmv.car_gear_box_code as car_gear_box_code,
  ecmv.car_country_code as car_country_code,
  ecmv.car_customer_segment_code as car_customer_segment_code,
  ecmv.car_model_year_code as car_model_year_code,
  ecmv.car_model_year_version_code as car_model_year_version_code,
  ecmv.car_utilization_code as car_utilization_code,
  ecmv.car_fuel_code as car_fuel_code,
  ecmv.car_tax_code as car_tax_code, 
  cmv.sort_order as sort_order,
  cmv.is_deleted as is_deleted
  
from lca_car_model_version cmv
     join eca_external_car_model_version ecmv on (ecmv.external_car_model_version_id = cmv.external_car_model_version_id)
     left outer join lca_car_model cm on (cm.car_model_id = cmv.car_model_id)
     left outer join lca_car_model_trn cmt on (cmt.car_model_trn_id = cmv.car_model_trn_id)     
;


CREATE VIEW v_protocol_base_condition_car_model_version_for_grid
 AS
select
  cmv.car_model_version_id as car_model_version_id,
  pbccm.protocol_base_condition_car_model_id as protocol_base_condition_car_model_id, 
  cmv.car_model_id as car_model_id,
  cmv.external_car_model_version_id as external_car_model_version_id,   
  cmv.lcdv_code as lcdv_code,
  cmv.car_model_version_name as car_model_version_name,
  cmv.state as state,  
  cmv.is_significant as is_significant,
  case when pbccm.default_car_model_version_id is null then cmv.is_default_version 
       when pbccm.default_car_model_version_id = cmv.car_model_version_id then true 
       else false 
  end as is_default_version,
  cmv.car_line_code as car_line_code,
  cmv.car_body_code as car_body_code,
  cmv.car_design_code as car_design_code,
  cmv.car_engine_code as car_engine_code,
  cmv.car_gear_box_code as car_gear_box_code,
  cmv.car_country_code as car_country_code,
  cmv.car_customer_segment_code as car_customer_segment_code,
  cmv.car_model_year_code as car_model_year_code,
  cmv.car_model_year_version_code as car_model_year_version_code,
  cmv.car_utilization_code as car_utilization_code,
  cmv.car_fuel_code as car_fuel_code,
  cmv.car_tax_code as car_tax_code,
  cmv.sort_order as sort_order,
  cmv.is_deleted as is_deleted
  
from dpr_protocol_base_condition_car_model pbccm
     join v_car_model_version_for_grid cmv on (cmv.car_model_id = pbccm.car_model_id)
     
;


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
where pbccm.protocol_id is null    

;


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
        left join dpr_protocol_base_condition_car_model pbccm on (pbccm.protocol_base_condition_car_model_id = pbccmt.protocol_base_condition_car_model_id)
        left outer join lca_car_model cm on (cm.car_model_id = coalesce(pbccmt.car_model_id, pbccm.car_model_id))
        left outer join lca_car_model_version dcmv on (dcmv.car_model_version_id = coalesce(pbccmt.default_car_model_version_id, cm.default_car_model_version_id))
        left outer join eca_external_car_model_version ecmv on (ecmv.external_car_model_version_id = dcmv.external_car_model_version_id)
;


CREATE VIEW v_protocol_car_model_version_for_grid
 AS
select
  pcmv.protocol_car_model_version_id as protocol_car_model_version_id,
  pcmv.protocol_car_model_id as protocol_car_model_id,   
  cmv.car_model_version_id as car_model_version_id,
  cmv.lcdv_code as lcdv_code,
  cmv.car_model_version_name as car_model_version_name,
  cmv.state as state,  
  cmv.is_significant as is_significant,  
  cmv.car_line_code as car_line_code,
  cmv.car_body_code as car_body_code,
  cmv.car_design_code as car_design_code,
  cmv.car_engine_code as car_engine_code,
  cmv.car_gear_box_code as car_gear_box_code,
  cmv.car_country_code as car_country_code,
  cmv.car_customer_segment_code as car_customer_segment_code,
  cmv.car_model_year_code as car_model_year_code,
  cmv.car_model_year_version_code as car_model_year_version_code,
  cmv.car_utilization_code as car_utilization_code,
  cmv.car_fuel_code as car_fuel_code,
  cmv.car_tax_code as car_tax_code,
  cmv.sort_order as sort_order,  
  cmv.is_deleted as is_deleted,
  pcmv.is_selected as is_selected,
  pcmv.car_count as car_count,
  case when pscmv.profitability_study_car_model_version_id is null then null 
       else (select count(*) from dpr_profitability_study_car_model_version_option pscmvo where pscmvo.profitability_study_car_model_version_id = pscmv.profitability_study_car_model_version_id) 
  end as profitability_study_option_count,
  case when pscmv.profitability_study_car_model_version_id is null then null 
       else (select string_agg(ecmo.car_model_option_code, ', ' order by ecmo.car_model_option_code) 
			 from dpr_profitability_study_car_model_version_option pscmvo
			      join eca_external_car_model_option ecmo on (ecmo.external_car_model_option_id = pscmvo.external_car_model_option_id)
			 where pscmvo.profitability_study_car_model_version_id = pscmv.external_car_model_version_id) 
  end as profitability_study_option_codes,
  pcmv.change_date as protocol_car_model_version_change_date    
  
from dpr_protocol_car_model_version pcmv
     join dpr_protocol_car_model pcm on (pcm.protocol_car_model_id = pcmv.protocol_car_model_id)
     join v_car_model_version_for_grid cmv on (cmv.car_model_version_id = pcmv.car_model_version_id)
     left outer join dpr_profitability_study_car_model_version pscmv on (pscmv.profitability_study_car_model_id = pcm.profitability_study_car_model_id and pscmv.external_car_model_version_id = cmv.external_car_model_version_id)
     
;



CREATE VIEW v_protocol_request_car_model_version_for_grid
 AS
select
  prcmv.protocol_request_car_model_version_id as protocol_request_car_model_version_id,
  prcmv.protocol_request_car_model_id as protocol_request_car_model_id,   
  cmv.car_model_version_id as car_model_version_id,
  cmv.lcdv_code as lcdv_code,
  cmv.car_model_version_name as car_model_version_name,
  cmv.state as state,  
  cmv.is_significant as is_significant,
  cmv.car_line_code as car_line_code,
  cmv.car_body_code as car_body_code,
  cmv.car_design_code as car_design_code,
  cmv.car_engine_code as car_engine_code,
  cmv.car_gear_box_code as car_gear_box_code,
  cmv.car_country_code as car_country_code,
  cmv.car_customer_segment_code as car_customer_segment_code,
  cmv.car_model_year_code as car_model_year_code,
  cmv.car_model_year_version_code as car_model_year_version_code,
  cmv.car_utilization_code as car_utilization_code,
  cmv.car_fuel_code as car_fuel_code,
  cmv.car_tax_code as car_tax_code,
  cmv.sort_order as sort_order,     
  cmv.is_deleted as is_deleted,
  prcmv.is_selected as is_selected,
  prcmv.car_count as car_count,
  case when pscmv.profitability_study_car_model_version_id is null then null 
       else (select count(*) from dpr_profitability_study_car_model_version_option pscmvo where pscmvo.profitability_study_car_model_version_id = pscmv.profitability_study_car_model_version_id) 
  end as profitability_study_option_count,
  case when pscmv.profitability_study_car_model_version_id is null then null 
       else (select string_agg(ecmo.car_model_option_code, ', ' order by ecmo.car_model_option_code) 
             from dpr_profitability_study_car_model_version_option pscmvo
                  join eca_external_car_model_option ecmo on (ecmo.external_car_model_option_id = pscmvo.external_car_model_option_id)
             where pscmvo.profitability_study_car_model_version_id = pscmv.profitability_study_car_model_version_id) 
  end as profitability_study_option_codes,
  prcmv.change_date as protocol_request_car_model_version_change_date    
  
from dpr_protocol_request_car_model_version prcmv
     join dpr_protocol_request_car_model prcm on (prcm.protocol_request_car_model_id = prcmv.protocol_request_car_model_id)
     join v_car_model_version_for_grid cmv on (cmv.car_model_version_id = prcmv.car_model_version_id)
     left outer join dpr_profitability_study_car_model_version pscmv on (pscmv.profitability_study_car_model_id = prcm.profitability_study_car_model_id and pscmv.external_car_model_version_id = cmv.external_car_model_version_id)
     
;



CREATE VIEW v_car_model_for_grid
 AS
select
  cm.car_model_id as car_model_id,
  mm.market_id as market_id,
  mm.mandant_id as mandant_id,
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,   
  cm.origin_type as origin_type,
  cm.year as year,
  cm.car_model_code as car_model_code,
  cm.car_model_name as car_model_name,
  cm.car_model_description as car_model_description,
  cm.car_model_type as car_model_type,
  cm.active as active,   
  case when exists (select 1 from lca_car_model_set_item cmsi where cmsi.car_model_id = cm.car_model_id) then true else false end as is_used,
  case when cmc.car_model_id is not null then cmc.car_line_code else resolveCarModelAttributeValues(cm.car_model_id, 'L') end as car_line_code,
  (select ecl.car_line_name from eca_external_car_line ecl where ecl.market_mandant_id = cm.market_mandant_id and ecl.car_line_code = coalesce(cmc.car_line_code, resolveCarModelAttributeValues(cm.car_model_id, 'L'))) as car_line_name,
  case when cmc.car_model_id is not null then cmc.body_condition else resolveCarModelAttributeValues(cm.car_model_id, 'B') end as body_condition,
  case when cmc.car_model_id is not null then cmc.is_body_condition_included else resolveIsCarModelAttributeIncluded(cm.car_model_id, 'B') end as is_body_condition_included,
  case when cmc.car_model_id is not null then cmc.design_condition else resolveCarModelAttributeValues(cm.car_model_id, 'D') end as design_condition,
  case when cmc.car_model_id is not null then cmc.is_design_condition_included else resolveIsCarModelAttributeIncluded(cm.car_model_id, 'D') end as is_design_condition_included,
  case when cmc.car_model_id is not null then cmc.engine_condition else resolveCarModelAttributeValues(cm.car_model_id, 'E') end as engine_condition,
  case when cmc.car_model_id is not null then cmc.is_engine_condition_included else resolveIsCarModelAttributeIncluded(cm.car_model_id, 'E') end as is_engine_condition_included,
  case when cmc.car_model_id is not null then cmc.gear_box_condition else resolveCarModelAttributeValues(cm.car_model_id, 'G') end as gear_box_condition,
  case when cmc.car_model_id is not null then cmc.is_gear_box_condition_included else resolveIsCarModelAttributeIncluded(cm.car_model_id, 'G') end as is_gear_box_condition_included,
  case when cmc.car_model_id is not null then cmc.country_condition else resolveCarModelAttributeValues(cm.car_model_id, 'O') end as country_condition,
  case when cmc.car_model_id is not null then cmc.is_country_condition_included else resolveIsCarModelAttributeIncluded(cm.car_model_id, 'O') end as is_country_condition_included,
  case when cmc.car_model_id is not null then cmc.customer_segment_condition else resolveCarModelAttributeValues(cm.car_model_id, 'C') end as customer_segment_condition,
  case when cmc.car_model_id is not null then cmc.is_customer_segment_condition_included else resolveIsCarModelAttributeIncluded(cm.car_model_id, 'C') end as is_customer_segment_condition_included,
  case when cmc.car_model_id is not null then cmc.model_year_condition else resolveCarModelAttributeValues(cm.car_model_id, 'M') end as model_year_condition,
  case when cmc.car_model_id is not null then cmc.is_model_year_condition_included else resolveIsCarModelAttributeIncluded(cm.car_model_id, 'M') end as is_model_year_condition_included,
  case when cmc.car_model_id is not null then cmc.fuel_type_condition else resolveCarModelAttributeValues(cm.car_model_id, 'F') end as fuel_type_condition,
  case when cmc.car_model_id is not null then cmc.is_fuel_type_condition_included else resolveIsCarModelAttributeIncluded(cm.car_model_id, 'F') end as is_fuel_type_condition_included,
  case when cmc.car_model_id is not null then cmc.utilization_type_condition else resolveCarModelAttributeValues(cm.car_model_id, 'U') end as utilization_type_condition,
  case when cmc.car_model_id is not null then cmc.is_utilization_type_condition_included else resolveIsCarModelAttributeIncluded(cm.car_model_id, 'U') end as is_utilization_type_condition_included, 
  cm.is_specific_car_model as is_specific_car_model,
  cm.lcdv_code as lcdv_code,   
  cm.state as state,
  cm.is_significant as is_significant,
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  cm.created_at as created_at,
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  cm.changed_at as changed_at

from lca_car_model cm
     join lsy_market_mandant mm on (mm.market_mandant_id = cm.market_mandant_id)
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)    
     left outer join lca_calculated_car_model_attribute_conditions cmc on (cmc.car_model_id = cm.car_model_id)
     left outer join dsy_user cru on (cru.user_id = cm.created_by)
     left outer join dsy_user chu on (chu.user_id = cm.changed_by)     
where cm.car_model_type in ('I', 'M')     
;



CREATE VIEW v_protocol_history_for_grid
 AS
select 
  'P' || ph.protocol_history_id as protocol_history_ident,
  ph.protocol_id as protocol_id,
  'P' as protocol_change_type,
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  ph.changed_at as changed_at,
  resolveDisplayName(pou.first_name, pou.last_name) as protocol_owner_user_name,
  ph.valid_since as protocol_valid_since,
  ph.valid_until as protocol_valid_until,
  (select string_agg(pc.promo_code, ', ' order by pc.promo_code)
   from dpr_protocol_promo_code_history ppch       
        join dpr_promo_code pc on (pc.promo_code_id = ppch.promo_code_id) 
   where ppch.protocol_history_id = ph.protocol_history_id) as promo_codes,
   ph.protocol_state as protocol_state,
   ph.financing_type as financing_type,
   ph.is_sent_to_customer as is_sent_to_customer,
   ph.is_signed as is_signed,  
   ph.comment as comment,

   pr.protocol_request_id as protocol_request_id,
   pr.protocol_request_code as protocol_request_code,
   null as car_model_code, 
   null as car_model_name,
   null::timestamp as protocol_car_model_valid_since,
   null::timestamp as protocol_car_model_valid_until,
   null as transform_type,
   null::integer as car_count,
   null::numeric as discount,    
   null::numeric as dealer_rest_margin,
   null::numeric as dealer_rest_margin_amount,
   
   ph.dealer_access_type as dealer_access_type,
   null::integer as dealer_id,
   null as dealer_number,
   null as dealer_name,
   null::timestamp as protocol_dealer_valid_since,
   null::timestamp as protocol_dealer_valid_until,
   
   null::integer as customer_id,
   null as customer_national_ident,
   null as customer_legal_name,
   null::timestamp as protocol_leaser_valid_since,
   null::timestamp as protocol_leaser_valid_until,
   
   null as benefit_name,
   null as benefit_description,
   
   false as is_deleted   
  
from dpr_protocol_history ph
     join dsy_user chu on (chu.user_id = ph.changed_by)
     left outer join dsy_user pou on (pou.user_id = coalesce(ph.protocol_owner_user_id, resolveProtocolOwnerUserId(ph.kam_district_id, ph.sales_area_id)))
     left outer join dpr_protocol_request pr on (pr.protocol_request_id = ph.protocol_request_id)

union all

select 
  'C' || pcmh.protocol_car_model_history_id as protocol_history_ident,
  ph.protocol_id as protocol_id,
  'C' as protocol_change_type,
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  pcmh.changed_at as changed_at,
  resolveDisplayName(pou.first_name, pou.last_name) as protocol_owner_user_name,
  ph.valid_since as protocol_valid_since,
  ph.valid_until as protocol_valid_until,
  (select string_agg(pc.promo_code, ', ' order by pc.promo_code)
   from dpr_protocol_promo_code_history ppch       
        join dpr_promo_code pc on (pc.promo_code_id = ppch.promo_code_id) 
   where ppch.protocol_history_id = ph.protocol_history_id) as promo_codes,
   ph.protocol_state as protocol_state,
   ph.financing_type as financing_type,
   ph.is_sent_to_customer as is_sent_to_customer,
   ph.is_signed as is_signed,          
   ph.comment as comment,
   
   pr.protocol_request_id as protocol_request_id,
   pr.protocol_request_code as protocol_request_code,
   cm.car_model_code as car_model_code, 
   cm.car_model_name as car_model_name,
   pcmh.valid_since as protocol_car_model_valid_since,
   pcmh.valid_until as protocol_car_model_valid_until,
   prcm.transform_type as transform_type,
   pcmh.car_count as car_count,
   pcmh.discount as discount,    
   pcmh.dealer_rest_margin as dealer_rest_margin,
   pcmh.dealer_rest_margin_amount as dealer_rest_margin_amount,
   
   ph.dealer_access_type as dealer_access_type,
   null::integer as dealer_id,
   null as dealer_number,
   null as dealer_name,
   null::timestamp as protocol_dealer_valid_since,
   null::timestamp as protocol_dealer_valid_until,
   
   null::integer as customer_id,
   null as customer_national_ident,
   null as customer_legal_name,
   null::timestamp as protocol_leaser_valid_since,
   null::timestamp as protocol_leaser_valid_until,

   null as benefit_name,
   null as benefit_description,

   pcmh.is_deleted as is_deleted   
  
from dpr_protocol_car_model_history pcmh
     join dpr_protocol_history ph on (ph.protocol_history_id = pcmh.protocol_history_id)
     join dsy_user chu on (chu.user_id = pcmh.changed_by)
     left outer join dsy_user pou on (pou.user_id = coalesce(ph.protocol_owner_user_id, resolveProtocolOwnerUserId(ph.kam_district_id, ph.sales_area_id)))
     left outer join dpr_protocol_request_car_model prcm on (prcm.protocol_request_car_model_id = pcmh.protocol_request_car_model_id)
     left outer join dpr_protocol_request pr on (pr.protocol_request_id = coalesce(prcm.protocol_request_id, pcmh.deleted_in_protocol_request_id, ph.protocol_request_id))
     join dpr_protocol_base_condition_car_model pbccm on (pbccm.protocol_base_condition_car_model_id = pcmh.protocol_base_condition_car_model_id)
     join lca_car_model cm on (cm.car_model_id = pbccm.car_model_id)        
    
union all

select 
  'D' || pdah.protocol_dealer_access_history_id as protocol_history_ident,
  ph.protocol_id as protocol_id,
  'D' as protocol_change_type,
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  pdah.changed_at as changed_at,
  resolveDisplayName(pou.first_name, pou.last_name) as protocol_owner_user_name,
  ph.valid_since as protocol_valid_since,
  ph.valid_until as protocol_valid_until,
  (select string_agg(pc.promo_code, ', ' order by pc.promo_code)
   from dpr_protocol_promo_code_history ppch       
        join dpr_promo_code pc on (pc.promo_code_id = ppch.promo_code_id) 
   where ppch.protocol_history_id = ph.protocol_history_id) as promo_codes,
   ph.protocol_state as protocol_state,
   ph.financing_type as financing_type,
   ph.is_sent_to_customer as is_sent_to_customer,
   ph.is_signed as is_signed,    
   ph.comment as comment,
   
   null::integer as protocol_request_id,
   null as protocol_request_code,
   null as car_model_code, 
   null as car_model_name,
   null::timestamp as protocol_car_model_valid_since,
   null::timestamp as protocol_car_model_valid_until,
   null as transform_type,
   null::integer as car_count,
   null::numeric as discount,
   null::numeric as dealer_rest_margin,
   null::numeric as dealer_rest_margin_amount,
   
   ph.dealer_access_type as dealer_access_type,
   d.dealer_id as dealer_id,
   d.dealer_number as dealer_number,
   d.dealer_name as dealer_name,
   coalesce(pdah.valid_since, ph.valid_since) as protocol_dealer_valid_since,
   coalesce(pdah.valid_until, ph.valid_until) as protocol_dealer_valid_until,
   
   null::integer as customer_id,
   null as customer_national_ident,
   null as customer_legal_name,
   null::timestamp as protocol_leaser_valid_since,
   null::timestamp as protocol_leaser_valid_until,
   
   null as benefit_name,
   null as benefit_description,
   
   pdah.is_deleted as is_deleted   
  
from dpr_protocol_dealer_access_history pdah
     join dpr_protocol_history ph on (ph.protocol_history_id = pdah.protocol_history_id)
     join dsy_user chu on (chu.user_id = pdah.changed_by)
     left outer join dsy_user pou on (pou.user_id = coalesce(ph.protocol_owner_user_id, resolveProtocolOwnerUserId(ph.kam_district_id, ph.sales_area_id)))
     join dsy_dealer d on (d.dealer_id = pdah.dealer_id)        

union all

select 
  'L' || plh.protocol_leaser_history_id as protocol_history_ident,
  ph.protocol_id as protocol_id,
  'L' as protocol_change_type,
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  plh.changed_at as changed_at,
  resolveDisplayName(pou.first_name, pou.last_name) as protocol_owner_user_name,
  ph.valid_since as protocol_valid_since,
  ph.valid_until as protocol_valid_until,
  (select string_agg(pc.promo_code, ', ' order by pc.promo_code)
   from dpr_protocol_promo_code_history ppch       
        join dpr_promo_code pc on (pc.promo_code_id = ppch.promo_code_id) 
   where ppch.protocol_history_id = ph.protocol_history_id) as promo_codes,
   ph.protocol_state as protocol_state,
   ph.financing_type as financing_type,
   ph.is_sent_to_customer as is_sent_to_customer,
   ph.is_signed as is_signed,
   ph.comment as comment,
   
   null::integer as protocol_request_id,
   null as protocol_request_code,
   null as car_model_code, 
   null as car_model_name,
   null::timestamp as protocol_car_model_valid_since,
   null::timestamp as protocol_car_model_valid_until,
   null as transform_type,
   null::integer as car_count,
   null::numeric as discount,
   null::numeric as dealer_rest_margin,
   null::numeric as dealer_rest_margin_amount,
   
   ph.dealer_access_type as dealer_access_type,
   null::integer as dealer_id,
   null as dealer_number,
   null as dealer_name,
   null::timestamp as protocol_dealer_valid_since,
   null::timestamp as protocol_dealer_valid_until,
   
   c.customer_id as customer_id,
   c.customer_national_ident as customer_national_ident,
   c.customer_legal_name as customer_legal_name,
   coalesce(plh.valid_since, ph.valid_since) as protocol_leaser_valid_since,
   coalesce(plh.valid_until, ph.valid_until) as protocol_leaser_valid_until,
   
   null as benefit_name,
   null as benefit_description,

   plh.is_deleted as is_deleted   
  
from dpr_protocol_leaser_history plh
     join dpr_protocol_history ph on (ph.protocol_history_id = plh.protocol_history_id)
     join dsy_user chu on (chu.user_id = plh.changed_by)
     left outer join dsy_user pou on (pou.user_id = coalesce(ph.protocol_owner_user_id, resolveProtocolOwnerUserId(ph.kam_district_id, ph.sales_area_id)))
     join dcu_customer c on (c.customer_id = plh.customer_id)     

union all

select 
  'B' || pbh.protocol_benefit_history_id as protocol_history_ident,
  ph.protocol_id as protocol_id,
  'B' as protocol_change_type,
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  pbh.changed_at as changed_at,
  resolveDisplayName(pou.first_name, pou.last_name) as protocol_owner_user_name,
  ph.valid_since as protocol_valid_since,
  ph.valid_until as protocol_valid_until,
  (select string_agg(pc.promo_code, ', ' order by pc.promo_code)
   from dpr_protocol_promo_code_history ppch       
        join dpr_promo_code pc on (pc.promo_code_id = ppch.promo_code_id) 
   where ppch.protocol_history_id = ph.protocol_history_id) as promo_codes,
   ph.protocol_state as protocol_state,
   ph.financing_type as financing_type,
   ph.is_sent_to_customer as is_sent_to_customer,
   ph.is_signed as is_signed,
   ph.comment as comment,
   
   pr.protocol_request_id as protocol_request_id,
   pr.protocol_request_code as protocol_request_code,
   null as car_model_code, 
   null as car_model_name,
   null::timestamp as protocol_car_model_valid_since,
   null::timestamp as protocol_car_model_valid_until,
   null as transform_type,
   null::integer as car_count,
   null::numeric as discount,
   null::numeric as dealer_rest_margin,
   null::numeric as dealer_rest_margin_amount,
   
   ph.dealer_access_type as dealer_access_type,
   null::integer as dealer_id,
   null as dealer_number,
   null as dealer_name,
   null::timestamp as protocol_dealer_valid_since,
   null::timestamp as protocol_dealer_valid_until,
   
   null::integer as customer_id,
   null as customer_national_ident,
   null as customer_legal_name,
   null::timestamp as protocol_leaser_valid_since,
   null::timestamp as protocol_leaser_valid_until,
   
   coalesce(b.benefit_name, pbh.benefit_name) as benefit_name,
   pbh.description as benefit_description,
   
   pbh.is_deleted as is_deleted   
  
from dpr_protocol_benefit_history pbh
     join dpr_protocol_history ph on (ph.protocol_history_id = pbh.protocol_history_id)
     join dsy_user chu on (chu.user_id = pbh.changed_by)
     left outer join dsy_user pou on (pou.user_id = coalesce(ph.protocol_owner_user_id, resolveProtocolOwnerUserId(ph.kam_district_id, ph.sales_area_id)))
     left outer join dsy_benefit b on (b.benefit_id = pbh.benefit_id)        
     left outer join dpr_protocol_request_benefit prb on (prb.protocol_request_benefit_id = pbh.protocol_request_benefit_id)
     left outer join dpr_protocol_request pr on (pr.protocol_request_id = prb.protocol_request_id)



;



CREATE VIEW v_protocol_car_model_for_grid
 AS
select
  pcm.protocol_car_model_id as protocol_car_model_id, 
  pcm.protocol_id as protocol_id,          
  pbccm.protocol_base_condition_car_model_id as protocol_base_condition_car_model_id,  
  pcm.protocol_car_model_code as protocol_car_model_code, 
  pcm.valid_since as valid_since,
  pcm.valid_until as valid_until,
  resolveDataLifecycleState(pcm.valid_since, pcm.valid_until, false) as state,
  cm.car_model_code as car_model_code,
  cm.car_model_name as car_model_name,    
  cm.lcdv_code as lcdv_code,
  pbccm.sort_order as car_model_sort_order,
  pcm.car_count as car_count,  
  pcm.discount_type as discount_type,   
  pcm.discount as discount,           
  pscm.discount_amount as discount_amount, 
  pcm.dealer_rest_margin as dealer_rest_margin, 
  pcm.dealer_rest_margin_amount as dealer_rest_margin_amount, 
  case when pcm.profitability_study_car_model_id is not null then true else false end as is_profitability_study_car_model,
  pscm.estimated_rbcv_per_car_percentage as estimated_rbcv_per_car_percentage,  
  pscm.estimated_rbcv_per_car_amount as estimated_rbcv_per_car_amount,
  psc.currency_symbol as profitability_study_currency_symbol,    
  (select count(*) from lca_car_model_version cmv where cmv.car_model_id = cm.car_model_id) as car_model_version_count,
  (select count(*) from dpr_protocol_car_model_version pcmv where pcmv.protocol_car_model_id = pcm.protocol_car_model_id and pcmv.is_selected = true) as protocol_car_model_version_count,
  (select count(*) from lca_car_model_option cmo where cmo.car_model_id = cm.car_model_id) as car_model_option_count,
  (select count(*) from dpr_protocol_car_model_option pcmo where pcmo.protocol_car_model_id = pcm.protocol_car_model_id) as protocol_car_model_option_count,
  pcm.car_model_comment as car_model_comment,
  pcm.premium_comment as premium_comment,  
  pcm.is_fleet_sales_inconsistency as is_fleet_sales_inconsistency,   
  pcm.is_profleets_inconsistency as is_profleets_inconsistency,   
  coalesce(
	  (select count(*) 
	   from dpr_protocol_request_car_model prcm 
	        join dpr_protocol_request pr on (pr.protocol_request_id = prcm.protocol_request_id)
	   where prcm.protocol_car_model_id = pcm.protocol_car_model_id and pr.protocol_request_state in ('C', 'W') and prcm.state in ('P', 'A')), 0) as request_count,  
  pcm.change_date as protocol_car_model_change_date                        

from dpr_protocol_car_model pcm
     join dpr_protocol_base_condition_car_model pbccm on (pbccm.protocol_base_condition_car_model_id = pcm.protocol_base_condition_car_model_id)
     join lca_car_model cm on (cm.car_model_id = pbccm.car_model_id)
     left outer join dpr_profitability_study_car_model pscm on (pscm.profitability_study_car_model_id = pcm.profitability_study_car_model_id)
     left outer join dpr_profitability_study ps on (ps.profitability_study_id = pscm.profitability_study_id)
     left outer join lsy_currency psc on (psc.currency_id = ps.currency_id)  
where pcm.is_deleted = false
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
  coalesce(npbccm.default_discount, npbccmb.dependent_value_from) as default_discount,    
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
     left outer join dpr_protocol_base_condition_car_model_bonus npbccmb on (npbccmb.protocol_base_condition_car_model_id = npbccm.protocol_base_condition_car_model_id and npbccmb.is_default = true)
     left outer join dpr_profitability_study_car_model pscm on (pscm.profitability_study_car_model_id = prcm.profitability_study_car_model_id)
     left outer join dpr_profitability_study ps on (ps.profitability_study_id = pscm.profitability_study_id)
     left outer join lsy_currency psc on (psc.currency_id = ps.currency_id)  
   
;


CREATE VIEW v_sales_analysis_for_grid
 AS
select
  s.sale_id as sale_id,
  mm.market_id as market_id, 
  mm.mandant_id as mandant_id,  
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,
  s.customer_id as customer_id,
  s.leaser_customer_id as leaser_customer_id,
  s.protocol_id as protocol_id,
  s.protocol_car_model_id as protocol_car_model_id,
  s.dealer_id as dealer_id,
  case when s.deal_number is null then 'Indirect' else 'Direct' end as sales_type,
  case when s.deal_number is not null or pc.promo_code_id is not null then true else false end as is_b2b_sale,
  s.order_number as order_number,
  s.leaser_order_number as leaser_order_number,
  s.order_date as order_date,
  s.protocol_code as protocol_code,
  s.dealer_number as dealer_number,
  s.promo_code_1 as promo_code_1,   
  case when s.deal_number is null then
    case when exists (select 1 from dpr_promo_code pc  
                    where pc.market_mandant_id = s.market_mandant_id and pc.promo_code = s.promo_code_1) then true else false 
    end
  else
    case when exists (select 1 from dpr_protocol_promo_code ppc 
                                  join dpr_promo_code pc on (pc.promo_code_id = ppc.promo_code_id) 
                    where ppc.protocol_id = s.protocol_id and pc.promo_code = s.promo_code_1) then true else false 
    end
  end as is_promo_code_1_matching,
  s.promo_code_2 as promo_code_2,    
  s.c1st_channel as c1st_channel,
  s.channel as channel,
  s.sub_channel as sub_channel,
  s.sub_sub_channel as sub_sub_channel,
  s.deal_number as deal_number,     
  s.deal_line_number as deal_line_number,
  s.deal_line_ident as deal_line_ident,
  s.buyback_type as buyback_type,
  s.buyback_type_name as buyback_type_name,     
  s.fleet_code as fleet_code,
  s.payment_method_code as payment_method_code,
  s.promotional_operation_1 as promotional_operation_1,
  s.promotional_operation_2 as promotional_operation_2,
  s.promotional_operation_3 as promotional_operation_3,
  s.promotional_operation_4 as promotional_operation_4,
  s.promotional_operation_5 as promotional_operation_5,
  s.financing_company_code as financing_company_code,
  s.net_price_without_taxes as net_price_without_taxes,
  s.net_price_including_taxes as net_price_including_taxes,
  s.price_without_taxes as price_without_taxes,
  s.price_including_taxes as price_including_taxes,
  s.b2b_discount as b2b_discount,
  s.b2b_discount_without_taxes as b2b_discount_without_taxes,
  s.b2b_discount_including_taxes as b2b_discount_including_taxes,
  s.global_discount as global_discount,
  s.global_discount_without_taxes as global_discount_without_taxes,
  s.global_discount_including_taxes as global_discount_including_taxes,
  s.benefits as benefits, 
  s.car_discount as car_discount,
  s.catalogue_price as catalogue_price,  
  s.catalogue_price_including_vat as catalogue_price_including_vat,
  s.invoice_amount as invoice_amount,  
  s.invoice_amount_including_vat as invoice_amount_including_vat,   
  (select sum(scmo.catalogue_price) from dsa_sale_car_model_option scmo where scmo.sale_id = s.sale_id) as option_catalogue_price,
  (select sum(scmo.invoice_amount) from dsa_sale_car_model_option scmo where scmo.sale_id = s.sale_id) as option_invoice_amount,
  (select count(*) from dsa_sale_car_model_option scmo where scmo.sale_id = s.sale_id) as option_count,
  s.car as car,
  s.caf as caf,
  s.vin as vin,
  s.vehicle_status as vehicle_status,
  s.lcdv_code as lcdv_code,
  s.registration_number as registration_number,
  s.registration_date as registration_date,  
  s.production_date as production_date,
  s.sales_date as sales_date,
  s.sales_cancellation_date as sales_cancellation_date,
  s.announced_delivery_date as announced_delivery_date,
  s.expected_delivery_date as expected_delivery_date,
  s.deal_create_date as deal_create_date,
  s.warranty_valid_since as warranty_valid_since,

  ecmv.car_model_version_name as car_model_version_name,
  ecmv.car_line_code as car_line_code,
  ecl.car_line_name as car_line_name,
  ecmv.car_body_code as car_body_code,
  ecmv.car_design_code as car_design_code,
  ecmv.car_engine_code as car_engine_code,
  ecmv.car_gear_box_code as car_gear_box_code,
  ecmv.car_country_code as car_country_code,
  ecmv.car_customer_segment_code as car_customer_segment_code,
  ecmv.car_model_year_code as car_model_year_code,
  ecmv.car_utilization_code as car_utilization_code,
  ecmv.car_fuel_code as car_fuel_code,
                
  s.arcad_actor_code as arcad_actor_code,
  s.c1st_customer_ident as c1st_customer_ident,
  s.business_customer_number as business_customer_number,
  s.salesman_ident as salesman_ident,
  s.countermark as countermark,
  s.tenant_type as tenant_type,

  s.contact_company_name as contact_company_name,
  s.contact_tva as contact_tva,          
  case when s.contact_customer_id is not null then true else false end as is_contact_customer_exists,
  s.contact_customer_id as contact_customer_id, 
  cc.customer_code as contact_customer_code,
  cc.customer_legal_name as contact_customer_legal_name,
  case when s.contact_protocol_id is not null then true else false end as is_contact_protocol_exists,
  s.contact_protocol_id as contact_protocol_id, 
  cp.protocol_code as contact_protocol_code,
  cpt.protocol_type_name as contact_protocol_type_name,
  case when s.protocol_id = cp.protocol_id then true else false end as is_contact_protocol_matches,
  case when s.contact_protocol_car_model_id is not null then true else false end as is_contact_protocol_car_model_exists,

  s.r_contact_company_name as r_contact_company_name,
  s.r_contact_tva as r_contact_tva,
  case when s.r_contact_customer_id is not null then true else false end as is_r_contact_customer_exists,
  s.r_contact_customer_id as r_contact_customer_id, 
  rcc.customer_code as r_contact_customer_code,
  rcc.customer_legal_name as r_contact_customer_legal_name,
  case when s.r_contact_protocol_id is not null then true else false end as is_r_contact_protocol_exists,
  s.r_contact_protocol_id as r_contact_protocol_id, 
  rcp.protocol_code as r_contact_protocol_code,
  rcpt.protocol_type_name as r_contact_protocol_type_name,
  case when s.protocol_id = rcp.protocol_id then true else false end as is_r_contact_protocol_matches,
  case when s.r_contact_protocol_car_model_id is not null then true else false end as is_r_contact_protocol_car_model_exists,

  s.direct_customer_rrdi as direct_customer_rrdi,
  case when s.direct_customer_id is not null then true else false end as is_direct_customer_exists,
  s.direct_customer_id as direct_customer_id, 
  dc.customer_code as direct_customer_code,
  dc.customer_legal_name as direct_customer_legal_name,
  case when s.direct_protocol_id is not null then true else false end as is_direct_protocol_exists,
  s.direct_protocol_id as direct_protocol_id, 
  dp.protocol_code as direct_protocol_code,
  dpt.protocol_type_name as direct_protocol_type_name,
  case when s.protocol_id = dp.protocol_id then true else false end as is_direct_protocol_matches,
  case when s.direct_protocol_car_model_id is not null then true else false end as is_direct_protocol_car_model_exists,

  s.direct_leaser_customer_rrdi as direct_leaser_customer_rrdi,
  case when s.direct_leaser_customer_id is not null then true else false end as is_direct_leaser_customer_exists,
  s.direct_leaser_customer_id as direct_leaser_customer_id, 
  dlc.customer_code as direct_leaser_customer_code,
  dlc.customer_legal_name as direct_leaser_customer_legal_name,
  case when s.direct_leaser_protocol_id is not null then true else false end as is_direct_leaser_protocol_exists,
  s.direct_leaser_protocol_id as direct_leaser_protocol_id, 
  dlp.protocol_code as direct_leaser_protocol_code,
  dlpt.protocol_type_name as direct_leaser_protocol_type_name,
  case when s.protocol_id = dlp.protocol_id then true else false end as is_direct_leaser_protocol_matches,
  case when s.direct_leaser_protocol_car_model_id is not null then true else false end as is_direct_leaser_protocol_car_model_exists,

  s.subscriber_direct_customer_rrdi as subscriber_direct_customer_rrdi,
  case when s.subscriber_direct_customer_id is not null then true else false end as is_subscriber_direct_customer_exists,
  s.subscriber_direct_customer_id as subscriber_direct_customer_id, 
  sdc.customer_code as subscriber_direct_customer_code,
  sdc.customer_legal_name as subscriber_direct_customer_legal_name,
  case when s.subscriber_direct_protocol_id is not null then true else false end as is_subscriber_direct_protocol_exists,
  s.subscriber_direct_protocol_id as subscriber_direct_protocol_id, 
  sdp.protocol_code as subscriber_direct_protocol_code,
  sdpt.protocol_type_name as subscriber_direct_protocol_type_name,
  case when s.protocol_id = sdp.protocol_id then true else false end as is_subscriber_direct_protocol_matches,
  case when s.subscriber_direct_protocol_car_model_id is not null then true else false end as is_subscriber_direct_protocol_car_model_exists,
  
  case when s.direct_customer_rrdi = s.subscriber_direct_customer_rrdi then true else false end as subscriber_direct_is_customer,
  case when s.direct_leaser_customer_rrdi = s.subscriber_direct_customer_rrdi then true else false end as subscriber_direct_is_leaser

from dsa_sale s
     join lsy_market_mandant mm on (mm.market_mandant_id = s.market_mandant_id)  
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)  
     left outer join dpr_promo_code pc on (pc.market_mandant_id = s.market_mandant_id and pc.promo_code = s.promo_code_1 and s.order_date between pc.valid_since and pc.valid_until)
     left outer join eca_external_car_model_version ecmv on (ecmv.market_mandant_id = s.market_mandant_id and ecmv.lcdv_code = s.lcdv_code)
     left outer join eca_external_car_line ecl on (ecl.market_mandant_id = ecmv.market_mandant_id and ecl.car_line_code = ecmv.car_line_code)
     left outer join dcu_customer cc on (cc.customer_id = s.contact_customer_id)
     left outer join dpr_protocol cp on (cp.protocol_id = s.contact_protocol_id)
     left outer join dpr_protocol_base_condition cpbc on (cpbc.protocol_base_condition_id = cp.protocol_base_condition_id)
     left outer join dpr_protocol_type cpt on (cpt.protocol_type_id = cpbc.protocol_type_id)
     left outer join dcu_customer rcc on (rcc.customer_id = s.r_contact_customer_id)
     left outer join dpr_protocol rcp on (rcp.protocol_id = s.r_contact_protocol_id)
     left outer join dpr_protocol_base_condition rcpbc on (rcpbc.protocol_base_condition_id = rcp.protocol_base_condition_id)
     left outer join dpr_protocol_type rcpt on (rcpt.protocol_type_id = rcpbc.protocol_type_id)
     left outer join dcu_customer dc on (dc.customer_id = s.direct_customer_id)
     left outer join dpr_protocol dp on (dp.protocol_id = s.direct_protocol_id)
     left outer join dpr_protocol_base_condition dpbc on (dpbc.protocol_base_condition_id = dp.protocol_base_condition_id)
     left outer join dpr_protocol_type dpt on (dpt.protocol_type_id = dpbc.protocol_type_id)
     left outer join dcu_customer dlc on (dlc.customer_id = s.direct_leaser_customer_id)
     left outer join dpr_protocol dlp on (dlp.protocol_id = s.direct_leaser_protocol_id)
     left outer join dpr_protocol_base_condition dlpbc on (dlpbc.protocol_base_condition_id = dlp.protocol_base_condition_id)
     left outer join dpr_protocol_type dlpt on (dlpt.protocol_type_id = dlpbc.protocol_type_id)
     left outer join dcu_customer sdc on (sdc.customer_id = s.subscriber_direct_customer_id)
     left outer join dpr_protocol sdp on (sdp.protocol_id = s.subscriber_direct_protocol_id)
     left outer join dpr_protocol_base_condition sdpbc on (sdpbc.protocol_base_condition_id = sdp.protocol_base_condition_id)
     left outer join dpr_protocol_type sdpt on (sdpt.protocol_type_id = sdpbc.protocol_type_id)

;



CREATE VIEW v_protocol_authorization_inconsistency_for_grid
 AS
select 
  par.protocol_authorization_restriction_id || '_' || pbccmb.protocol_base_condition_car_model_bonus_id as protocol_authorization_inconsistency_ident,       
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
  coalesce(pbccm.default_discount, pbccmb.dependent_value_from) as discount_by_protocol_base_condition,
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
     join dpr_protocol_base_condition_car_model_bonus pbccmb on (pbccmb.protocol_base_condition_car_model_id = pbccm.protocol_base_condition_car_model_id and pbccmb.is_default)
where pa.protocol_authorization_type = 'D' and par.restriction_value < pbccmb.dependent_value_from     
;


CREATE VIEW v_protocol_authorization_car_model_for_grid
 AS
select 
  pacm.protocol_authorization_car_model_id as protocol_authorization_car_model_id,
  pacm.protocol_authorization_id as protocol_authorization_id,    
  pacm.car_model_type as car_model_type,
  cm.car_model_id as car_model_id,
  cm.car_model_code as car_model_code,
  cm.car_model_name as car_model_name,
  coalesce(cmecl.external_car_line_id, ecl.external_car_line_id) as external_car_line_id,
  coalesce(cmecl.car_line_code, ecl.car_line_code) as car_line_code,
  coalesce(cmecl.car_line_name, ecl.car_line_name) as car_line_name,
  ecu.external_car_utilization_id as external_car_utilization_id,
  ecu.car_utilization_code as car_utilization_code,
  ecu.car_utilization_name as car_utilization_name

from dpr_protocol_authorization_car_model pacm
     left outer join lca_car_model cm on (cm.car_model_id = pacm.car_model_id)
     left outer join lca_calculated_car_model_attribute_conditions cmc on (cmc.car_model_id = cm.car_model_id)	 
	 left outer join eca_external_car_line cmecl on (cmecl.market_mandant_id = cm.market_mandant_id and cmecl.car_line_code = coalesce(cmc.car_line_code, resolveCarModelAttributeValues(cm.car_model_id, 'L')))
     left outer join eca_external_car_line ecl on (ecl.external_car_line_id = pacm.external_car_line_id)
     left outer join eca_external_car_utilization ecu on (ecu.external_car_utilization_id = pacm.external_car_utilization_id)
;



CREATE VIEW v_bonus_payment_for_grid
 AS
select
  bp.bonus_payment_id as bonus_payment_id,
  mm.market_id as market_id, 
  mm.mandant_id as mandant_id,  
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code, 
  b.bonus_id as bonus_id,
  b.bonus_code as bonus_code,  
  b.bonus_name as bonus_name,  
  b.bonus_type as bonus_type,                       
  rc.customer_id as customer_id,
  b.bonus_recipient_type as bonus_recipient_type,   
  rc.customer_code as bonus_recipient_code, 
  rc.customer_legal_name as bonus_recipient_name,  
  rc.customer_care_type as bonus_recipient_care_type, 
  p.protocol_id as protocol_id,
  p.protocol_code as protocol_code,
  pt.protocol_type_name as protocol_type_name,
  pt.protocol_level as protocol_level,
  s.promo_code_1 as promo_code,
  cm.car_model_code as car_model_code,
  cm.car_model_name as car_model_name,      
  pcm.discount as discount,
  case when s.deal_number is null then 'Indirect' else 'Direct' end as sales_type,
  s.vin as vin,
  s.dealer_number as dealer_number,
  s.order_number as order_number,
  s.order_date as order_date,
  s.effective_delivery_date as delivery_date,
  s.registration_date as registration_date,
  case when s.sales_cancellation_date is not null then true else false end as is_sales_cancelled,
  s.sales_cancellation_date as sales_cancellation_date,
  b.reference_date_type as reference_date_type,
  b.valid_since as bonus_valid_since,
  b.valid_until as bonus_valid_until,
  bl.volume_from || ' - ' || bl.volume_to as bonus_level,
  bp.payment_type as payment_type,
  b.bonus_calculation_type as bonus_calculation_type,  
  bp.evaluated_sale_count as evaluated_sale_count,
  bp.bonus_calculation_base_amount as bonus_calculation_base_amount,
  bp.bonus_calculation_base_percentage as bonus_calculation_base_percentage,
  bp.amount as bonus_amount,
  b.bonus_payment_schedule_type as bonus_payment_schedule_type,
  bp.is_paid as is_paid,
  case when ebp.external_bonus_payment_id is not null then true else false end as is_exported,
  resolveDisplayName(eslu.first_name, eslu.last_name) as exported_by_user_name,
  esl.performed_at as exported_at

from dbo_bonus_payment bp
     join lsy_external_system es on (es.external_system_code = 'ESSOR')
     join dbo_bonus b on (b.bonus_id = bp.bonus_id)   
     join lsy_market_mandant mm on (mm.market_mandant_id = b.market_mandant_id)  
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id) 
     join dbo_bonus_customer rbc on (rbc.bonus_id = b.bonus_id and rbc.is_bonus_recipient = true)
     join dcu_customer rc on (rc.customer_id = rbc.customer_id)
     join dbo_bonus_sale_evaluation bse on (bse.bonus_sale_evaluation_id = bp.bonus_sale_evaluation_id)
     join dsa_sale s on (s.sale_id = bse.sale_id) 
     join dpr_protocol p on (p.protocol_id = s.effective_protocol_id)
     join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = p.protocol_base_condition_id)
     join dpr_protocol_type pt on (pt.protocol_type_id = pbc.protocol_type_id)
     left outer join dpr_protocol_car_model pcm on (pcm.protocol_car_model_id = s.effective_protocol_car_model_id)
     left outer join dpr_protocol_base_condition_car_model pbccm on (pbccm.protocol_base_condition_car_model_id = pcm.protocol_base_condition_car_model_id)
     left outer join lca_car_model cm on (cm.car_model_id = pbccm.car_model_id)
     join dbo_bonus_level bl on (bl.bonus_level_id = bp.bonus_level_id)
     left outer join ebo_external_bonus_payment ebp on (ebp.bonus_payment_id = bp.bonus_payment_id and ebp.external_system_id = es.external_system_id)
	 left outer join ebo_external_bonus_payment_log ebpl on (ebpl.external_bonus_payment_log_id = ebp.last_external_export_log_id)
	 left outer join dsy_external_system_log esl on (esl.external_system_log_id = ebpl.external_system_log_id)
	 left outer join dsy_user eslu on (eslu.user_id = esl.performed_by)     
     
;
