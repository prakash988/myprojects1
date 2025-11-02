/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dpr_protocol_base_condition_car_model DROP CONSTRAINT rel_dpr_protocol_base_condition_car_model_4;
ALTER TABLE dpr_protocol_base_condition_car_model DROP CONSTRAINT rel_dpr_protocol_base_condition_car_model_3;

ALTER TABLE dcu_contract_special_bonus DROP CONSTRAINT rel_dcu_contract_special_bonus_2;
ALTER TABLE dcu_contract_special_bonus DROP CONSTRAINT rel_dcu_contract_special_bonus_1;

ALTER TABLE dcu_contract_employee_certificate DROP CONSTRAINT rel_dcu_contract_employee_certificate_2;
ALTER TABLE dcu_contract_employee_certificate DROP CONSTRAINT rel_dcu_contract_employee_certificate_1;

ALTER TABLE dcu_contract_car_model_bonus_advertising_subsidy DROP CONSTRAINT rel_dcu_contract_car_model_bonus_advertising_subsidy_2;
ALTER TABLE dcu_contract_car_model_bonus_advertising_subsidy DROP CONSTRAINT rel_dcu_contract_car_model_bonus_advertising_subsidy_1;

ALTER TABLE dcu_contract_advertising_subsidy DROP CONSTRAINT rel_dcu_contract_advertising_subsidy_1;

ALTER TABLE dcu_customer_dealer_access DROP CONSTRAINT rel_dcu_customer_dealer_access_2;
ALTER TABLE dcu_customer_dealer_access DROP CONSTRAINT rel_dcu_customer_dealer_access_1;

ALTER TABLE dcu_contract_car_model_bonus DROP CONSTRAINT rel_dcu_contract_car_model_bonus_2;
ALTER TABLE dcu_contract_car_model_bonus DROP CONSTRAINT rel_dcu_contract_car_model_bonus_1;

ALTER TABLE dcu_contract_period DROP CONSTRAINT rel_dcu_contract_period_2;
ALTER TABLE dcu_contract_period DROP CONSTRAINT rel_dcu_contract_period_1;

ALTER TABLE dcu_contract_history DROP CONSTRAINT rel_dcu_contract_history_4;
ALTER TABLE dcu_contract_history DROP CONSTRAINT rel_dcu_contract_history_2;
ALTER TABLE dcu_contract_history DROP CONSTRAINT rel_dcu_contract_history_1;

ALTER TABLE dcu_contract DROP CONSTRAINT rel_dcu_contract_4;
ALTER TABLE dcu_contract DROP CONSTRAINT rel_dcu_contract_3;
ALTER TABLE dcu_contract DROP CONSTRAINT rel_dcu_contract_2;
ALTER TABLE dcu_contract DROP CONSTRAINT rel_dcu_contract_1;

ALTER TABLE dcu_contract_history DROP CONSTRAINT rel_dcu_contract_history_3;

ALTER TABLE dcu_customer DROP CONSTRAINT rel_dcu_customer_13;
ALTER TABLE dcu_customer DROP CONSTRAINT rel_dcu_customer_12;
ALTER TABLE dcu_customer DROP CONSTRAINT rel_dcu_customer_9;
ALTER TABLE dcu_customer DROP CONSTRAINT rel_lcu_customer_8;

DROP VIEW v_customer_performance_for_grid;
DROP VIEW v_contract_employee_certificate_for_grid;
DROP VIEW v_contract_for_grid;


DROP TRIGGER tu_dcu_contract_special_bonus ON dcu_contract_special_bonus;
DROP TRIGGER ti_dcu_contract_special_bonus ON dcu_contract_special_bonus;

DROP INDEX idx_dcu_contract_special_bonus_2;
DROP INDEX idx_dcu_contract_special_bonus_1;

ALTER TABLE dcu_contract_special_bonus DROP CONSTRAINT ak_dcu_contract_special_bonus_1;
ALTER TABLE dcu_contract_special_bonus DROP CONSTRAINT pk_dcu_contract_special_bonus;

DROP TABLE dcu_contract_special_bonus;

DROP TRIGGER tu_dcu_contract_employee_certificate ON dcu_contract_employee_certificate;
DROP TRIGGER ti_dcu_contract_employee_certificate ON dcu_contract_employee_certificate;

DROP INDEX idx_dcu_contract_employee_certificate_2;
DROP INDEX idx_dcu_contract_employee_certificate_1;

ALTER TABLE dcu_contract_employee_certificate DROP CONSTRAINT pk_dcu_contract_employee_certificate;

DROP TABLE dcu_contract_employee_certificate;

