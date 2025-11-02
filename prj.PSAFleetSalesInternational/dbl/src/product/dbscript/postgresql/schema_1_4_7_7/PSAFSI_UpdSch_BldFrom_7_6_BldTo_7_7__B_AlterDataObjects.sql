/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

ALTER TABLE lsy_market ADD default_discount_type Character(1) 
        CONSTRAINT discount_type_check CHECK (default_discount_type in ('N', 'O'));
		
begin transaction;

update lsy_market set default_discount_type = 'O';

commit;
		
ALTER TABLE lsy_market ALTER COLUMN default_discount_type SET NOT NULL;



ALTER TABLE dfa_financial_approval ALTER COLUMN gross_profit_ratio TYPE Numeric(8,2);

ALTER TABLE dfa_financial_approval ADD comment Text;

begin transaction;

update dfa_financial_approval SET comment = 'dummy comment';

commit;

ALTER TABLE dfa_financial_approval ALTER COLUMN comment SET NOT NULL;


DROP VIEW v_protocol_car_model_for_grid;
DROP VIEW v_protocol_request_car_model_for_grid;

ALTER TABLE dpr_profitability_study
  ALTER COLUMN estimated_rbcv_percentage TYPE Numeric(8,2)
;

ALTER TABLE dpr_profitability_study_car_model
  ALTER COLUMN estimated_rbcv_per_car_percentage TYPE Numeric(8,2)
;


ALTER TABLE dpr_profitability_study_car_model
  ALTER COLUMN subsiding_of_financing_rate TYPE Numeric(10,2)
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
  npbccmb.dependent_value_from as default_discount,    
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

