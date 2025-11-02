/*
  Alter database objects

  (c) 2020 Baader Computer, Roman Kunovsky

*/


DROP VIEW v_dealer_for_grid;
DROP VIEW v_protocol_request_car_model_for_grid;
DROP VIEW v_car_model_set_for_grid;

ALTER TABLE dsy_dealer DROP CONSTRAINT rel_dsy_dealer_8;
ALTER TABLE dsy_dealer DROP CONSTRAINT rel_dsy_dealer_7;
ALTER TABLE dsy_dealer DROP CONSTRAINT rel_dsy_dealer_6;

DROP INDEX idx_dsy_dealer_8;
DROP INDEX idx_dsy_dealer_7;
DROP INDEX idx_dsy_dealer_6;


ALTER TABLE dsy_dealer
  DROP COLUMN kam_district_id,
  DROP COLUMN preferred_kam_district_id,
  DROP COLUMN broker_for_dealer_id,
  DROP COLUMN is_mandant_dealer,
  DROP COLUMN is_owned_by_mandant
;

CREATE SEQUENCE s_dpr_protocol_request_contact_person
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;



ALTER TABLE lca_car_model_set ADD is_available_for_dealers Boolean;

begin transaction;

update lca_car_model_set
set is_available_for_dealers = false;

commit;

ALTER TABLE lca_car_model_set ALTER COLUMN is_available_for_dealers SET NOT NULL;


ALTER TABLE dpr_protocol_request ADD dealer_id Integer;

ALTER TABLE dpr_protocol_request ADD CONSTRAINT check_dpr_protocol_request_1 CHECK ((protocol_request_type = 'S' and dealer_id is not null) or
(protocol_request_type <> 'S' and dealer_id is null));

CREATE INDEX idx_dpr_protocol_request_6 ON dpr_protocol_request (dealer_id);


ALTER TABLE dpr_protocol_request_car_model ADD car_model_id Integer;
ALTER TABLE dpr_protocol_request_car_model ADD approved_discount Numeric(4,2);

ALTER TABLE dpr_protocol_request_car_model DROP CONSTRAINT check_dpr_protocol_request_car_model_1;
ALTER TABLE dpr_protocol_request_car_model DROP CONSTRAINT check_dpr_protocol_request_car_model_2;

ALTER TABLE dpr_protocol_request_car_model ADD CONSTRAINT check_dpr_protocol_request_car_model_1 
  CHECK (((protocol_car_model_id is not null or protocol_base_condition_car_model_id is not null) and (car_model_id is null)) or
         (protocol_car_model_id is null and protocol_base_condition_car_model_id is null and car_model_id is not null and state = 'R'));


ALTER TABLE dpr_protocol_request_car_model ADD CONSTRAINT check_dpr_protocol_request_car_model_2 
   CHECK ((state = 'N' and valid_since is null and valid_until is null and transform_type is null and requested_car_count is null and requested_discount is null and approved_discount is null) or
         (state <> 'N' and valid_since is not null and valid_until is not null and transform_type is not null));

CREATE INDEX idx_dpr_protocol_request_car_model_4 ON dpr_protocol_request_car_model (car_model_id);


CREATE TABLE dpr_protocol_request_contact_person(
 protocol_request_contact_person_id Integer NOT NULL,
 protocol_request_id Integer NOT NULL,
 first_name Character varying(100),
 last_name Character varying(100),
 salutation Character varying(30),
 job_name Character varying(100),
 email Character varying(100),
 phone Character varying(20),
 mobile Character varying(20),
 sort_order Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_request_contact_person_1 ON dpr_protocol_request_contact_person (protocol_request_id)
;

ALTER TABLE dpr_protocol_request_contact_person ADD CONSTRAINT pk_dpr_protocol_request_contact_person PRIMARY KEY (protocol_request_contact_person_id)
;

ALTER TABLE dpr_protocol_request_contact_person ADD CONSTRAINT ak_dpr_protocol_request_contact_person_1 UNIQUE (protocol_request_id,sort_order)
;

CREATE TRIGGER ti_dpr_protocol_request_contact_person
  BEFORE INSERT
  ON dpr_protocol_request_contact_person
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_request_contact_person
  BEFORE UPDATE
  ON dpr_protocol_request_contact_person
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


CREATE VIEW v_dealer_for_grid
 AS
select 
  d.dealer_id as dealer_id,
  mm.market_id as market_id,
  mm.mandant_id as mandant_id,
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,
  d.dealer_number as dealer_number,
  d.dealer_name as dealer_name,
  d.active as active,
  d.city as city,
  d.zip as zip,      
  sa.sales_area_name as sales_area_name, 
  resolveDisplayName(zmu.first_name, zmu.last_name) as responsible_zone_manager_user_name
  
from dsy_dealer d
     join lsy_market_mandant mm on (mm.market_mandant_id = d.market_mandant_id)
	 join lsy_market mk on (mk.market_id = mm.market_id)
	 join lsy_mandant md on (md.mandant_id = mm.mandant_id)
     left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(d.preferred_sales_area_id, d.sales_area_id))
     left outer join dsy_user_sales_area zmusa on (zmusa.sales_area_id = sa.sales_area_id)
     left outer join dsy_user zmu on (zmu.user_id = zmusa.user_id)   

;

CREATE VIEW v_car_model_set_for_grid
 AS
select
  cms.car_model_set_id as car_model_set_id,
  mm.market_id as market_id,
  mm.mandant_id as mandant_id,
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,
  cms.year as year,
  cms.car_model_set_code,
  cms.car_model_set_name as car_model_set_name,
  cms.car_model_set_description as car_model_set_description, 
  cms.car_model_set_type as car_model_set_type, 
  cms.active as active, 
  case when exists (select 1 from dpr_protocol_base_condition pbc where pbc.car_model_set_id = cms.car_model_set_id) then true else false end as is_used, 
  cms.is_available_for_dealers as is_available_for_dealers,   
  (select count(*) from lca_car_model_set_item cmsi where cmsi.car_model_set_id = cms.car_model_set_id) as car_model_count,
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  cms.created_at as created_at,
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  cms.changed_at as changed_at
 
 from lca_car_model_set cms   
      join lsy_market_mandant mm on (mm.market_mandant_id = cms.market_mandant_id)
      join lsy_market mk on (mk.market_id = mm.market_id)
      join lsy_mandant md on (md.mandant_id = mm.mandant_id)
      join dsy_user cru on (cru.user_id = cms.created_by)
      join dsy_user chu on (chu.user_id = cms.changed_by)
where cms.car_model_set_type in ('I', 'M')      
      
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
  prcm.requested_car_count as requested_car_count,  
  prcm.requested_discount as requested_discount,
  prcm.approved_discount as approved_discount,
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

ALTER TABLE dpr_protocol_request ADD CONSTRAINT rel_dpr_protocol_request_6 FOREIGN KEY (dealer_id) REFERENCES dsy_dealer (dealer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_request_car_model ADD CONSTRAINT rel_dpr_protocol_request_car_model_4 FOREIGN KEY (car_model_id) REFERENCES lca_car_model (car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_request_contact_person ADD CONSTRAINT rel_dpr_protocol_request_contact_person_1 FOREIGN KEY (protocol_request_id) REFERENCES dpr_protocol_request (protocol_request_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
