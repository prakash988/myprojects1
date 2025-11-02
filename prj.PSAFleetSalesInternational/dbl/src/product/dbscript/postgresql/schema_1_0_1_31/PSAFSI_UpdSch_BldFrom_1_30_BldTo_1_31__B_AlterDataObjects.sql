/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_customer_for_grid;
DROP VIEW v_car_model_for_grid;
DROP VIEW v_protocol_car_model_for_grid;
DROP VIEW v_protocol_request_car_model_for_grid;


ALTER TABLE dcu_customer DROP CONSTRAINT rel_dcu_customer_24;


DROP TRIGGER tu_lcu_customer_perimeter ON lcu_customer_perimeter;
DROP TRIGGER ti_lcu_customer_perimeter ON lcu_customer_perimeter;

DROP INDEX uidx_lcu_customer_perimeter_1;

ALTER TABLE lcu_customer_perimeter DROP CONSTRAINT ak_lcu_customer_perimeter_1;
ALTER TABLE lcu_customer_perimeter DROP CONSTRAINT PK_lcu_customer_perimeter;

DROP TABLE lcu_customer_perimeter;

DROP INDEX uidx_lcu_customer_category_1;

DROP INDEX uidx_lcu_customer_business_type_1;


DROP INDEX idx_dcu_customer_24;

ALTER TABLE dcu_customer DROP COLUMN customer_perimeter_id;

DROP SEQUENCE s_lcu_customer_perimeter;

CREATE SEQUENCE s_dcu_customer_protocol_statistics
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;



ALTER TABLE lsy_market ADD customer_national_ident_type Character varying(30);
ALTER TABLE lsy_market ADD protocol_remaining_days_threshold Integer;
ALTER TABLE lsy_market ADD customer_without_protocol_in_days Integer;

begin transaction;

update lsy_market
set customer_national_ident_type = case when market_id = 3 then 'VAT' else 'NIF' end,
    protocol_remaining_days_threshold = 40,
	customer_without_protocol_in_days = 30;

commit;

ALTER TABLE lsy_market ALTER COLUMN protocol_remaining_days_threshold SET NOT NULL;
ALTER TABLE lsy_market ALTER COLUMN customer_without_protocol_in_days SET NOT NULL;

ALTER TABLE dpr_protocol_car_model ADD original_protocol_base_condition_car_model_id Integer;
ALTER TABLE dpr_protocol_car_model ADD protocol_base_condition_reference_date Timestamp(3);
ALTER TABLE dpr_protocol_car_model ADD is_fleet_sales_inconsistency Boolean;
ALTER TABLE dpr_protocol_car_model ADD is_profleets_inconsistency Boolean;



begin transaction;

update dpr_protocol_car_model
set protocol_base_condition_reference_date = valid_since,
    is_fleet_sales_inconsistency = false,
	is_profleets_inconsistency = false;

commit;

ALTER TABLE dpr_protocol_car_model ALTER COLUMN protocol_base_condition_reference_date SET NOT NULL;
ALTER TABLE dpr_protocol_car_model ALTER COLUMN is_fleet_sales_inconsistency SET NOT NULL;
ALTER TABLE dpr_protocol_car_model ALTER COLUMN is_profleets_inconsistency SET NOT NULL;

CREATE INDEX idx_dpr_protocol_car_model_4 ON dpr_protocol_car_model (original_protocol_base_condition_car_model_id);

ALTER TABLE dpr_protocol_car_model ADD CONSTRAINT check_dpr_protocol_car_model_2 CHECK ((protocol_base_condition_reference_date = valid_since) or (is_fleet_sales_inconsistency = true));

ALTER TABLE dpr_protocol_request_car_model DROP CONSTRAINT protocol_request_transform_type_check;
ALTER TABLE dpr_protocol_request_car_model DROP CONSTRAINT check_dpr_protocol_request_car_model_1;
ALTER TABLE dpr_protocol_request_car_model DROP CONSTRAINT check_dpr_protocol_request_car_model_2;

ALTER TABLE dpr_protocol_request_car_model ADD is_fleet_sales_inconsistency Boolean;
ALTER TABLE dpr_protocol_request_car_model ADD is_profleets_inconsistency Boolean;

begin transaction;

update dpr_protocol_request_car_model
set is_fleet_sales_inconsistency = false, is_profleets_inconsistency = false;

commit;

ALTER TABLE dpr_protocol_request_car_model ALTER COLUMN is_fleet_sales_inconsistency SET NOT NULL;
ALTER TABLE dpr_protocol_request_car_model ALTER COLUMN is_profleets_inconsistency SET NOT NULL;

ALTER TABLE dpr_protocol_request_car_model ADD CONSTRAINT protocol_request_transform_type_check CHECK (transform_type in ('V', 'N', 'D', 'R'));

ALTER TABLE dpr_protocol_request_car_model ADD CONSTRAINT check_dpr_protocol_request_car_model_1 CHECK (((protocol_car_model_id is not null or protocol_base_condition_car_model_id is not null) and (car_model_id is null or transform_type = 'R')) or
(protocol_car_model_id is null and protocol_base_condition_car_model_id is null and car_model_id is not null and state in ('N', 'R')));

