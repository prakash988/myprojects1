/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/

ALTER TABLE lca_car_model ADD is_car_model_option_data_generated Boolean;
ALTER TABLE lca_car_model ADD is_car_model_version_data_generated Boolean;

begin transaction;

update lca_car_model
set is_car_model_option_data_generated = false, is_car_model_version_data_generated = false;

commit;

ALTER TABLE lca_car_model ALTER COLUMN is_car_model_option_data_generated SET NOT NULL;
ALTER TABLE lca_car_model ALTER COLUMN is_car_model_version_data_generated SET NOT NULL;



ALTER TABLE lca_car_model_trn ADD is_car_model_option_data_generated Boolean;
ALTER TABLE lca_car_model_trn ADD is_car_model_version_data_generated Boolean;

begin transaction;

update lca_car_model_trn
set is_car_model_option_data_generated = false, is_car_model_version_data_generated = false;

commit;

ALTER TABLE lca_car_model_trn ALTER COLUMN is_car_model_option_data_generated SET NOT NULL;
ALTER TABLE lca_car_model_trn ALTER COLUMN is_car_model_version_data_generated SET NOT NULL;


ALTER TABLE dpr_protocol_request_car_model DROP CONSTRAINT protocol_request_transform_type_check;
ALTER TABLE dpr_protocol_request_car_model ADD CONSTRAINT protocol_request_transform_type_check CHECK (transform_type in ('V', 'N', 'D', 'O', 'R'));

ALTER TABLE dpr_protocol_request_car_model ADD is_car_model_option_data_changed Boolean;
ALTER TABLE dpr_protocol_request_car_model ADD is_car_model_version_data_changed Boolean;

begin transaction;

update dpr_protocol_request_car_model
set is_car_model_option_data_changed = false, is_car_model_version_data_changed = false;

commit;

ALTER TABLE dpr_protocol_request_car_model ALTER COLUMN is_car_model_option_data_changed SET NOT NULL;
ALTER TABLE dpr_protocol_request_car_model ALTER COLUMN is_car_model_version_data_changed SET NOT NULL;

ALTER TABLE dpr_protocol_request_car_model ADD CONSTRAINT check_dpr_protocol_request_car_model_3 CHECK ((is_car_model_option_data_changed = false and is_car_model_version_data_changed = false) or
(transform_type in ('N', 'D', 'O')));


ALTER TABLE lca_car_model_option ADD is_deleted Boolean;

begin transaction;

update lca_car_model_option
set is_deleted = false;

commit;

ALTER TABLE lca_car_model_option ALTER COLUMN is_deleted SET NOT NULL;


ALTER TABLE dpr_protocol_request_car_model_option DROP CONSTRAINT check_dpr_protocol_request_car_model_option_1;

ALTER TABLE dpr_protocol_request_car_model_option ADD current_discount Numeric(4,2);
ALTER TABLE dpr_protocol_request_car_model_option ADD current_discount_amount Numeric(10,2);
ALTER TABLE dpr_protocol_request_car_model_option ADD is_deleted Boolean;

begin transaction;

update dpr_protocol_request_car_model_option
set is_deleted = false;

commit;

ALTER TABLE dpr_protocol_request_car_model_option ALTER COLUMN is_deleted SET NOT NULL;

ALTER TABLE dpr_protocol_request_car_model_option ADD CONSTRAINT check_dpr_protocol_request_car_model_option_1 CHECK ((current_discount is null or current_discount_amount is null));
ALTER TABLE dpr_protocol_request_car_model_option ADD CONSTRAINT check_dpr_protocol_request_car_model_option_2 CHECK ((is_deleted = true and discount is null and discount_amount is null) or
(is_deleted = false and ((discount is not null and discount_amount is null) or (discount is null and discount_amount is not null))));


ALTER TABLE lca_car_model_version ADD is_deleted Boolean;

begin transaction;

update lca_car_model_version
set is_deleted = false;

commit;

ALTER TABLE lca_car_model_version ALTER COLUMN is_deleted SET NOT NULL;

ALTER TABLE dpr_protocol_car_model_version ADD CONSTRAINT check_dpr_protocol_car_model_version_1 CHECK ((is_selected = true) or 
(is_selected = false and car_count is null))
;



ALTER TABLE dpr_protocol_request_car_model_version ADD is_current_selected Boolean;
ALTER TABLE dpr_protocol_request_car_model_version ADD current_car_count Boolean;
ALTER TABLE dpr_protocol_request_car_model_version ALTER COLUMN is_selected DROP NOT NULL;
ALTER TABLE dpr_protocol_request_car_model_version ADD is_deleted Boolean;

begin transaction;

update dpr_protocol_request_car_model_version
set is_deleted = false;

commit;

ALTER TABLE dpr_protocol_request_car_model_version ALTER COLUMN is_deleted SET NOT NULL;

ALTER TABLE dpr_protocol_request_car_model_version ADD CONSTRAINT check_dpr_protocol_request_car_model_version_1 CHECK ((is_current_selected is null and current_car_count is null) or
(is_current_selected = true or (is_current_selected = false and current_car_count is null)));

ALTER TABLE dpr_protocol_request_car_model_version ADD CONSTRAINT check_dpr_protocol_request_car_model_version_2 CHECK ((is_deleted = true and is_selected is null and car_count is null) or
(is_deleted = false and (is_selected = true or (is_selected = false and car_count is null))));


ALTER TABLE ONLY dpr_protocol_car_model_version_trn DROP CONSTRAINT check_dpr_protocol_car_model_version_trn_3
;
ALTER TABLE dpr_protocol_car_model_version_trn ADD CONSTRAINT check_dpr_protocol_car_model_version_trn_3 CHECK ((is_deleted = true and is_selected is null and car_count is null) or
(is_deleted = false and (is_selected = true or (is_selected = false and car_count is null))))
;

ALTER TABLE ONLY dpr_protocol_request_car_model_version_trn DROP CONSTRAINT check_dpr_protocol_request_car_model_version_trn_3
;
ALTER TABLE dpr_protocol_request_car_model_version_trn ADD CONSTRAINT check_dpr_protocol_request_car_model_version_trn_3 CHECK ((is_deleted = true and is_selected is null and car_count is null) or
(is_deleted = false and (is_selected = true or (is_selected = false and car_count is null))))
;


DROP VIEW v_protocol_request_car_model_for_grid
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
  pscm.discount_type as requested_discount_type, 
  prcm.requested_discount as requested_discount,
  pscm.discount_amount as requested_discount_amount, 
  npbccmb.dependent_value_from as default_discount,  
  pscm.estimated_rbcv_percentage as estimated_rbcv_percentage, 
  pscm.estimated_rbcv_per_car as estimated_rbcv_per_car,
  psc.currency_symbol as currency_symbol,    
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


