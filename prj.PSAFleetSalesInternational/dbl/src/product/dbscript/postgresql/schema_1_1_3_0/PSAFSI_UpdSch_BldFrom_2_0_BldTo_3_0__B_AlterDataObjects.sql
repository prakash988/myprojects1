/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dpr_protocol_car_model_history DROP CONSTRAINT rel_dpr_protocol_car_model_history_3;
DROP INDEX idx_dpr_protocol_car_model_history_3;
ALTER TABLE dpr_protocol_car_model_history DROP COLUMN original_protocol_base_condition_car_model_id;

ALTER TABLE dpr_protocol_car_model DROP CONSTRAINT rel_dpr_protocol_car_model_4;
DROP INDEX idx_dpr_protocol_car_model_4;
ALTER TABLE dpr_protocol_car_model DROP COLUMN original_protocol_base_condition_car_model_id;


CREATE SEQUENCE s_dpr_protocol_promo_code_history
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_protocol_leaser_history
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_protocol_dealer_access_history
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_lca_car_model_history
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_lca_car_model_attribute_history
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


ALTER TABLE dcu_customer_car_pool_profile ADD electric_termic_share Numeric(5,2);


ALTER TABLE dpr_protocol ADD last_protocol_history_id Integer;
CREATE INDEX idx_dpr_protocol_9 ON dpr_protocol (last_protocol_history_id);

begin transaction;

update dpr_protocol
set last_protocol_history_id = (select max(ph2.protocol_history_id) from dpr_protocol_history ph2 where ph2.protocol_id = dpr_protocol.protocol_id and ph2.changed_at =
								(select max(ph.changed_at) from dpr_protocol_history ph where ph.protocol_id = dpr_protocol.protocol_id));

commit;

ALTER TABLE dpr_protocol_history ADD kam_district_id Integer;
ALTER TABLE dpr_protocol_history ADD sales_area_id Integer;
ALTER TABLE dpr_protocol_history ADD protocol_owner_user_id Integer;
ALTER TABLE dpr_protocol_history ADD dealer_access_type Character(1);

begin transaction;

update dpr_protocol_history 
set kam_district_id = p.kam_district_id,
    sales_area_id = p.sales_area_id,
	dealer_access_type = p.dealer_access_type
from dpr_protocol p	
where dpr_protocol_history.protocol_id = p.protocol_id;	

commit;


ALTER TABLE dpr_protocol_history ALTER COLUMN dealer_access_type SET NOT NULL;
ALTER TABLE dpr_protocol_history ADD CONSTRAINT protocol_dealer_access_type_check CHECK (dealer_access_type in ('A', 'N', 'D'));

ALTER TABLE dpr_protocol_history ADD CONSTRAINT check_dpr_protocol_history_1 CHECK ((kam_district_id is null or sales_area_id is null) );

CREATE INDEX idx_dpr_protocol_history_3 ON dpr_protocol_history (kam_district_id);
CREATE INDEX idx_dpr_protocol_history_4 ON dpr_protocol_history (sales_area_id);
CREATE INDEX idx_dpr_protocol_history_5 ON dpr_protocol_history (protocol_owner_user_id);


ALTER TABLE dpr_protocol_car_model_history ADD protocol_history_id Integer;
ALTER TABLE dpr_protocol_car_model_history ADD protocol_request_car_model_id Integer;
CREATE INDEX idx_dpr_protocol_car_model_history_3 ON dpr_protocol_car_model_history (protocol_request_car_model_id);
CREATE INDEX idx_dpr_protocol_car_model_history_6 ON dpr_protocol_car_model_history (protocol_history_id);

begin transaction;

update dpr_protocol_car_model_history
set protocol_history_id = p.last_protocol_history_id
from dpr_protocol_car_model pcm
     join dpr_protocol p on (p.protocol_id = pcm.protocol_id)
where pcm.protocol_car_model_id = dpr_protocol_car_model_history.protocol_car_model_id; 

commit;

ALTER TABLE dpr_protocol_car_model_history ALTER COLUMN protocol_history_id SET NOT NULL;



ALTER TABLE lsy_region ADD is_default Boolean;

begin transaction;

update lsy_region
set is_default = false;

commit;

ALTER TABLE lsy_region ALTER COLUMN is_default SET NOT NULL;



ALTER TABLE dcu_customer_person ADD secretary_customer_person_id Integer;

CREATE INDEX idx_dcu_customer_person_5 ON dcu_customer_person (secretary_customer_person_id);


ALTER TABLE dcu_customer ADD duns_number Character varying(30);
ALTER TABLE dcu_customer ADD leaser_type Character(1);
 
begin transaction;

update dcu_customer
set leaser_type = 'E'
where is_leaser = true;

commit;