ALTER TABLE dpr_protocol_request_car_model ADD CONSTRAINT check_dpr_protocol_request_car_model_2 CHECK ((state = 'N' and car_model_id is null and valid_since is null and valid_until is null and transform_type is null and requested_car_count is null and requested_discount is null) or
(state in ('N', 'R') and valid_since is null and valid_until is null and transform_type is null and requested_car_count is null and requested_discount is null and original_requested_car_count is not null and original_requested_discount is not null) or
(state <> 'N' and valid_since is not null and valid_until is not null and ((transform_type = 'R' and car_model_id is not null) or (transform_type <> 'R')) ));


CREATE TABLE dcu_customer_protocol_statistics(
 customer_protocol_statistics_id Integer NOT NULL,
 customer_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 last_protocol_id Integer NOT NULL,
 last_protocol_remaining_days Integer,
 suggested_customer_type Character(1) NOT NULL
        CONSTRAINT customer_type_check CHECK (suggested_customer_type in ('C', 'P', 'F', 'E')),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dcu_customer_protocol_statistics_1 ON dcu_customer_protocol_statistics (customer_id);
CREATE INDEX idx_dcu_customer_protocol_statistics_2 ON dcu_customer_protocol_statistics (market_mandant_id);
CREATE INDEX idx_dcu_customer_protocol_statistics_3 ON dcu_customer_protocol_statistics (last_protocol_id);

ALTER TABLE dcu_customer_protocol_statistics ADD CONSTRAINT pk_dcu_customer_protocol_statistics PRIMARY KEY (customer_protocol_statistics_id);
ALTER TABLE dcu_customer_protocol_statistics ADD CONSTRAINT ak_dcu_customer_protocol_statistics_1 UNIQUE (customer_id,market_mandant_id);

CREATE TRIGGER ti_dcu_customer_protocol_statistics
  BEFORE INSERT
  ON dcu_customer_protocol_statistics
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dcu_customer_protocol_statistics
  BEFORE UPDATE
  ON dcu_customer_protocol_statistics
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


ALTER TABLE dpr_protocol_dealer_access
  ALTER COLUMN valid_since DROP NOT NULL
;

ALTER TABLE dpr_protocol_dealer_access
  ALTER COLUMN valid_until DROP NOT NULL
;

ALTER TABLE dpr_protocol_leaser
  ALTER COLUMN valid_since DROP NOT NULL
;

ALTER TABLE dpr_protocol_leaser
  ALTER COLUMN valid_until DROP NOT NULL
;


CREATE VIEW v_customer_for_grid
 AS
select 
  c.customer_id as customer_id,    
  c.market_id as market_id,       
  mk.market_name as market_name, 
  c.customer_code as customer_code,
  c.customer_national_ident as customer_national_ident,
  c.customer_legal_name as customer_legal_name,
  c.street as street,
  c.street_number as street_number,
  c.city as city,
  c.zip as zip,     
  c.customer_care_type as customer_care_type, 
  resolveDisplayName(kamu.first_name, kamu.last_name) as responsible_kam_user_name,
  (select string_agg(resolveDisplayName(zmu.first_name, zmu.last_name), ', ' order by csa.market_mandant_id) 
   from dcu_customer_sales_area csa 
        left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(csa.preferred_sales_area_id, csa.sales_area_id))
        left outer join dsy_user_sales_area zmusa on (zmusa.sales_area_id = sa.sales_area_id)
        left outer join dsy_user zmu on (zmu.user_id = zmusa.user_id)   
   where csa.customer_id = c.customer_id) as responsible_zone_manager_user_names,
  kamd.kam_district_name as kam_district_name,  
  (select string_agg(sa.sales_area_name, ', ' order by csa.market_mandant_id) 
   from dcu_customer_sales_area csa 
        left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(csa.preferred_sales_area_id, csa.sales_area_id))  
   where csa.customer_id = c.customer_id) as sales_area_names, 
  c.customer_type as customer_type,  
  c.is_leaser as is_leaser, 
  cc.customer_classification_name as customer_classification_name, 
  c.customer_buy_phase_state as customer_buy_phase_state,
  case when c.customer_care_type = 'K' then true else false end as is_direct_customer_care,
  resolveCustomerRelationType(c.customer_id) as customer_relation_type, 
  ccpp.total_annual_demand as total_annual_demand, 
  ccpp.peugeot_annual_demand as peugeot_annual_demand,  
  ccpp.citroen_annual_demand as citroen_annual_demand,  
  ccpp.ds_annual_demand as ds_annual_demand,  
  ccpp.opel_annual_demand as opel_annual_demand,  
  coalesce(
	  (select sum(ccp.car_count)
      from dcu_customer_car_pool ccp
	       join lca_car_segment cs on (cs.car_segment_id = ccp.car_segment_id)
      where ccp.customer_car_pool_profile_id = ccpp.customer_car_pool_profile_id and ccp.is_total = true and cs.is_estimated_total =true),
	  (select sum(ccp.car_count)
      from dcu_customer_car_pool ccp
	       join lca_car_segment cs on (cs.car_segment_id = ccp.car_segment_id)
      where ccp.customer_car_pool_profile_id = ccpp.customer_car_pool_profile_id and ccp.is_total = true and cs.is_estimated_total = false)
   ) as car_count,
   pcps.last_protocol_remaining_days as peugeot_protocol_remaining_days, 
   ccps.last_protocol_remaining_days as citroen_protocol_remaining_days, 
   dcps.last_protocol_remaining_days as ds_protocol_remaining_days, 
   ocps.last_protocol_remaining_days as opel_protocol_remaining_days, 
   vcps.last_protocol_remaining_days as vauxhall_protocol_remaining_days, 
   resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
   c.create_date as created_at, 
   resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
   c.change_date as changed_at 
  
