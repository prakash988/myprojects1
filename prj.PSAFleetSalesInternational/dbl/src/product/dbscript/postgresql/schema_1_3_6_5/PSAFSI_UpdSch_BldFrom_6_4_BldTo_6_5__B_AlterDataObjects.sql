/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_protocol_car_model_for_grid;
DROP VIEW v_protocol_request_car_model_for_grid;
DROP VIEW v_protocol_history_for_grid;
DROP VIEW v_protocol_car_model_option_for_grid;
DROP VIEW v_car_model_option_for_grid;


ALTER TABLE dpr_protocol_base_condition_car_model
  DROP COLUMN action_code
;

CREATE SEQUENCE s_eca_external_car_model_option_category
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_eca_external_car_model_option
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_eca_external_car_model_version_option
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

ALTER TABLE dpr_protocol_base_condition_car_model_bonus DROP COLUMN action_bonus;

ALTER TABLE dpr_protocol_base_condition_car_model_bonus ADD dealer_rest_margin Numeric(4,2);
ALTER TABLE dpr_protocol_base_condition_car_model_bonus ADD dealer_rest_margin_amount Numeric(10,2);

ALTER TABLE dpr_protocol_base_condition_car_model_bonus ADD CONSTRAINT check_dpr_protocol_base_condition_car_model_bonus_2 CHECK (dealer_rest_margin is null or dealer_rest_margin_amount is null);


ALTER TABLE eca_external_car_model_version ADD incomplete Boolean;

begin transaction;

update eca_external_car_model_version 
set incomplete = false;

commit;

ALTER TABLE eca_external_car_model_version ALTER COLUMN incomplete SET NOT NULL;


ALTER TABLE dpr_protocol_car_model ADD dealer_rest_margin Numeric(4,2);
ALTER TABLE dpr_protocol_car_model ADD dealer_rest_margin_amount Numeric(10,2);

ALTER TABLE dpr_protocol_car_model ADD CONSTRAINT check_dpr_protocol_car_model_3 CHECK ((discount is null and dealer_rest_margin is null and dealer_rest_margin_amount is null) or
(discount is not null and (dealer_rest_margin is null or dealer_rest_margin_amount is null)));


ALTER TABLE dpr_protocol_car_model_trn ADD dealer_rest_margin Numeric(4,2);
ALTER TABLE dpr_protocol_car_model_trn ADD dealer_rest_margin_amount Numeric(10,2);


ALTER TABLE dpr_protocol_request_car_model DROP CONSTRAINT check_dpr_protocol_request_car_model_2;
ALTER TABLE dpr_protocol_request_car_model DROP CONSTRAINT check_dpr_protocol_request_car_model_3;

ALTER TABLE dpr_protocol_request_car_model ADD current_dealer_rest_margin Numeric(4,2);
ALTER TABLE dpr_protocol_request_car_model ADD current_dealer_rest_margin_amount Numeric(10,2);
ALTER TABLE dpr_protocol_request_car_model ADD requested_dealer_rest_margin Numeric(4,2);
ALTER TABLE dpr_protocol_request_car_model ADD requested_dealer_rest_margin_amount Numeric(10,2);

ALTER TABLE dpr_protocol_request_car_model ADD CONSTRAINT check_dpr_protocol_request_car_model_2 CHECK ((state = 'N' and car_model_id is null and valid_since is null and valid_until is null and transform_type is null and requested_car_count is null and requested_discount is null and requested_dealer_rest_margin is null and requested_dealer_rest_margin_amount is null) or
(state in ('N', 'R') and valid_since is null and valid_until is null and transform_type is null and requested_car_count is null and requested_discount is null and requested_dealer_rest_margin is null and requested_dealer_rest_margin_amount is null and original_requested_car_count is not null and original_requested_discount is not null) or
(state <> 'N' and valid_since is not null and valid_until is not null and transform_type is not null and (requested_dealer_rest_margin is null or requested_dealer_rest_margin_amount is null)) );

