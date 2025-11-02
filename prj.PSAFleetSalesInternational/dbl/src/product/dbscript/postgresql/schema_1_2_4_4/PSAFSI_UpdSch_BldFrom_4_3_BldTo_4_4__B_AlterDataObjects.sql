/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dbo_bonus_number_sequence ADD next_bonus_customer_number Integer;
ALTER TABLE dbo_bonus_number_sequence ADD next_bonus_car_model_number Integer;

begin transaction;

update dbo_bonus_number_sequence
set next_bonus_customer_number = 1, next_bonus_car_model_number = 1;

commit;

ALTER TABLE dbo_bonus_number_sequence ALTER COLUMN next_bonus_customer_number SET NOT NULL;
ALTER TABLE dbo_bonus_number_sequence ALTER COLUMN next_bonus_car_model_number SET NOT NULL;



ALTER TABLE dbo_bonus_car_model ADD bonus_car_model_code Character varying(30);

begin transaction;

update dbo_bonus_car_model
set bonus_car_model_code = bonus_car_model_id::text;

commit;

ALTER TABLE dbo_bonus_car_model ALTER COLUMN bonus_car_model_code SET NOT NULL;

ALTER TABLE dbo_bonus_car_model ADD CONSTRAINT ak_dbo_bonus_car_model_2 UNIQUE (bonus_car_model_code);



ALTER TABLE dbo_bonus_excluded_customer ADD bonus_excluded_customer_code Character varying(30);
ALTER TABLE dbo_bonus_excluded_customer ADD created_by Integer;
ALTER TABLE dbo_bonus_excluded_customer ADD created_at Timestamp(3);
ALTER TABLE dbo_bonus_excluded_customer ADD changed_by Integer;
ALTER TABLE dbo_bonus_excluded_customer ADD changed_at Timestamp(3);

begin transaction;

update dbo_bonus_excluded_customer
set bonus_excluded_customer_code = bonus_excluded_customer_id::text,
    created_by = create_user_id,
	created_at = create_date,
	changed_by = change_user_id,
	changed_at = change_date;

commit;

ALTER TABLE dbo_bonus_excluded_customer ALTER COLUMN bonus_excluded_customer_code SET NOT NULL;
ALTER TABLE dbo_bonus_excluded_customer ALTER COLUMN created_by SET NOT NULL;
ALTER TABLE dbo_bonus_excluded_customer ALTER COLUMN created_at SET NOT NULL;
ALTER TABLE dbo_bonus_excluded_customer ALTER COLUMN changed_by SET NOT NULL;
ALTER TABLE dbo_bonus_excluded_customer ALTER COLUMN changed_at SET NOT NULL;

CREATE INDEX idx_dbo_bonus_excluded_customer_3 ON dbo_bonus_excluded_customer (created_by);
CREATE INDEX idx_dbo_bonus_excluded_customer_4 ON dbo_bonus_excluded_customer (changed_by);

ALTER TABLE dbo_bonus_excluded_customer ADD CONSTRAINT ak_dbo_bonus_excluded_customer_2 UNIQUE (bonus_excluded_customer_code);



ALTER TABLE dbo_bonus_excluded_car_model ADD bonus_excluded_car_model_code Character varying(30);
ALTER TABLE dbo_bonus_excluded_car_model ADD created_by Integer;
ALTER TABLE dbo_bonus_excluded_car_model ADD created_at Timestamp(3);
ALTER TABLE dbo_bonus_excluded_car_model ADD changed_by Integer;
ALTER TABLE dbo_bonus_excluded_car_model ADD changed_at Timestamp(3);

begin transaction;

update dbo_bonus_excluded_car_model
set bonus_excluded_car_model_code = bonus_excluded_car_model_id::text,
    created_by = create_user_id,
	created_at = create_date,
	changed_by = change_user_id,
	changed_at = change_date;

commit;

ALTER TABLE dbo_bonus_excluded_car_model ALTER COLUMN bonus_excluded_car_model_code SET NOT NULL;
ALTER TABLE dbo_bonus_excluded_car_model ALTER COLUMN created_by SET NOT NULL;
ALTER TABLE dbo_bonus_excluded_car_model ALTER COLUMN created_at SET NOT NULL;
ALTER TABLE dbo_bonus_excluded_car_model ALTER COLUMN changed_by SET NOT NULL;
ALTER TABLE dbo_bonus_excluded_car_model ALTER COLUMN changed_at SET NOT NULL;


CREATE INDEX idx_dbo_bonus_excluded_car_model_3 ON dbo_bonus_excluded_car_model (created_by);
CREATE INDEX idx_dbo_bonus_excluded_car_model_4 ON dbo_bonus_excluded_car_model (changed_by);

ALTER TABLE dbo_bonus_excluded_car_model ADD CONSTRAINT ak_dbo_bonus_excluded_car_model_2 UNIQUE (bonus_excluded_car_model_code);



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


ALTER TABLE dbo_bonus_excluded_car_model ADD CONSTRAINT rel_dbo_bonus_excluded_car_model_3 FOREIGN KEY (created_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dbo_bonus_excluded_car_model ADD CONSTRAINT rel_dbo_bonus_excluded_car_model_4 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dbo_bonus_excluded_customer ADD CONSTRAINT rel_dbo_bonus_excluded_customer_3 FOREIGN KEY (created_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dbo_bonus_excluded_customer ADD CONSTRAINT rel_dbo_bonus_excluded_customer_4 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