from dcu_customer c 
     join lsy_market mk on (mk.market_id = c.market_id)
     left outer join lsy_kam_district kamd on (kamd.kam_district_id = coalesce(c.preferred_kam_district_id, c.kam_district_id))
     left outer join dsy_user_kam_district kamud on (kamud.kam_district_id = kamd.kam_district_id)
     left outer join dsy_user kamu on (kamu.user_id = kamud.user_id)   
     left outer join lcu_customer_classification cc on (cc.customer_classification_id = c.customer_classification_id)
     left outer join dcu_customer_car_pool_profile ccpp on (ccpp.customer_id = c.customer_id and ccpp.year = date_part('year', current_date))
     left outer join lsy_market_mandant pmm on (pmm.market_id = c.market_id and pmm.mandant_id = 1)
     left outer join dcu_customer_protocol_statistics pcps on (pcps.customer_id = c.customer_id and pcps.market_mandant_id = pmm.market_mandant_id) 
     left outer join lsy_market_mandant cmm on (cmm.market_id = c.market_id and cmm.mandant_id = 2)
     left outer join dcu_customer_protocol_statistics ccps on (ccps.customer_id = c.customer_id and ccps.market_mandant_id = cmm.market_mandant_id) 
     left outer join lsy_market_mandant dmm on (dmm.market_id = c.market_id and dmm.mandant_id = 3)
     left outer join dcu_customer_protocol_statistics dcps on (dcps.customer_id = c.customer_id and dcps.market_mandant_id = dmm.market_mandant_id) 
     left outer join lsy_market_mandant omm on (omm.market_id = c.market_id and omm.mandant_id = 4)
     left outer join dcu_customer_protocol_statistics ocps on (ocps.customer_id = c.customer_id and ocps.market_mandant_id = omm.market_mandant_id) 
     left outer join lsy_market_mandant vmm on (omm.market_id = c.market_id and vmm.mandant_id = 5)
     left outer join dcu_customer_protocol_statistics vcps on (vcps.customer_id = c.customer_id and vcps.market_mandant_id = vmm.market_mandant_id) 
     left outer join dsy_user cru on (cru.user_id = c.create_user_id)
     left outer join dsy_user chu on (chu.user_id = c.change_user_id)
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
  cm.year as year,
  cm.car_model_code as car_model_code,
  cm.car_model_name as car_model_name,
  cm.car_model_description as car_model_description,
  cm.car_model_type as car_model_type,
  cm.active as active,   
  case when exists (select 1 from lca_car_model_set_item cmsi where cmsi.car_model_id = cm.car_model_id) then true else false end as is_used,
  case when cmc.car_model_id is not null then cmc.car_line_code else resolveCarModelAttributeValues(cm.car_model_id, 'L') end as car_line_code,
  case when cmc.car_model_id is not null then cmc.car_line_name else (select ecl.car_line_name from eca_external_car_line ecl where ecl.market_mandant_id = cm.market_mandant_id and ecl.car_line_code = resolveCarModelAttributeValues(cm.car_model_id, 'L')) end as car_line_name,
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
  case when prcm.state = 'N' then null else pcm.valid_since end as original_valid_since,
  case when prcm.state = 'N' then null else pcm.valid_until end as original_valid_until,
  prcm.valid_since as valid_since,  
  prcm.valid_until as valid_until,  
  prcm.transform_type as transform_type,  
  prcm.original_requested_car_count as original_requested_car_count,  
  prcm.original_requested_discount as original_requested_discount,
  prcm.requested_car_count as requested_car_count,  
  prcm.requested_discount as requested_discount,
  npbccmb.dependent_value_from as default_discount,  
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
;



ALTER TABLE dpr_protocol_car_model ADD CONSTRAINT rel_dpr_protocol_car_model_4 FOREIGN KEY (original_protocol_base_condition_car_model_id) REFERENCES dpr_protocol_base_condition_car_model (protocol_base_condition_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer_protocol_statistics ADD CONSTRAINT rel_dcu_customer_protocol_statistics_1 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer_protocol_statistics ADD CONSTRAINT rel_dcu_customer_protocol_statistics_2 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer_protocol_statistics ADD CONSTRAINT rel_dcu_customer_protocol_statistics_3 FOREIGN KEY (last_protocol_id) REFERENCES dpr_protocol (protocol_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