DROP TRIGGER tu_dcu_contract_car_model_bonus_advertising_subsidy ON dcu_contract_car_model_bonus_advertising_subsidy;
DROP TRIGGER ti_dcu_contract_car_model_bonus_advertising_subsidy ON dcu_contract_car_model_bonus_advertising_subsidy;

DROP INDEX idx_dcu_contract_car_model_bonus_advertising_subsidy_2;
DROP INDEX idx_dcu_contract_car_model_bonus_advertising_subsidy_1;

ALTER TABLE dcu_contract_car_model_bonus_advertising_subsidy DROP CONSTRAINT ak_dcu_contract_car_model_bonus_advertising_subsidy;
ALTER TABLE dcu_contract_car_model_bonus_advertising_subsidy DROP CONSTRAINT pk_dcu_contract_car_model_bonus_advertising_subsidy;

DROP TABLE dcu_contract_car_model_bonus_advertising_subsidy;

ALTER TABLE ONLY dcu_contract_advertising_subsidy DROP CONSTRAINT check_dcu_contract_advertising_subsidy_1;

DROP TRIGGER tu_dcu_contract_advertising_subsidy ON dcu_contract_advertising_subsidy;
DROP TRIGGER ti_dcu_contract_advertising_subsidy ON dcu_contract_advertising_subsidy;

DROP INDEX idx_dcu_contract_advertising_subsidy_1;

ALTER TABLE dcu_contract_advertising_subsidy DROP CONSTRAINT ak_dcu_contract_advertising_subsidy_1;
ALTER TABLE dcu_contract_advertising_subsidy DROP CONSTRAINT pk_dcu_contract_advertising_subsidy;

DROP TABLE dcu_contract_advertising_subsidy;

DROP TRIGGER tu_dcu_customer_dealer_access ON dcu_customer_dealer_access;
DROP TRIGGER ti_dcu_customer_dealer_access ON dcu_customer_dealer_access;

DROP INDEX idx_dcu_customer_dealer_access_2;
DROP INDEX idx_dcu_customer_dealer_access_1;

ALTER TABLE dcu_customer_dealer_access DROP CONSTRAINT ak_dcu_customer_dealer_access_1;
ALTER TABLE dcu_customer_dealer_access DROP CONSTRAINT pk_dcu_customer_dealer_access;

DROP TABLE dcu_customer_dealer_access;

DROP TRIGGER tu_dcu_contract_car_model_bonus ON dcu_contract_car_model_bonus;
DROP TRIGGER ti_dcu_contract_car_model_bonus ON dcu_contract_car_model_bonus;

DROP INDEX idx_dcu_contract_car_model_bonus_2;
DROP INDEX idx_dcu_contract_car_model_bonus_1;

ALTER TABLE dcu_contract_car_model_bonus DROP CONSTRAINT ak_dcu_contract_car_model_bonus_1;
ALTER TABLE dcu_contract_car_model_bonus DROP CONSTRAINT pk_dcu_contract_car_model_bonus;

DROP TABLE dcu_contract_car_model_bonus;

DROP TRIGGER tu_dcu_contract_period ON dcu_contract_period;
DROP TRIGGER ti_dcu_contract_period ON dcu_contract_period;

DROP INDEX idx_dcu_contract_period_2;
DROP INDEX idx_dcu_contract_period_1;

ALTER TABLE dcu_contract_period DROP CONSTRAINT ak_dcu_contract_period_2;
ALTER TABLE dcu_contract_period DROP CONSTRAINT ak_dcu_contract_period_1;
ALTER TABLE dcu_contract_period DROP CONSTRAINT pk_dcu_contract_period;

DROP TABLE dcu_contract_period;

DROP INDEX idx_dpr_protocol_base_condition_car_model_4;
DROP INDEX uidx_dpr_protocol_base_condition_car_model_3;
DROP INDEX idx_dpr_protocol_base_condition_car_model_3;
DROP INDEX uidx_dpr_protocol_base_condition_car_model_2;


DROP VIEW v_protocol_request_car_model_for_grid;
DROP VIEW v_protocol_base_condition_for_grid;

ALTER TABLE dpr_protocol_base_condition_car_model
  DROP COLUMN contract_period_id
;

DROP TRIGGER tu_dcu_contract_history ON dcu_contract_history;
DROP TRIGGER ti_dcu_contract_history ON dcu_contract_history;

DROP INDEX idx_dcu_contract_history_4;
DROP INDEX idx_dcu_contract_history_3;
DROP INDEX idx_dcu_contract_history_2;
DROP INDEX idx_dcu_contract_history_1;

ALTER TABLE dcu_contract_history DROP CONSTRAINT pk_dcu_contract_history;

DROP TABLE dcu_contract_history;

ALTER TABLE ONLY dcu_contract DROP CONSTRAINT check_dcu_contract_1;

