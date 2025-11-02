/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/

DROP SEQUENCE s_lsy_financing_provider;


CREATE SEQUENCE s_dpr_profitability_study
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_profitability_study_car_model
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;



ALTER TABLE dpr_protocol ADD current_profitability_study_id Integer;

CREATE INDEX idx_dpr_protocol_10 ON dpr_protocol (current_profitability_study_id);



ALTER TABLE dpr_protocol_car_model ADD profitability_study_car_model_id Integer;

CREATE INDEX idx_dpr_protocol_car_model_4 ON dpr_protocol_car_model (profitability_study_car_model_id);



ALTER TABLE dpr_protocol_request ADD current_profitability_study_id Integer;

CREATE INDEX idx_dpr_protocol_request_7 ON dpr_protocol_request (current_profitability_study_id);


ALTER TABLE dpr_protocol_request_car_model ADD profitability_study_car_model_id Integer;

CREATE INDEX idx_dpr_protocol_request_car_model_5 ON dpr_protocol_request_car_model (profitability_study_car_model_id);

CREATE TABLE dpr_profitability_study(
 profitability_study_id Integer NOT NULL,
 protocol_id Integer NOT NULL,
 protocol_request_id Integer,
 profitability_study_code Character varying(30),
 state Character(1) NOT NULL
        CONSTRAINT profitability_study_state_check CHECK (state in ('C', 'P', 'R', 'V')),
 is_historical_protocol_profitability_study Boolean NOT NULL,
 valid_since Timestamp(3),
 valid_until Timestamp(3),
 annual_potential_car_count Integer,
 estimated_rbcv_percentage Numeric(5,2),
 estimated_rbcv_per_car Numeric(10,2),
 exchange_rate Numeric(10,2),
 currency_id Integer,
 is_volume_bonus_considered Boolean NOT NULL,
 is_special_bonus_considered Boolean NOT NULL,
 is_range_bonus_considered Boolean NOT NULL,
 created_by Integer NOT NULL,
 created_at Timestamp(3) NOT NULL,
 changed_by Integer NOT NULL,
 changed_at Timestamp(3) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dpr_profitability_study_1 CHECK ((state in ('R', 'V') and profitability_study_code is not null and valid_since is not null) or
(state in ('C', 'P') and profitability_study_code is null and valid_since is null and valid_until is null and annual_potential_car_count is null 
                     and estimated_rbcv_percentage is null and estimated_rbcv_per_car is null and exchange_rate is null and currency_id is null)),
  CONSTRAINT check_dpr_profitability_study_2 CHECK (is_historical_protocol_profitability_study = false or state in ('R', 'V'))
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_profitability_study_1 ON dpr_profitability_study (protocol_id)
;

CREATE INDEX idx_dpr_profitability_study_2 ON dpr_profitability_study (currency_id)
;

CREATE INDEX idx_dpr_profitability_study_3 ON dpr_profitability_study (protocol_request_id)
;

CREATE INDEX idx_dpr_profitability_study_4 ON dpr_profitability_study (created_by)
;

CREATE INDEX idx_dpr_profitability_study_5 ON dpr_profitability_study (changed_by)
;

ALTER TABLE dpr_profitability_study ADD CONSTRAINT pk_dpr_profitability_study PRIMARY KEY (profitability_study_id)
;

CREATE TRIGGER ti_dpr_profitability_study
  BEFORE INSERT
  ON dpr_profitability_study
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_profitability_study
  BEFORE UPDATE
  ON dpr_profitability_study
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_profitability_study_car_model(
 profitability_study_car_model_id Integer NOT NULL,
 profitability_study_id Integer NOT NULL,
 car_model_id Integer NOT NULL,
 car_count Integer,
 discount_type Character(1)
        CONSTRAINT discount_type_check CHECK (discount_type in ('N', 'O')),
 discount Numeric(4,2),
 discount_amount Numeric(10,2),
 estimated_rbcv_percentage Numeric(5,2),
 estimated_rbcv_per_car Numeric(10,2),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_profitability_study_car_model_1 ON dpr_profitability_study_car_model (profitability_study_id)
;

CREATE INDEX idx_dpr_profitability_study_car_model_2 ON dpr_profitability_study_car_model (car_model_id)
;

ALTER TABLE dpr_profitability_study_car_model ADD CONSTRAINT pk_dpr_profitability_study_car_model PRIMARY KEY (profitability_study_car_model_id)
;

CREATE TRIGGER ti_dpr_profitability_study_car_model
  BEFORE INSERT
  ON dpr_profitability_study_car_model
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_profitability_study_car_model
  BEFORE UPDATE
  ON dpr_profitability_study_car_model
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


DROP VIEW v_protocol_car_model_for_grid;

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
  pscm.discount_type as discount_type,   
  pcm.discount as discount,           
  pscm.discount_amount as discount_amount,
  pscm.estimated_rbcv_percentage as estimated_rbcv_percentage,  
  pscm.estimated_rbcv_per_car as estimated_rbcv_per_car,  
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
where pcm.is_deleted = false;



DROP VIEW v_protocol_request_car_model_for_grid;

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
     left outer join dpr_protocol_base_condition_car_model npbccm on (npbccm.protocol_base_condition_id = pr.protocol_base_condition_id and npbccm.car_model_id = cm.car_model_id)
     left outer join dpr_protocol_base_condition_car_model_bonus npbccmb on (npbccmb.protocol_base_condition_car_model_id = npbccm.protocol_base_condition_car_model_id and npbccmb.is_default = true)
     left outer join dpr_profitability_study_car_model pscm on (pscm.profitability_study_car_model_id = prcm.profitability_study_car_model_id)   
;




ALTER TABLE dpr_profitability_study_car_model ADD CONSTRAINT rel_dpr_profitability_study_car_model_1 FOREIGN KEY (profitability_study_id) REFERENCES dpr_profitability_study (profitability_study_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_profitability_study ADD CONSTRAINT rel_dpr_profitability_study_1 FOREIGN KEY (protocol_id) REFERENCES dpr_protocol (protocol_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_profitability_study ADD CONSTRAINT rel_dpr_profitability_study_2 FOREIGN KEY (currency_id) REFERENCES lsy_currency (currency_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_profitability_study_car_model ADD CONSTRAINT rel_dpr_profitability_study_car_model_2 FOREIGN KEY (car_model_id) REFERENCES lca_car_model (car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_profitability_study ADD CONSTRAINT rel_dpr_profitability_study_3 FOREIGN KEY (protocol_request_id) REFERENCES dpr_protocol_request (protocol_request_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_request ADD CONSTRAINT rel_dpr_protocol_request_7 FOREIGN KEY (current_profitability_study_id) REFERENCES dpr_profitability_study (profitability_study_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol ADD CONSTRAINT rel_dpr_protocol_10 FOREIGN KEY (current_profitability_study_id) REFERENCES dpr_profitability_study (profitability_study_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_request_car_model ADD CONSTRAINT rel_dpr_protocol_request_car_model_5 FOREIGN KEY (profitability_study_car_model_id) REFERENCES dpr_profitability_study_car_model (profitability_study_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_car_model ADD CONSTRAINT rel_dpr_protocol_car_model_4 FOREIGN KEY (profitability_study_car_model_id) REFERENCES dpr_profitability_study_car_model (profitability_study_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_profitability_study ADD CONSTRAINT rel_dpr_profitability_study_4 FOREIGN KEY (created_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_profitability_study ADD CONSTRAINT rel_dpr_profitability_study_5 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
