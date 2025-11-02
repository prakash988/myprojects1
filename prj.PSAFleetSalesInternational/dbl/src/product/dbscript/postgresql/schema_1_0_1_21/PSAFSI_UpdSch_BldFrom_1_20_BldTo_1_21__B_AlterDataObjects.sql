/*
  Alter database objects

  (c) 2020 Baader Computer, Roman Kunovsky

*/


ALTER TABLE dpr_protocol_request RENAME COLUMN chnaged_by TO changed_at;

ALTER TABLE dpr_protocol_type
  DROP COLUMN protocol_usage_type,
  DROP COLUMN for_mandant_customer,
  DROP COLUMN for_non_mandant_customer,
  DROP COLUMN action_code_supported,
  DROP COLUMN action_bonus_supported,
  DROP COLUMN is_not_used_car_models_allowed_per_default,
  DROP COLUMN is_default_discount_recommended_per_default,
  DROP COLUMN is_same_dealer_number_for_customer_supported,
  DROP COLUMN is_same_contract_conditions_for_contract_supported,
  DROP COLUMN new_customer_contract_minimal_customer_total_vehicle_count
;

ALTER TABLE ONLY dsy_system_configuration DROP CONSTRAINT check_dsy_system_configuration_1;

ALTER TABLE dsy_system_configuration RENAME COLUMN usage_of_expired_customer_contract_in_days TO usage_of_expired_protocol_in_days;

ALTER TABLE dsy_system_configuration
  DROP COLUMN max_diff_between_application_and_sales_contract_date_in_days,
  DROP COLUMN max_diff_between_application_and_sales_contract_date_warning,
  DROP COLUMN max_diff_between_new_application_and_missing_ext_car_in_days,
  DROP COLUMN min_diff_between_ext_car_first_reg_date_and_app_exp_in_days,
  DROP COLUMN advertising_subsidy_export_since,
  DROP COLUMN profleets_contract_export_since,
  DROP COLUMN profleets_application_export_since,
  DROP COLUMN customer_contract_period_split_required_since,
  DROP COLUMN last_dialog_import_at;

DROP FUNCTION resolveCarBonusApplicationFaults( Integer);
DROP FUNCTION resolveUserSalesAreas( Integer,  character varying(30));
DROP FUNCTION resolveDealerActivity( character varying(30));

CREATE SEQUENCE s_epr_external_protocol_car_model
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_epr_external_protocol_car_model_log
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


ALTER TABLE dsy_system_configuration ADD imported_car_model_set_name Character varying(100);

begin transaction;

update dsy_system_configuration
set imported_car_model_set_name = 'LCDV14-Models';

commit;

ALTER TABLE dsy_system_configuration ALTER COLUMN imported_car_model_set_name SET NOT NULL;

ALTER TABLE dpr_protocol_base_condition
  DROP COLUMN is_not_used_car_models_allowed,
  DROP COLUMN is_car_count_required,
  DROP COLUMN is_default_bonus_shown,
  DROP COLUMN is_default_discount_recommended,
  DROP COLUMN recommended_maximal_car_count;

ALTER TABLE dpr_protocol_base_condition ADD is_prepared Boolean;

begin transaction;

update dpr_protocol_base_condition
set is_prepared = case when (exists (select 1 from dpr_protocol_base_condition_car_model where dpr_protocol_base_condition_car_model.protocol_base_condition_id =  dpr_protocol_base_condition.protocol_base_condition_id)) then true else false end;

commit;

ALTER TABLE dpr_protocol_base_condition ALTER COLUMN is_prepared SET NOT NULL;


ALTER TABLE dpr_protocol_number_sequence ADD next_protocol_car_model_number Integer;

begin transaction;

update dpr_protocol_number_sequence
set next_protocol_car_model_number = 1;

commit;

ALTER TABLE dpr_protocol_number_sequence ALTER COLUMN next_protocol_car_model_number SET NOT NULL;


ALTER TABLE dpr_protocol_car_model ADD protocol_car_model_code Character varying(30);

begin transaction;