DROP TRIGGER tu_dcu_contract ON dcu_contract;
DROP TRIGGER ti_dcu_contract ON dcu_contract;

DROP INDEX idx_dcu_contract_4;
DROP INDEX idx_dcu_contract_3;
DROP INDEX idx_dcu_contract_2;
DROP INDEX idx_dcu_contract_1;

ALTER TABLE dcu_contract DROP CONSTRAINT pk_dcu_contract;

DROP TABLE dcu_contract;

DROP INDEX idx_dcu_customer_13;
DROP INDEX idx_dcu_customer_12;
DROP INDEX idx_dcu_customer_9;
DROP INDEX idx_dcu_customer_8;

ALTER TABLE dcu_customer
  DROP COLUMN customer_dealer_access_type,
  DROP COLUMN private_vehicle_lifetime,
  DROP COLUMN annual_private_vehicle_mileage,
  DROP COLUMN commercial_vehicle_lifetime,
  DROP COLUMN annual_commercial_vehicle_mileage,
  DROP COLUMN vehicle_annual_demand,
  DROP COLUMN vehicle_annual_demand_for_mandant,
  DROP COLUMN financing_type_id,
  DROP COLUMN financing_provider_id,
  DROP COLUMN financing_provider_name,
  DROP COLUMN vehicle_profile_changed_by,
  DROP COLUMN vehicle_profile_changed_at,
  DROP COLUMN last_contract_id
;

DROP SEQUENCE s_dcu_contract_special_bonus;
DROP SEQUENCE s_dcu_contract_employee_certificate;
DROP SEQUENCE s_dcu_contract_car_model_bonus_advertising_subsidy;
DROP SEQUENCE s_dcu_contract_advertising_subsidy;
DROP SEQUENCE s_dcu_customer_dealer_access;
DROP SEQUENCE s_dcu_contract_car_model_bonus;
DROP SEQUENCE s_dcu_contract_period;
DROP SEQUENCE s_dcu_contract_history;
DROP SEQUENCE s_dcu_contract;


CREATE UNIQUE INDEX uidx_dpr_protocol_base_condition_car_model_2 ON dpr_protocol_base_condition_car_model (protocol_base_condition_id,car_model_id,protocol_id)
WHERE protocol_id is not null;

CREATE INDEX idx_dpr_protocol_base_condition_car_model_3 ON dpr_protocol_base_condition_car_model (protocol_id);


ALTER TABLE lcu_customer_business_type ADD is_leaser Boolean;

begin transaction;

update lcu_customer_business_type
set is_leaser = case when customer_business_type_code like '%Rental%' then true else false end;

commit;

ALTER TABLE lcu_customer_business_type ALTER COLUMN is_leaser SET NOT NULL;


ALTER TABLE dpr_protocol_request_car_model ADD original_requested_car_count Integer;
ALTER TABLE dpr_protocol_request_car_model ADD original_requested_discount Numeric(4,2);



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
  prcm.valid_since as valid_since,  
  prcm.valid_until as valid_until,  
  prcm.transform_type as transform_type,  
  prcm.original_requested_car_count as original_requested_car_count,  
  prcm.original_requested_discount as original_requested_discount,
  prcm.requested_car_count as requested_car_count,  
  prcm.requested_discount as requested_discount,
  npbccmb.dependent_value_from as default_discount,  
  prcm.comment as comment,  
  prcm.state as state,
  prcm.change_date  

from dpr_protocol_request_car_model prcm
     join dpr_protocol_request pr on (pr.protocol_request_id = prcm.protocol_request_id)
     left outer join dpr_protocol_car_model pcm on (pcm.protocol_car_model_id = prcm.protocol_car_model_id)
     left outer join dpr_protocol_base_condition_car_model pbccm on (pbccm.protocol_base_condition_car_model_id = coalesce(prcm.protocol_base_condition_car_model_id, pcm.protocol_base_condition_car_model_id))
     left outer join lca_car_model cm on (cm.car_model_id = coalesce(prcm.car_model_id, pbccm.car_model_id))        
     left outer join dpr_protocol_base_condition_car_model npbccm on (npbccm.protocol_base_condition_id = pr.protocol_base_condition_id and npbccm.car_model_id = cm.car_model_id)
     left outer join dpr_protocol_base_condition_car_model_bonus npbccmb on (npbccmb.protocol_base_condition_car_model_id = npbccm.protocol_base_condition_car_model_id and npbccmb.is_default = true) 
;


ALTER TABLE dpr_protocol_base_condition_car_model ADD CONSTRAINT rel_dpr_protocol_base_condition_car_model_3 FOREIGN KEY (protocol_id) REFERENCES dpr_protocol (protocol_id) ON DELETE NO ACTION ON UPDATE NO ACTION;