ALTER TABLE dpr_protocol_request_car_model ADD CONSTRAINT check_dpr_protocol_request_car_model_3 CHECK ((is_car_model_option_data_changed = false and is_car_model_version_data_changed = false) or
(transform_type in ('N', 'D', 'O')));


ALTER TABLE dpr_protocol_car_model_history ADD dealer_rest_margin Numeric(4,2);
ALTER TABLE dpr_protocol_car_model_history ADD dealer_rest_margin_amount Numeric(10,2);

ALTER TABLE dpr_protocol_car_model_history ADD CONSTRAINT check_dpr_protocol_car_model_history_3 CHECK ((discount is null and dealer_rest_margin is null and dealer_rest_margin_amount is null) or
(discount is not null and (dealer_rest_margin is null or dealer_rest_margin_amount is null)));


ALTER TABLE dpr_profitability_study_car_model RENAME COLUMN estimated_rbcv_percentage TO estimated_rbcv_per_car_percentage;
ALTER TABLE dpr_profitability_study_car_model RENAME COLUMN estimated_rbcv_per_car TO estimated_rbcv_per_car_amount;

ALTER TABLE dpr_profitability_study_car_model ADD targeted_rbcv_per_car_amount Numeric(10,2);
ALTER TABLE dpr_profitability_study_car_model ADD f2m_rest_margin Numeric(4,2);
ALTER TABLE dpr_profitability_study_car_model ADD f2m_rest_margin_amount Numeric(10,2);
ALTER TABLE dpr_profitability_study_car_model ADD minimal_retention_in_months Integer;
ALTER TABLE dpr_profitability_study_car_model ADD maximal_mileage Integer;
ALTER TABLE dpr_profitability_study_car_model ADD residual_value Numeric(10,2);
ALTER TABLE dpr_profitability_study_car_model ADD specific_degradation Numeric(10,2);
ALTER TABLE dpr_profitability_study_car_model ADD originally_forecasted_price Numeric(10,2);
ALTER TABLE dpr_profitability_study_car_model ADD provision_percentage Numeric(4,2);
ALTER TABLE dpr_profitability_study_car_model ADD provision_amount Numeric(10,2);
ALTER TABLE dpr_profitability_study_car_model ADD subsiding_of_financing_rate Numeric(5,2);
ALTER TABLE dpr_profitability_study_car_model ADD service_contract_maintenance Character varying(100);
ALTER TABLE dpr_profitability_study_car_model ADD warranty_conditions Character varying(200);
ALTER TABLE dpr_profitability_study_car_model ADD other_subsidiary_bonus_amount Numeric(10,2);
ALTER TABLE dpr_profitability_study_car_model ADD performance_prime_percentage Numeric(5,2);
ALTER TABLE dpr_profitability_study_car_model ADD performance_prime_amount Numeric(10,2);
ALTER TABLE dpr_profitability_study_car_model ADD transportation_cost Numeric(10,2);
ALTER TABLE dpr_profitability_study_car_model ADD varied_price Numeric(10,2);
ALTER TABLE dpr_profitability_study_car_model ADD varied_price_discount Numeric(4,2);
ALTER TABLE dpr_profitability_study_car_model ADD varied_price_discount_amount Numeric(10,2);


