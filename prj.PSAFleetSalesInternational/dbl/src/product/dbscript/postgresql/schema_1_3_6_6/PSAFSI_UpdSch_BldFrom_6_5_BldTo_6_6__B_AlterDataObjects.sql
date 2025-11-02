/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

CREATE SEQUENCE s_eca_external_cap_reference
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

ALTER TABLE eca_external_car_model_version ADD external_cap_reference_id Integer;
ALTER TABLE eca_external_car_model_version ADD external_cap_reference_effective_date Timestamp(3);

ALTER TABLE eca_external_car_model_version ADD CONSTRAINT check_eca_external_car_model_version_1 CHECK ((external_cap_reference_id is null and external_cap_reference_effective_date is null) or
(external_cap_reference_id is not null and external_cap_reference_effective_date is not null));

CREATE INDEX idx_eca_external_car_model_version_3 ON eca_external_car_model_version (external_cap_reference_id);


ALTER TABLE dpr_protocol_car_model ADD discount_type Character(1) CONSTRAINT discount_type_check CHECK (discount_type in ('N', 'O'));

ALTER TABLE dpr_protocol_car_model DROP CONSTRAINT check_dpr_protocol_car_model_3;

begin transaction;

update dpr_protocol_car_model
set discount_type = 'N'
where discount is not null;

commit;

ALTER TABLE dpr_protocol_car_model ADD CONSTRAINT check_dpr_protocol_car_model_3 CHECK ((discount is null and discount_type is null and dealer_rest_margin is null and dealer_rest_margin_amount is null) or
(discount is not null and discount_type is not null and (dealer_rest_margin is null or dealer_rest_margin_amount is null)));


ALTER TABLE dpr_protocol_car_model_trn ADD discount_type Character(1)
        CONSTRAINT discount_type_check CHECK (discount_type in ('N', 'O'));
		

ALTER TABLE dpr_protocol_request_car_model ADD current_discount_type Character(1)
        CONSTRAINT current_discount_type_check CHECK (current_discount_type in ('N', 'O'));

ALTER TABLE dpr_protocol_request_car_model ADD requested_discount_type Character(1)
        CONSTRAINT requested_discount_type_check CHECK (requested_discount_type in ('N', 'O'));

ALTER TABLE dpr_protocol_request_car_model DROP CONSTRAINT check_dpr_protocol_request_car_model_2;

ALTER TABLE dpr_protocol_request_car_model ADD CONSTRAINT check_dpr_protocol_request_car_model_2 CHECK ((state = 'N' and car_model_id is null and valid_since is null and valid_until is null and transform_type is null and requested_car_count is null and requested_discount is null and requested_discount_type is null and requested_dealer_rest_margin is null and requested_dealer_rest_margin_amount is null) or
(state in ('N', 'R') and valid_since is null and valid_until is null and transform_type is null and requested_car_count is null and requested_discount is null and requested_discount_type is null and requested_dealer_rest_margin is null and requested_dealer_rest_margin_amount is null and original_requested_car_count is not null and original_requested_discount is not null) or
(state <> 'N' and valid_since is not null and valid_until is not null and transform_type is not null and (requested_dealer_rest_margin is null or requested_dealer_rest_margin_amount is null)) );


ALTER TABLE dpr_protocol_car_model_history ADD discount_type Character(1)
        CONSTRAINT discount_type_check CHECK (discount_type in ('N', 'O'));

begin transaction;

update dpr_protocol_car_model_history
set discount_type = 'N'
where discount is not null;

commit;

ALTER TABLE dpr_protocol_car_model_history DROP CONSTRAINT check_dpr_protocol_car_model_history_3;

ALTER TABLE dpr_protocol_car_model_history ADD CONSTRAINT check_dpr_protocol_car_model_history_3 CHECK ((discount is null and discount_type is null and dealer_rest_margin is null and dealer_rest_margin_amount is null) or
(discount is not null and discount_type is not null and (dealer_rest_margin is null or dealer_rest_margin_amount is null)));


ALTER TABLE dpr_profitability_study ADD profitability_study_type Character(1) 
        CONSTRAINT profitability_study_type_check CHECK (profitability_study_type in ('H', 'M', 'A'));
ALTER TABLE dpr_profitability_study ADD calculated_at Timestamp(3);
ALTER TABLE dpr_profitability_study RENAME COLUMN estimated_rbcv_per_car TO estimated_rbcv_per_car_amount;
ALTER TABLE dpr_profitability_study ADD targeted_rbcv_amount Numeric(10,2);
ALTER TABLE dpr_profitability_study ADD buyback_provision_percentage Numeric(4,2);
ALTER TABLE dpr_profitability_study ADD buyback_provision_amount Numeric(10,2);

begin transaction;

update dpr_profitability_study
set profitability_study_type = 'H';

commit;

ALTER TABLE dpr_profitability_study ALTER COLUMN profitability_study_type SET NOT NULL;

ALTER TABLE dpr_profitability_study DROP CONSTRAINT check_dpr_profitability_study_1;

ALTER TABLE dpr_profitability_study ADD CONSTRAINT check_dpr_profitability_study_1 CHECK ((state in ('R', 'V') and profitability_study_code is not null and valid_since is not null and expired_at is null) or
(state in ('C', 'P') and profitability_study_code is null and valid_since is null and valid_until is null and calculated_at is null and annual_potential_car_count is null 
                     and estimated_rbcv_percentage is null and estimated_rbcv_per_car_amount is null and targeted_rbcv_amount is null  
                     and exchange_rate is null and currency_id is null and buyback_provision_percentage is null and buyback_provision_amount is null 
                     and  expired_at is not null));

ALTER TABLE dpr_profitability_study_car_model ADD other_subsidiary_bonus_percentage Numeric(5,2);


CREATE TABLE eca_external_cap_reference(
 external_cap_reference_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 cap_ident Character varying(30) NOT NULL,
 cap_code Character varying(30) NOT NULL,
 car_model_description Character varying(300) NOT NULL,
 manufacturer Character varying(50) NOT NULL,
 derivate_description Character varying(300),
 latest_car_model_year Character varying(300),
 import_date Timestamp(3) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_eca_external_cap_reference_1 ON eca_external_cap_reference (market_mandant_id)
;

ALTER TABLE eca_external_cap_reference ADD CONSTRAINT pk_eca_external_cap_reference PRIMARY KEY (external_cap_reference_id)
;

ALTER TABLE eca_external_cap_reference ADD CONSTRAINT ak_eca_external_cap_reference_1 UNIQUE (market_mandant_id,cap_ident,cap_code)
;

CREATE TRIGGER ti_eca_external_cap_reference
  BEFORE INSERT
  ON eca_external_cap_reference
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_eca_external_cap_reference
  BEFORE UPDATE
  ON eca_external_cap_reference
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


DROP VIEW v_protocol_car_model_for_grid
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


ALTER TABLE eca_external_cap_reference ADD CONSTRAINT rel_eca_external_cap_reference_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE eca_external_car_model_version ADD CONSTRAINT rel_eca_external_car_model_version_3 FOREIGN KEY (external_cap_reference_id) REFERENCES eca_external_cap_reference (external_cap_reference_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