ALTER TABLE dcu_customer ADD CONSTRAINT customer_leaser_type_check CHECK (leaser_type in ('C', 'E'));

ALTER TABLE dcu_customer ADD CONSTRAINT check_dcu_customer_2 CHECK ((is_leaser = true and leaser_type is not null) or
(is_leaser = false and leaser_type is null));

CREATE UNIQUE INDEX uidx_dcu_customer_2 ON dcu_customer (duns_number)
WHERE duns_number is not null;


CREATE TABLE dpr_protocol_promo_code_history(
 protocol_promo_code_history_id Integer NOT NULL,
 protocol_history_id Integer NOT NULL,
 promo_code_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_promo_code_history_1 ON dpr_protocol_promo_code_history (protocol_history_id)
;

CREATE INDEX idx_dpr_protocol_promo_code_history_2 ON dpr_protocol_promo_code_history (promo_code_id)
;

ALTER TABLE dpr_protocol_promo_code_history ADD CONSTRAINT pk_dpr_protocol_promo_code_history PRIMARY KEY (protocol_promo_code_history_id)
;

ALTER TABLE dpr_protocol_promo_code_history ADD CONSTRAINT ak_dpr_protocol_promo_code_history_1 UNIQUE (protocol_history_id,promo_code_id)
;

CREATE TRIGGER ti_dpr_protocol_promo_code_history
  BEFORE INSERT
  ON dpr_protocol_promo_code_history
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_promo_code_history
  BEFORE UPDATE
  ON dpr_protocol_promo_code_history
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_leaser_history(
 protocol_leaser_history_id Integer NOT NULL,
 protocol_history_id Integer NOT NULL,
 protocol_leaser_id Integer,
 customer_id Integer NOT NULL,
 valid_since Timestamp(3),
 valid_until Timestamp(3),
 is_deleted Boolean NOT NULL,
 changed_by Integer NOT NULL,
 changed_at Timestamp(3) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_leaser_history_1 ON dpr_protocol_leaser_history (protocol_leaser_id)
;

CREATE INDEX idx_dpr_protocol_leaser_history_2 ON dpr_protocol_leaser_history (customer_id)
;

CREATE INDEX idx_dpr_protocol_leaser_history_3 ON dpr_protocol_leaser_history (changed_by)
;

CREATE INDEX idx_dpr_protocol_leaser_history_4 ON dpr_protocol_leaser_history (protocol_history_id)
;

ALTER TABLE dpr_protocol_leaser_history ADD CONSTRAINT pk_dpr_protocol_leaser_history PRIMARY KEY (protocol_leaser_history_id)
;

CREATE TRIGGER ti_dpr_protocol_leaser_history
  BEFORE INSERT
  ON dpr_protocol_leaser_history
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_leaser_history
  BEFORE UPDATE
  ON dpr_protocol_leaser_history
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_dealer_access_history(
 protocol_dealer_access_history_id Integer NOT NULL,
 protocol_history_id Integer NOT NULL,
 protocol_dealer_access_id Integer,
 dealer_id Integer NOT NULL,
 valid_since Timestamp(3),
 valid_until Timestamp(3),
 is_deleted Boolean NOT NULL,
 changed_by Integer NOT NULL,
 changed_at Timestamp(3) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_dealer_access_history_1 ON dpr_protocol_dealer_access_history (protocol_dealer_access_id)
;

CREATE INDEX idx_dpr_protocol_dealer_access_history_2 ON dpr_protocol_dealer_access_history (dealer_id)
;

CREATE INDEX idx_dpr_protocol_dealer_access_history_3 ON dpr_protocol_dealer_access_history (changed_by)
;

CREATE INDEX idx_dpr_protocol_dealer_access_history_4 ON dpr_protocol_dealer_access_history (protocol_history_id)
;

ALTER TABLE dpr_protocol_dealer_access_history ADD CONSTRAINT pk_dpr_protocol_dealer_access_history PRIMARY KEY (protocol_dealer_access_history_id)
;

CREATE TRIGGER ti_dpr_protocol_dealer_access_history
  BEFORE INSERT
  ON dpr_protocol_dealer_access_history
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_dealer_access_history
  BEFORE UPDATE
  ON dpr_protocol_dealer_access_history
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE lca_car_model_history(
 car_model_history_id Integer NOT NULL,
 car_model_id Integer NOT NULL,
 car_model_name Character varying(100) NOT NULL,
 car_model_description Text,
 changed_by Integer NOT NULL,
 changed_at Timestamp(3) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_lca_car_model_history_1 ON lca_car_model_history (car_model_id)
;

CREATE INDEX idx_lca_car_model_history_2 ON lca_car_model_history (changed_by)
;

ALTER TABLE lca_car_model_history ADD CONSTRAINT pk_lca_car_model_history PRIMARY KEY (car_model_history_id)
;

CREATE TRIGGER ti_lca_car_model_history
  BEFORE INSERT
  ON lca_car_model_history
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lca_car_model_history
  BEFORE UPDATE
  ON lca_car_model_history
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE lca_car_model_attribute_history(
 car_model_attribute_history_id Integer NOT NULL,
 car_model_history_id Integer NOT NULL,
 attribute_type Character(1) NOT NULL
        CONSTRAINT car_model_attribute_type_check CHECK (attribute_type in ('L', 'B', 'D', 'E', 'G', 'O', 'C', 'M', 'F', 'U')),
 included Boolean NOT NULL,
 value Character varying(30) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_lca_car_model_attribute_history_1 ON lca_car_model_attribute_history (car_model_history_id)
;

ALTER TABLE lca_car_model_attribute_history ADD CONSTRAINT pk_lca_car_model_attribute_history PRIMARY KEY (car_model_attribute_history_id)
;

CREATE TRIGGER ti_lca_car_model_attribute_history
  BEFORE INSERT
  ON lca_car_model_attribute_history
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lca_car_model_attribute_history
  BEFORE UPDATE
  ON lca_car_model_attribute_history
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
  c.leaser_type as leaser_type, 
  cbt.customer_business_type_name as customer_business_type_name, 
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


ALTER TABLE dpr_protocol_history ADD CONSTRAINT rel_dpr_protocol_history_3 FOREIGN KEY (kam_district_id) REFERENCES lsy_kam_district (kam_district_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_history ADD CONSTRAINT rel_dpr_protocol_history_4 FOREIGN KEY (sales_area_id) REFERENCES lsy_sales_area (sales_area_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_history ADD CONSTRAINT rel_dpr_protocol_history_5 FOREIGN KEY (protocol_owner_user_id) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_car_model_history ADD CONSTRAINT rel_dpr_protocol_car_model_history_3 FOREIGN KEY (protocol_request_car_model_id) REFERENCES dpr_protocol_request_car_model (protocol_request_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_promo_code_history ADD CONSTRAINT rel_dpr_protocol_promo_code_history_1 FOREIGN KEY (protocol_history_id) REFERENCES dpr_protocol_history (protocol_history_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_promo_code_history ADD CONSTRAINT rel_dpr_protocol_promo_code_history_2 FOREIGN KEY (promo_code_id) REFERENCES dpr_promo_code (promo_code_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_leaser_history ADD CONSTRAINT rel_dpr_protocol_leaser_history_2 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_leaser_history ADD CONSTRAINT rel_dpr_protocol_leaser_history_3 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_leaser_history ADD CONSTRAINT rel_dpr_protocol_leaser_history_1 FOREIGN KEY (protocol_leaser_id) REFERENCES dpr_protocol_leaser (protocol_leaser_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_dealer_access_history ADD CONSTRAINT rel_dpr_protocol_dealer_access_history_1 FOREIGN KEY (protocol_dealer_access_id) REFERENCES dpr_protocol_dealer_access (protocol_dealer_access_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_dealer_access_history ADD CONSTRAINT rel_dpr_protocol_dealer_access_history_2 FOREIGN KEY (dealer_id) REFERENCES dsy_dealer (dealer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_dealer_access_history ADD CONSTRAINT rel_dpr_protocol_dealer_access_history_3 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE lca_car_model_history ADD CONSTRAINT rel_lca_car_model_history_1 FOREIGN KEY (car_model_id) REFERENCES lca_car_model (car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE lca_car_model_history ADD CONSTRAINT rel_lca_car_model_history_2 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE lca_car_model_attribute_history ADD CONSTRAINT rel_lca_car_model_attribute_history_1 FOREIGN KEY (car_model_history_id) REFERENCES lca_car_model_history (car_model_history_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer_person ADD CONSTRAINT rel_dcu_customer_person_5 FOREIGN KEY (secretary_customer_person_id) REFERENCES dcu_customer_person (customer_person_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol ADD CONSTRAINT rel_dpr_protocol_9 FOREIGN KEY (last_protocol_history_id) REFERENCES dpr_protocol_history (protocol_history_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_leaser_history ADD CONSTRAINT rel_dpr_protocol_leaser_history_4 FOREIGN KEY (protocol_history_id) REFERENCES dpr_protocol_history (protocol_history_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_dealer_access_history ADD CONSTRAINT rel_dpr_protocol_dealer_access_history_4 FOREIGN KEY (protocol_history_id) REFERENCES dpr_protocol_history (protocol_history_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_car_model_history ADD CONSTRAINT rel_dpr_protocol_car_model_history_6 FOREIGN KEY (protocol_history_id) REFERENCES dpr_protocol_history (protocol_history_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;