CREATE TABLE eca_external_car_model_option_category(
 external_car_model_option_category_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 car_model_option_category_code Character varying(4) NOT NULL,
 car_model_option_category_name Character varying(300) NOT NULL,
 sort_order Integer NOT NULL,
 import_date Timestamp(3) NOT NULL,
 incomplete Boolean NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_eca_external_car_model_option_category_1 ON eca_external_car_model_option_category (market_mandant_id)
;

ALTER TABLE eca_external_car_model_option_category ADD CONSTRAINT pk_eca_external_car_model_option_category PRIMARY KEY (external_car_model_option_category_id)
;

ALTER TABLE eca_external_car_model_option_category ADD CONSTRAINT ak_eca_external_car_model_option_category_1 UNIQUE (market_mandant_id,car_model_option_category_code)
;

CREATE TRIGGER ti_eca_external_car_model_option_category
  BEFORE INSERT
  ON eca_external_car_model_option_category
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_eca_external_car_model_option_category
  BEFORE UPDATE
  ON eca_external_car_model_option_category
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE eca_external_car_model_option(
 external_car_model_option_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 external_car_model_option_category_id Integer,
 car_model_option_code Character varying(4) NOT NULL,
 car_model_option_name Character varying(300) NOT NULL,
 car_model_option_type Character(1) NOT NULL
        CONSTRAINT car_model_option_type_check CHECK (car_model_option_type in ('O', 'C', 'P')),
 sort_order Integer NOT NULL,
 import_date Timestamp(3) NOT NULL,
 is_imported_manually Boolean NOT NULL,
 incomplete Boolean NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_eca_external_car_model_option_2 ON eca_external_car_model_option (external_car_model_option_category_id)
;

CREATE INDEX idx_eca_external_car_model_option_1 ON eca_external_car_model_option (market_mandant_id)
;

ALTER TABLE eca_external_car_model_option ADD CONSTRAINT pk_eca_external_car_model_option PRIMARY KEY (external_car_model_option_id)
;

ALTER TABLE eca_external_car_model_option ADD CONSTRAINT ak_eca_external_car_model_option_1 UNIQUE (market_mandant_id,car_model_option_code)
;

CREATE TRIGGER ti_eca_external_car_model_option
  BEFORE INSERT
  ON eca_external_car_model_option
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_eca_external_car_model_option
  BEFORE UPDATE
  ON eca_external_car_model_option
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE eca_external_car_model_version_option(
 external_car_model_version_option_id Integer NOT NULL,
 external_car_model_version_id Integer NOT NULL,
 external_car_model_option_id Integer NOT NULL,
 valid_since Timestamp(3),
 valid_until Timestamp(3),
 minimal_price Numeric(10,2),
 maximal_price Numeric(10,2),
 state Character(1) NOT NULL
        CONSTRAINT car_model_attribute_state_check CHECK (state in ('0', '1', '2', '3')),
 is_significant Boolean NOT NULL,
 sort_order Integer NOT NULL,
 import_date Timestamp(3) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_eca_external_car_model_version_option_1 ON eca_external_car_model_version_option (external_car_model_version_id)
;

CREATE INDEX idx_eca_external_car_model_version_option_2 ON eca_external_car_model_version_option (external_car_model_option_id)
;

ALTER TABLE eca_external_car_model_version_option ADD CONSTRAINT pk_eca_external_car_model_version_option PRIMARY KEY (external_car_model_version_option_id)
;

ALTER TABLE eca_external_car_model_version_option ADD CONSTRAINT ak_eca_external_car_model_version_option_1 UNIQUE (external_car_model_version_id,external_car_model_option_id)
;

CREATE TRIGGER ti_eca_external_car_model_version_option
  BEFORE INSERT
  ON eca_external_car_model_version_option
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_eca_external_car_model_version_option
  BEFORE UPDATE
  ON eca_external_car_model_version_option
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


ALTER TABLE lca_car_model_option ADD external_car_model_option_id Integer;
ALTER TABLE lca_car_model_option RENAME COLUMN price TO minimal_price;
ALTER TABLE lca_car_model_option ADD maximal_price Numeric(10,2);

begin transaction;

insert into eca_external_car_model_option (
  external_car_model_option_id,
  market_mandant_id,
  external_car_model_option_category_id,
  car_model_option_code,
  car_model_option_name,
  car_model_option_type,
  sort_order,
  import_date,
  is_imported_manually,
  incomplete)
select  
  min(cmo.car_model_option_id),
  cm.market_mandant_id,
  null,
  cmo.car_model_option_code,
  cmo.car_model_option_name,
  cmo.car_model_option_type,
  1,
  '2022-01-14 12:00:00.000',
  false,
  false
from lca_car_model_option cmo
     join lca_car_model cm on (cm.car_model_id = cmo.car_model_id)
group by
  cm.market_mandant_id,
  cmo.car_model_option_code,
  cmo.car_model_option_name,
  cmo.car_model_option_type;

update lca_car_model_option cmo
set external_car_model_option_id = (select ecmo.external_car_model_option_id 
									from eca_external_car_model_option ecmo   
								    where ecmo.car_model_option_code = cmo.car_model_option_code and ecmo.market_mandant_id = cm.market_mandant_id)
from lca_car_model cm
where cm.car_model_id = cmo.car_model_id;

commit;


ALTER TABLE lca_car_model_option ALTER COLUMN external_car_model_option_id SET NOT NULL;
ALTER TABLE lca_car_model_option DROP COLUMN car_model_option_code;
ALTER TABLE lca_car_model_option DROP COLUMN car_model_option_name;
ALTER TABLE lca_car_model_option DROP COLUMN car_model_option_type;

CREATE UNIQUE INDEX uidx_lca_car_model_option_1 ON lca_car_model_option (car_model_id,external_car_model_option_id)
WHERE car_model_id is not null;

CREATE UNIQUE INDEX uidx_lca_car_model_option_3 ON lca_car_model_option (car_model_trn_id,external_car_model_option_id)
WHERE car_model_trn_id is not null;

CREATE INDEX idx_lca_car_model_option_3 ON lca_car_model_option (external_car_model_option_id)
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
  pscm.discount_type as discount_type,   
  pcm.discount as discount,           
  pscm.discount_amount as discount_amount, 
  pcm.dealer_rest_margin as dealer_rest_margin, 
  pcm.dealer_rest_margin_amount as dealer_rest_margin_amount, 
  case when pcm.profitability_study_car_model_id is not null then true else false end as is_profitability_study_car_model,
  pscm.estimated_rbcv_per_car_percentage as estimated_rbcv_per_car_percentage,  
  pscm.estimated_rbcv_per_car_amount as estimated_rbcv_per_car_amount,
  psc.currency_symbol as currency_symbol,    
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
  pscm.discount_type as requested_discount_type, 
  prcm.requested_discount as requested_discount,
  pscm.discount_amount as requested_discount_amount, 
  npbccmb.dependent_value_from as default_discount,    
  prcm.requested_dealer_rest_margin as requested_dealer_rest_margin,
  prcm.requested_dealer_rest_margin_amount as requested_dealer_rest_margin_amount,   
  pscm.estimated_rbcv_per_car_percentage as estimated_rbcv_per_car_percentage,  
  pscm.estimated_rbcv_per_car_amount as estimated_rbcv_per_car_amount,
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
   ph.minimal_retention_in_months as minimal_retention_in_months, 
   ph.maximal_mileage as maximal_mileage, 
   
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
   
   null::integer as customer_id,
   null as customer_national_ident,
   null as customer_legal_name,
   null::timestamp as protocol_leaser_valid_since,
   null::timestamp as protocol_leaser_valid_until,
   
   false as is_deleted   
  
from dpr_protocol_history ph
     join dsy_user chu on (chu.user_id = ph.changed_by)
     left outer join dsy_user pou on (pou.user_id = coalesce(ph.protocol_owner_user_id, resolveProtocolOwnerUserId(ph.kam_district_id, ph.sales_area_id)))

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
   ph.minimal_retention_in_months as minimal_retention_in_months, 
   ph.maximal_mileage as maximal_mileage, 
   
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
   
   pcmh.is_deleted as is_deleted   
  
from dpr_protocol_car_model_history pcmh
     join dpr_protocol_history ph on (ph.protocol_history_id = pcmh.protocol_history_id)
     join dsy_user chu on (chu.user_id = pcmh.changed_by)
     left outer join dsy_user pou on (pou.user_id = coalesce(ph.protocol_owner_user_id, resolveProtocolOwnerUserId(ph.kam_district_id, ph.sales_area_id)))
     left outer join dpr_protocol_request_car_model prcm on (prcm.protocol_request_car_model_id = pcmh.protocol_request_car_model_id)
     left outer join dpr_protocol_request pr on (pr.protocol_request_id = coalesce(prcm.protocol_request_id, pcmh.deleted_in_protocol_request_id))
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
   ph.minimal_retention_in_months as minimal_retention_in_months, 
   ph.maximal_mileage as maximal_mileage, 
   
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
   ph.minimal_retention_in_months as minimal_retention_in_months, 
   ph.maximal_mileage as maximal_mileage, 
   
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
   
   plh.is_deleted as is_deleted   
  
from dpr_protocol_leaser_history plh
     join dpr_protocol_history ph on (ph.protocol_history_id = plh.protocol_history_id)
     join dsy_user chu on (chu.user_id = plh.changed_by)
     left outer join dsy_user pou on (pou.user_id = coalesce(ph.protocol_owner_user_id, resolveProtocolOwnerUserId(ph.kam_district_id, ph.sales_area_id)))
     join dcu_customer c on (c.customer_id = plh.customer_id)     

;


CREATE VIEW v_car_model_option_for_grid
 AS
select
  cmo.car_model_option_id as car_model_option_id,   
  cmo.car_model_id as car_model_id,
  cmo.car_model_trn_id as car_model_trn_id,
  ecmo.car_model_option_code as car_model_option_code, 
  ecmo.car_model_option_name as car_model_option_name, 
  ecmo.car_model_option_type as car_model_option_type,
  ecmoc.car_model_option_category_name as car_model_option_category_name,
  cmo.valid_since as valid_since, 
  cmo.valid_until as valid_until, 
  cmo.minimal_price as minimal_price,
  cmo.maximal_price as maximal_price,
  cmo.sort_order as sort_order
  
from lca_car_model_option cmo
     join eca_external_car_model_option ecmo on (ecmo.external_car_model_option_id = cmo.external_car_model_option_id)
     left outer join eca_external_car_model_option_category ecmoc on (ecmoc.external_car_model_option_category_id = ecmo.external_car_model_option_category_id)  
;

CREATE VIEW v_protocol_car_model_option_for_grid
 AS
select
  pcmo.protocol_car_model_option_id as protocol_car_model_option_id,
  pcmo.protocol_car_model_id as protocol_car_model_id,   
  cmo.car_model_option_id as car_model_option_id, 
  cmo.car_model_option_code as car_model_option_code, 
  cmo.car_model_option_name as car_model_option_name, 
  cmo.car_model_option_type as car_model_option_type,
  cmo.car_model_option_category_name as car_model_option_category_name,
  cmo.valid_since as valid_since,
  cmo.valid_until as valid_until,
  cmo.minimal_price as minimal_price,
  cmo.maximal_price as maximal_price,
  pcmo.discount as discount, 
  pcmo.discount_amount as discount_amount,
  pcmo.change_date as protocol_car_model_option_change_date    
  
from dpr_protocol_car_model_option pcmo
     join v_car_model_option_for_grid cmo on (cmo.car_model_option_id = pcmo.car_model_option_id)
;


ALTER TABLE eca_external_car_model_option_category ADD CONSTRAINT rel_eca_external_car_model_option_category_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE eca_external_car_model_option ADD CONSTRAINT rel_eca_external_car_model_option_2 FOREIGN KEY (external_car_model_option_category_id) REFERENCES eca_external_car_model_option_category (external_car_model_option_category_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE eca_external_car_model_version_option ADD CONSTRAINT rel_eca_external_car_model_version_option_1 FOREIGN KEY (external_car_model_version_id) REFERENCES eca_external_car_model_version (external_car_model_version_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE eca_external_car_model_version_option ADD CONSTRAINT rel_eca_external_car_model_version_option_2 FOREIGN KEY (external_car_model_option_id) REFERENCES eca_external_car_model_option (external_car_model_option_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE eca_external_car_model_option ADD CONSTRAINT rel_eca_external_car_model_option_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE lca_car_model_option ADD CONSTRAINT rel_lca_car_model_option_3 FOREIGN KEY (external_car_model_option_id) REFERENCES eca_external_car_model_option (external_car_model_option_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