update dpr_protocol_car_model
set protocol_car_model_code = protocol_car_model_id::text;

commit;

ALTER TABLE dpr_protocol_car_model ALTER COLUMN protocol_car_model_code SET NOT NULL;

ALTER TABLE dpr_protocol_car_model ADD CONSTRAINT ak_dpr_protocol_car_model_1 UNIQUE (protocol_car_model_code);


begin transaction;

delete from dpr_protocol_car_model_trn;
delete from lca_car_model_trn;
delete from dpr_protocol_trn;
delete from dsy_transaction;

commit;

ALTER TABLE dpr_protocol_car_model_trn ADD protocol_car_model_code Character varying(30);

ALTER TABLE dpr_protocol_car_model_trn DROP CONSTRAINT check_dpr_protocol_car_model_trn_1;
ALTER TABLE dpr_protocol_car_model_trn ADD CONSTRAINT check_dpr_protocol_car_model_trn_1 CHECK (((protocol_id is not null) and (protocol_base_condition_car_model_id is not null or car_model_trn_id is not null) and (protocol_car_model_id is null) and (protocol_car_model_code is not null)) or
((protocol_id is null) and (protocol_base_condition_car_model_id is null) and (protocol_car_model_id is not null) and (protocol_car_model_code is null)));


ALTER TABLE dpr_protocol_trn ADD is_new_protocol Boolean NOT NULL;


