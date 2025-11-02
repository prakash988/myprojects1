/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

CREATE SEQUENCE s_dsy_user_role_properties
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

ALTER TABLE dcu_customer ADD main_customer_person_id Integer;

CREATE INDEX idx_dcu_customer_8 ON dcu_customer (main_customer_person_id);


CREATE TABLE dsy_user_role_properties(
 user_role_properties_id Integer NOT NULL,
 user_role_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 is_lkam Boolean NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dsy_user_role_properties_1 ON dsy_user_role_properties (user_role_id)
;

CREATE INDEX idx_dsy_user_role_properties_2 ON dsy_user_role_properties (market_mandant_id)
;

ALTER TABLE dsy_user_role_properties ADD CONSTRAINT pk_dsy_user_role_properties PRIMARY KEY (user_role_properties_id)
;

ALTER TABLE dsy_user_role_properties ADD CONSTRAINT ak_dsy_user_role_properties_1 UNIQUE (user_role_id,market_mandant_id)
;

CREATE TRIGGER ti_dsy_user_role_properties
  BEFORE INSERT
  ON dsy_user_role_properties
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dsy_user_role_properties
  BEFORE UPDATE
  ON dsy_user_role_properties
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


DROP VIEW v_customer_for_grid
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
  c.duns_number as duns_number,
  c.street as street,
  c.street_number as street_number,
  c.city as city,
  c.zip as zip,     
  c.customer_care_type as customer_care_type, 
  resolveDisplayName(kamu.first_name, kamu.last_name) as responsible_kam_user_name,
  kamd.kam_district_name as kam_district_name,  
  c.customer_type as customer_type,  
  c.is_leaser as is_leaser,  
  c.leaser_type as leaser_type, 
  cbt.customer_business_type_name as customer_business_type_name, 
  cc.customer_classification_name as customer_classification_name, 
  c.customer_buy_phase_state as customer_buy_phase_state,
  case when c.customer_care_type = 'K' then true else false end as is_direct_customer_care,
  c.customer_relation_type as customer_relation_type, 
  c.master_customer_id as master_customer_id,
  mc.customer_legal_name as master_customer_legal_name,
  ccpp.total_annual_demand as total_annual_demand, 
  ccpp.peugeot_annual_demand as peugeot_annual_demand,  
  ccpp.citroen_annual_demand as citroen_annual_demand,  
  ccpp.ds_annual_demand as ds_annual_demand,  
  ccpp.opel_annual_demand as opel_annual_demand,
  ccpp.car_pool_car_count as car_count,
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
	 left outer join dcu_customer mc on (mc.customer_id = c.master_customer_id)
     left outer join lsy_kam_district kamd on (kamd.kam_district_id = coalesce(c.preferred_kam_district_id, c.kam_district_id))
     left outer join dsy_user kamu on (kamu.user_id = kamd.responsible_user_id)   
     left outer join lcu_customer_classification cc on (cc.customer_classification_id = c.customer_classification_id)
     left outer join lcu_customer_business_type cbt on (cbt.customer_business_type_id = c.customer_business_type_id)
     left outer join dcu_customer_car_pool_profile ccpp on (ccpp.customer_id = c.customer_id and ccpp.year = date_part('year', currentTimestamp()))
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

ALTER TABLE dsy_user_role_properties ADD CONSTRAINT rel_dsy_user_role_properties_1 FOREIGN KEY (user_role_id) REFERENCES dsy_user_role (user_role_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsy_user_role_properties ADD CONSTRAINT rel_dsy_user_role_properties_2 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_8 FOREIGN KEY (main_customer_person_id) REFERENCES dcu_customer_person (customer_person_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
