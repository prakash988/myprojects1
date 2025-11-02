/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_protocol_request_car_model_version_for_grid;
DROP VIEW v_protocol_car_model_version_for_grid;
DROP VIEW v_protocol_base_condition_car_model_version_for_grid;
DROP VIEW v_car_model_version_for_grid;
DROP VIEW v_car_model_history_for_grid;


ALTER TABLE lca_car_model_history
  ALTER COLUMN car_model_name TYPE Character varying(255)
;


CREATE VIEW v_car_model_history_for_grid
 AS
select
  cmh.car_model_history_id as car_model_history_id,
  cmh.car_model_id as car_model_id,
  cmh.car_model_name as car_model_name,
  cmh.car_model_description as car_model_description,
  resolveCarModelHistoryAttributeValues(cmh.car_model_history_id, 'L') as car_line_code,
  (select ecl.car_line_name from eca_external_car_line ecl where ecl.market_mandant_id = cm.market_mandant_id and ecl.car_line_code = resolveCarModelHistoryAttributeValues(cmh.car_model_history_id, 'L')) as car_line_name,
  resolveCarModelHistoryAttributeValues(cmh.car_model_history_id, 'B') as body_condition,
  resolveIsCarModelHistoryAttributeIncluded(cmh.car_model_history_id, 'B') as is_body_condition_included,
  resolveCarModelHistoryAttributeValues(cmh.car_model_history_id, 'D') as design_condition,
  resolveIsCarModelHistoryAttributeIncluded(cmh.car_model_history_id, 'D') as is_design_condition_included,
  resolveCarModelHistoryAttributeValues(cmh.car_model_history_id, 'E') as engine_condition,
  resolveIsCarModelHistoryAttributeIncluded(cmh.car_model_history_id, 'E') as is_engine_condition_included,
  resolveCarModelHistoryAttributeValues(cmh.car_model_history_id, 'G') as gear_box_condition,
  resolveIsCarModelHistoryAttributeIncluded(cmh.car_model_history_id, 'G') as is_gear_box_condition_included,
  resolveCarModelHistoryAttributeValues(cmh.car_model_history_id, 'O') as country_condition,
  resolveIsCarModelHistoryAttributeIncluded(cmh.car_model_history_id, 'O') as is_country_condition_included,
  resolveCarModelHistoryAttributeValues(cmh.car_model_history_id, 'C') as customer_segment_condition,
  resolveIsCarModelHistoryAttributeIncluded(cmh.car_model_history_id, 'C') as is_customer_segment_condition_included,
  resolveCarModelHistoryAttributeValues(cmh.car_model_history_id, 'M') as model_year_condition,
  resolveIsCarModelHistoryAttributeIncluded(cmh.car_model_history_id, 'M') as is_model_year_condition_included,
  resolveCarModelHistoryAttributeValues(cmh.car_model_history_id, 'F') as fuel_type_condition,
  resolveIsCarModelHistoryAttributeIncluded(cmh.car_model_history_id, 'F') as is_fuel_type_condition_included,
  resolveCarModelHistoryAttributeValues(cmh.car_model_history_id, 'U') as utilization_type_condition,
  resolveIsCarModelHistoryAttributeIncluded(cmh.car_model_history_id, 'U') as is_utilization_type_condition_included,      
  resolveCarModelHistoryAttributeValues(cmh.car_model_history_id, 'X') as commercial_car_model_condition,
  resolveIsCarModelHistoryAttributeIncluded(cmh.car_model_history_id, 'X') as is_commercial_car_model_condition_included, 
  resolveCarModelHistoryAttributeValues(cmh.car_model_history_id, 'V') as commercial_car_model_version_condition,
  resolveIsCarModelHistoryAttributeIncluded(cmh.car_model_history_id, 'V') as is_commercial_car_model_version_condition_included, 
  resolveCarModelHistoryAttributeValues(cmh.car_model_history_id, 'Y') as logistic_car_model_version_condition,
  resolveIsCarModelHistoryAttributeIncluded(cmh.car_model_history_id, 'Y') as is_logistic_car_model_version_condition_included, 
  resolveCarModelHistoryAttributeValues(cmh.car_model_history_id, 'S') as serie_condition,
  resolveIsCarModelHistoryAttributeIncluded(cmh.car_model_history_id, 'S') as is_serie_condition_included, 
  resolveCarModelHistoryAttributeValues(cmh.car_model_history_id, 'P') as special_serie_condition,
  resolveIsCarModelHistoryAttributeIncluded(cmh.car_model_history_id, 'P') as is_special_serie_condition_included, 
  resolveDisplayName(cmhu.first_name, cmhu.last_name) as changed_by_user_name,
  cmh.changed_at as changed_at

from lca_car_model_history cmh
     join lca_car_model cm on (cm.car_model_id = cmh.car_model_id)
     join dsy_user cmhu on (cmhu.user_id = cmh.changed_by)     

;



CREATE VIEW v_car_model_version_for_grid
 AS
select
  cmv.car_model_version_id as car_model_version_id,
  cmv.car_model_id as car_model_id,
  cmv.car_model_trn_id as car_model_trn_id,  
  ecmv.external_car_model_version_id as external_car_model_version_id,   
  ecmv.car_model_version_code as car_model_version_code,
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
  ecmv.commercial_car_model_code as commercial_car_model_code,
  ecmv.commercial_car_model_version_code as commercial_car_model_version_code,
  ecmv.logistic_car_model_version_code as logistic_car_model_version_code,
  ecmv.car_model_serie_code as car_model_serie_code,
  ecmv.car_model_special_serie_code as car_model_special_serie_code,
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
  cmv.car_model_version_code as car_model_version_code,
  cmv.car_model_version_name as car_model_version_name,
  cmv.state as state,  
  cmv.is_significant as is_significant,
  case when pbccm.is_default_car_model_version_defined = false then cmv.is_default_version 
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
  cmv.commercial_car_model_code as commercial_car_model_code,
  cmv.commercial_car_model_version_code as commercial_car_model_version_code,   
  cmv.logistic_car_model_version_code as logistic_car_model_version_code,   
  cmv.car_model_serie_code as car_model_serie_code,
  cmv.car_model_special_serie_code as car_model_special_serie_code,
  cmv.sort_order as sort_order,
  cmv.is_deleted as is_deleted
  
from dpr_protocol_base_condition_car_model pbccm
     join v_car_model_version_for_grid cmv on (cmv.car_model_id = pbccm.car_model_id)
;



CREATE VIEW v_protocol_car_model_version_for_grid
 AS
select
  pcmv.protocol_car_model_version_id as protocol_car_model_version_id,
  pcmv.protocol_car_model_id as protocol_car_model_id,   
  cmv.car_model_version_id as car_model_version_id,
  cmv.car_model_version_code as car_model_version_code,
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
  cmv.commercial_car_model_code as commercial_car_model_code,
  cmv.commercial_car_model_version_code as commercial_car_model_version_code,
  cmv.logistic_car_model_version_code as logistic_car_model_version_code,
  cmv.car_model_serie_code as car_model_serie_code,
  cmv.car_model_special_serie_code as car_model_special_serie_code,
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
  cmv.car_model_version_code as car_model_version_code,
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
  cmv.commercial_car_model_code as commercial_car_model_code,
  cmv.commercial_car_model_version_code as commercial_car_model_version_code,
  cmv.logistic_car_model_version_code as logistic_car_model_version_code,
  cmv.car_model_serie_code as car_model_serie_code,
  cmv.car_model_special_serie_code as car_model_special_serie_code,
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