CREATE TABLE epr_external_protocol_car_model(
 external_protocol_car_model_id Integer NOT NULL,
 external_system_id Integer NOT NULL,
 protocol_car_model_id Integer NOT NULL,
 external_data_ident Character varying(30),
 external_data_changed_at Timestamp(3),
 is_export_required Boolean NOT NULL,
 last_external_export_log_id Integer,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE UNIQUE INDEX uidx_epr_external_protocol_car_model_1 ON epr_external_protocol_car_model (external_system_id,external_data_ident)
WHERE external_data_ident is not null
;

CREATE INDEX idx_epr_external_protocol_car_model_1 ON epr_external_protocol_car_model (external_system_id)
;

CREATE INDEX idx_epr_external_protocol_car_model_2 ON epr_external_protocol_car_model (protocol_car_model_id)
;

CREATE INDEX idx_epr_external_protocol_car_model_3 ON epr_external_protocol_car_model (last_external_export_log_id)
;

ALTER TABLE epr_external_protocol_car_model ADD CONSTRAINT pk_epr_external_protocol_car_model PRIMARY KEY (external_protocol_car_model_id)
;

ALTER TABLE epr_external_protocol_car_model ADD CONSTRAINT ak_epr_external_protocol_car_model_1 UNIQUE (external_system_id,protocol_car_model_id)
;

CREATE TRIGGER ti_epr_external_protocol_car_model
  BEFORE INSERT
  ON epr_external_protocol_car_model
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_epr_external_protocol_car_model
  BEFORE UPDATE
  ON epr_external_protocol_car_model
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE epr_external_protocol_car_model_log(
 external_protocol_car_model_log_id Integer NOT NULL,
 external_system_log_id Integer NOT NULL,
 external_protocol_car_model_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_epr_external_protocol_car_model_log_1 ON epr_external_protocol_car_model_log (external_system_log_id)
;

CREATE INDEX idx_epr_external_protocol_car_model_log_2 ON epr_external_protocol_car_model_log (external_protocol_car_model_id)
;

ALTER TABLE epr_external_protocol_car_model_log ADD CONSTRAINT pk_epr_external_protocol_car_model_log PRIMARY KEY (external_protocol_car_model_log_id)
;

ALTER TABLE epr_external_protocol_car_model_log ADD CONSTRAINT ak_epr_external_protocol_car_model_log_1 UNIQUE (external_system_log_id,external_protocol_car_model_id)
;

CREATE TRIGGER ti_epr_external_protocol_car_model_log
  BEFORE INSERT
  ON epr_external_protocol_car_model_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_epr_external_protocol_car_model_log
  BEFORE UPDATE
  ON epr_external_protocol_car_model_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

DROP VIEW v_protocol_base_condition_for_grid;

DROP FUNCTION resolveProtocolBaseConditionLifecycleState( timestamp without time zone,  timestamp without time zone,  bigint);

CREATE FUNCTION resolveProtocolBaseConditionLifecycleState(aValidSince timestamp without time zone,
aValidUntil timestamp without time zone,
aIsPrepared boolean)
RETURNS Character(1)
 LANGUAGE plpgsql
 VOLATILE
AS
$$
begin
  if (aIsPrepared is null or aIsPrepared = false) then
    return 'C'; 
  end if;
 
  return resolveDataLifecycleState(aValidSince, aValidUntil, true);
end;
$$
;

CREATE VIEW v_protocol_base_condition_for_grid
 AS
select 
  pbc.protocol_base_condition_id as protocol_base_condition_id,
  mm.market_id as market_id,
  mm.mandant_id as mandant_id,
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,        
  pbc.protocol_base_condition_code as protocol_base_condition_code,
  pbc.protocol_base_condition_name as protocol_base_condition_name,
  pt.protocol_type_name as protocol_type_name,    
  pt.protocol_level as protocol_level,
  pt.protocol_sales_type as protocol_sales_type,
  cms.car_model_set_id as car_model_set_id,
  cms.car_model_set_code as car_model_set_code,
  cms.car_model_set_name as car_model_set_name,
  (select string_agg(pc.promo_code, ', ') from dpr_protocol_base_condition_promo_code pbcpc join dpr_promo_code pc on (pc.promo_code_id = pbcpc.promo_code_id) where pbcpc.protocol_base_condition_id = pbc.protocol_base_condition_id and pbcpc.is_default = true) as default_promo_codes, 
  (select string_agg(pc.promo_code, ', ') from dpr_protocol_base_condition_promo_code pbcpc join dpr_promo_code pc on (pc.promo_code_id = pbcpc.promo_code_id) where pbcpc.protocol_base_condition_id = pbc.protocol_base_condition_id and pbcpc.is_default = false) as available_promo_codes, 
  pbc.valid_since as valid_since,
  pbc.valid_until as valid_until,
  resolveProtocolBaseConditionLifecycleState(pbc.valid_since, pbc.valid_until, pbc.is_prepared) as state,
  (select count(*) from dpr_protocol_base_condition_car_model pbccm where pbccm.protocol_base_condition_id = pbc.protocol_base_condition_id and pbccm.contract_period_id is null and pbccm.protocol_id is null) as car_model_count,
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
  pcm.discount as discount,
  pcm.car_model_comment as car_model_comment,
  pcm.premium_comment as premium_comment,    
  0 as request_count,  
  pcm.change_date as protocol_car_model_change_date                        

from dpr_protocol_car_model pcm
     join dpr_protocol_base_condition_car_model pbccm on (pbccm.protocol_base_condition_car_model_id = pcm.protocol_base_condition_car_model_id)
     join lca_car_model cm on (cm.car_model_id = pbccm.car_model_id)
;


ALTER TABLE epr_external_protocol_car_model_log ADD CONSTRAINT rel_epr_external_protocol_car_model_log_2 FOREIGN KEY (external_protocol_car_model_id) REFERENCES epr_external_protocol_car_model (external_protocol_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE epr_external_protocol_car_model ADD CONSTRAINT rel_epr_external_protocol_car_model_3 FOREIGN KEY (last_external_export_log_id) REFERENCES epr_external_protocol_car_model_log (external_protocol_car_model_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE epr_external_protocol_car_model_log ADD CONSTRAINT rel_epr_external_protocol_car_model_log_1 FOREIGN KEY (external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE epr_external_protocol_car_model ADD CONSTRAINT rel_epr_external_protocol_car_model_1 FOREIGN KEY (external_system_id) REFERENCES lsy_external_system (external_system_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE epr_external_protocol_car_model ADD CONSTRAINT rel_epr_external_protocol_car_model_2 FOREIGN KEY (protocol_car_model_id) REFERENCES dpr_protocol_car_model (protocol_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
