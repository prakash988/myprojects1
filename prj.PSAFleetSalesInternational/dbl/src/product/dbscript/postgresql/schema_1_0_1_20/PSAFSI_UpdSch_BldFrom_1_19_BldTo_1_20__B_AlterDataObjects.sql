/*
  Alter database objects

  (c) 2020 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dcu_customer_opt_in_email DROP CONSTRAINT rel_dcu_customer_opt_in_email_3;
ALTER TABLE dcu_customer_opt_in_email DROP CONSTRAINT rel_dcu_customer_opt_in_email_2;
ALTER TABLE dcu_customer_opt_in_email DROP CONSTRAINT rel_dcu_customer_opt_in_email_1;

ALTER TABLE ONLY dcu_customer_opt_in_email DROP CONSTRAINT check_dcu_customer_opt_in_email_1;

DROP TRIGGER tu_dcu_customer_opt_in_email ON dcu_customer_opt_in_email;
DROP TRIGGER ti_dcu_customer_opt_in_email ON dcu_customer_opt_in_email;

DROP INDEX idx_dcu_customer_opt_in_email_3;
DROP INDEX idx_dcu_customer_opt_in_email_2;
DROP INDEX idx_dcu_customer_opt_in_email_1;

ALTER TABLE dcu_customer_opt_in_email DROP CONSTRAINT ak_dcu_customer_opt_in_email_1;
ALTER TABLE dcu_customer_opt_in_email DROP CONSTRAINT pk_dcu_customer_opt_in_email;

DROP TABLE dcu_customer_opt_in_email;


ALTER TABLE ONLY dcu_customer DROP CONSTRAINT check_dcu_customer_2;

ALTER TABLE dcu_customer
  DROP COLUMN no_email_reason,
  DROP COLUMN email_support_type;

DROP SEQUENCE s_dcu_customer_opt_in_email;


CREATE SEQUENCE s_epr_external_protocol_promo_code
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_epr_external_protocol_promo_code_log
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_epr_external_protocol_dealer_access
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_epr_external_protocol_dealer_access_log
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_protocol_request
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_protocol_request_car_model
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;



ALTER TABLE dsy_dealer ADD frr_brs_number Character varying(10);



ALTER TABLE dpr_protocol_base_condition ADD protocol_base_condition_code Character varying(30);

begin transaction;

update dpr_protocol_base_condition 
set protocol_base_condition_code = protocol_base_condition_id::text;

commit;

ALTER TABLE dpr_protocol_base_condition ALTER COLUMN protocol_base_condition_code SET NOT NULL;

ALTER TABLE dpr_protocol_base_condition ADD CONSTRAINT ak_dpr_protocol_base_condition_3 UNIQUE (protocol_base_condition_code);



ALTER TABLE dpr_protocol_number_sequence ADD next_protocol_request_number Integer;
ALTER TABLE dpr_protocol_number_sequence ADD next_protocol_request_car_model_number Integer;
ALTER TABLE dpr_protocol_number_sequence ADD next_protocol_base_condition_number Integer;

begin transaction;

update dpr_protocol_number_sequence
set next_protocol_request_number = 1, next_protocol_request_car_model_number = 1, next_protocol_base_condition_number = 1;

commit;

ALTER TABLE dpr_protocol_number_sequence ALTER COLUMN next_protocol_request_number SET NOT NULL;
ALTER TABLE dpr_protocol_number_sequence ALTER COLUMN next_protocol_request_car_model_number SET NOT NULL;
ALTER TABLE dpr_protocol_number_sequence ALTER COLUMN next_protocol_base_condition_number SET NOT NULL;


ALTER TABLE dpr_protocol_dealer_access ADD valid_since Timestamp(3);
ALTER TABLE dpr_protocol_dealer_access ADD valid_until Timestamp(3);

begin transaction;

update dpr_protocol_dealer_access
set valid_since = (select p.valid_since from dpr_protocol p where p.protocol_id = dpr_protocol_dealer_access.protocol_id),
    valid_until = (select p.valid_until from dpr_protocol p where p.protocol_id = dpr_protocol_dealer_access.protocol_id);

commit;

ALTER TABLE dpr_protocol_dealer_access ALTER COLUMN valid_since SET NOT NULL;
ALTER TABLE dpr_protocol_dealer_access ALTER COLUMN valid_until SET NOT NULL;



ALTER TABLE esy_arcad_actor ADD frr_brs_number Character varying(10);



CREATE TABLE epr_external_protocol_promo_code(
 external_protocol_promo_code_id Integer NOT NULL,
 external_system_id Integer NOT NULL,
 protocol_promo_code_id Integer NOT NULL,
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

CREATE UNIQUE INDEX uidx_epr_external_protocol_promo_code_1 ON epr_external_protocol_promo_code (external_system_id,external_data_ident)
WHERE external_data_ident is not null
;

CREATE INDEX idx_epr_external_protocol_promo_code_1 ON epr_external_protocol_promo_code (external_system_id)
;

CREATE INDEX idx_epr_external_protocol_promo_code_2 ON epr_external_protocol_promo_code (protocol_promo_code_id)
;

CREATE INDEX idx_epr_external_protocol_promo_code_3 ON epr_external_protocol_promo_code (last_external_export_log_id)
;

ALTER TABLE epr_external_protocol_promo_code ADD CONSTRAINT pk_epr_external_protocol_promo_code PRIMARY KEY (external_protocol_promo_code_id)
;

ALTER TABLE epr_external_protocol_promo_code ADD CONSTRAINT ak_epr_external_protocol_promo_code_1 UNIQUE (external_system_id,protocol_promo_code_id)
;

CREATE TRIGGER ti_epr_external_protocol_promo_code
  BEFORE INSERT
  ON epr_external_protocol_promo_code
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_epr_external_protocol_promo_code
  BEFORE UPDATE
  ON epr_external_protocol_promo_code
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE epr_external_protocol_promo_code_log(
 external_protocol_promo_code_log_id Integer NOT NULL,
 external_system_log_id Integer NOT NULL,
 external_protocol_promo_code_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_epr_external_protocol_promo_code_log_1 ON epr_external_protocol_promo_code_log (external_system_log_id)
;

CREATE INDEX idx_epr_external_protocol_promo_code_log_2 ON epr_external_protocol_promo_code_log (external_protocol_promo_code_id)
;

ALTER TABLE epr_external_protocol_promo_code_log ADD CONSTRAINT pk_epr_external_protocol_promo_code_log PRIMARY KEY (external_protocol_promo_code_log_id)
;

ALTER TABLE epr_external_protocol_promo_code_log ADD CONSTRAINT ak_epr_external_protocol_promo_code_log_1 UNIQUE (external_system_log_id,external_protocol_promo_code_id)
;

CREATE TRIGGER ti_epr_external_protocol_promo_code_log
  BEFORE INSERT
  ON epr_external_protocol_promo_code_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_epr_external_protocol_promo_code_log
  BEFORE UPDATE
  ON epr_external_protocol_promo_code_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE epr_external_protocol_dealer_access(
 external_protocol_dealer_access_id Integer NOT NULL,
 external_system_id Integer NOT NULL,
 protocol_dealer_access_id Integer NOT NULL,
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

CREATE UNIQUE INDEX uidx_epr_external_protocol_dealer_access_1 ON epr_external_protocol_dealer_access (external_system_id,external_data_ident)
WHERE external_data_ident is not null
;

CREATE INDEX idx_epr_external_protocol_dealer_access_1 ON epr_external_protocol_dealer_access (external_system_id)
;

CREATE INDEX idx_epr_external_protocol_dealer_access_2 ON epr_external_protocol_dealer_access (protocol_dealer_access_id)
;

CREATE INDEX idx_epr_external_protocol_dealer_access_3 ON epr_external_protocol_dealer_access (last_external_export_log_id)
;

ALTER TABLE epr_external_protocol_dealer_access ADD CONSTRAINT pk_epr_external_protocol_dealer_access PRIMARY KEY (external_protocol_dealer_access_id)
;

ALTER TABLE epr_external_protocol_dealer_access ADD CONSTRAINT ak_epr_external_protocol_dealer_access_1 UNIQUE (external_system_id,protocol_dealer_access_id)
;

CREATE TRIGGER ti_epr_external_protocol_dealer_access
  BEFORE INSERT
  ON epr_external_protocol_dealer_access
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_epr_external_protocol_dealer_access
  BEFORE UPDATE
  ON epr_external_protocol_dealer_access
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE epr_external_protocol_dealer_access_log(
 external_protocol_dealer_access_log_id Integer NOT NULL,
 external_system_log_id Integer NOT NULL,
 external_protocol_dealer_access_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_epr_external_protocol_dealer_access_log_1 ON epr_external_protocol_dealer_access_log (external_system_log_id)
;

CREATE INDEX idx_epr_external_protocol_dealer_access_log_2 ON epr_external_protocol_dealer_access_log (external_protocol_dealer_access_id)
;

ALTER TABLE epr_external_protocol_dealer_access_log ADD CONSTRAINT pk_epr_external_protocol_dealer_access_log PRIMARY KEY (external_protocol_dealer_access_log_id)
;

ALTER TABLE epr_external_protocol_dealer_access_log ADD CONSTRAINT ak_epr_external_protocol_dealer_access_log_1 UNIQUE (external_system_log_id,external_protocol_dealer_access_id)
;

CREATE TRIGGER ti_epr_external_protocol_dealer_access_log
  BEFORE INSERT
  ON epr_external_protocol_dealer_access_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_epr_external_protocol_dealer_access_log
  BEFORE UPDATE
  ON epr_external_protocol_dealer_access_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_request(
 protocol_request_id Integer NOT NULL,
 protocol_id Integer NOT NULL,
 protocol_request_code Character varying(30) NOT NULL,
 protocol_request_type Character(1) NOT NULL
        CONSTRAINT protocol_request_type_check CHECK (protocol_request_type in ('R', 'S', 'B')),
 protocol_base_condition_id Integer NOT NULL,
 valid_since Timestamp(3) NOT NULL,
 valid_until Timestamp(3) NOT NULL,
 protocol_request_state Character(1) NOT NULL
        CONSTRAINT protocol_request_state_check CHECK (protocol_request_state in ('C', 'W', 'A', 'R')),
 responsible_user_id Integer,
 original_valid_since Timestamp(3) NOT NULL,
 created_by Integer NOT NULL,
 created_at Timestamp(3) NOT NULL,
 changed_by Integer NOT NULL,
 chnaged_by Timestamp(3) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_request_1 ON dpr_protocol_request (protocol_id)
;

CREATE INDEX idx_dpr_protocol_request_2 ON dpr_protocol_request (protocol_base_condition_id)
;

CREATE INDEX idx_dpr_protocol_request_3 ON dpr_protocol_request (responsible_user_id)
;

CREATE INDEX idx_dpr_protocol_request_4 ON dpr_protocol_request (created_by)
;

CREATE INDEX idx_dpr_protocol_request_5 ON dpr_protocol_request (changed_by)
;

ALTER TABLE dpr_protocol_request ADD CONSTRAINT pk_dpr_protocol_request PRIMARY KEY (protocol_request_id)
;

ALTER TABLE dpr_protocol_request ADD CONSTRAINT ak_dpr_protocol_request_1 UNIQUE (protocol_request_code)
;

CREATE TRIGGER ti_dpr_protocol_request
  BEFORE INSERT
  ON dpr_protocol_request
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_request
  BEFORE UPDATE
  ON dpr_protocol_request
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


CREATE TABLE dpr_protocol_request_car_model(
 protocol_request_car_model_id Integer NOT NULL,
 protocol_request_id Integer NOT NULL,
 protocol_request_car_model_code Character varying(30) NOT NULL,
 protocol_car_model_id Integer,
 protocol_base_condition_car_model_id Integer,
 current_car_count Integer,
 current_discount Numeric(4,2),
 valid_since Timestamp(3),
 valid_until Timestamp(3),
 transform_type Bigint,
 requested_car_count Integer,
 requested_discount Numeric(4,2),
 comment Text,
 state Character(1) NOT NULL
        CONSTRAINT protocol_request_car_model_state_check CHECK (state in ('N', 'P', 'R', 'A')),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dpr_protocol_request_car_model_1 CHECK ((protocol_car_model_id is not null and protocol_base_condition_car_model_id is null) or
(protocol_car_model_id is null and protocol_base_condition_car_model_id is not null)),
  CONSTRAINT check_dpr_protocol_request_car_model_2 CHECK ((state = 'N' and valid_since is null and valid_until is null and transform_type is null and requested_car_count is null and requested_discount is null) or
(state <> 'N' and valid_since is not null and valid_until is not null and transform_type is not null))
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_request_car_model_1 ON dpr_protocol_request_car_model (protocol_request_id)
;

CREATE INDEX idx_dpr_protocol_request_car_model_2 ON dpr_protocol_request_car_model (protocol_car_model_id)
;

CREATE INDEX idx_dpr_protocol_request_car_model_3 ON dpr_protocol_request_car_model (protocol_base_condition_car_model_id)
;

ALTER TABLE dpr_protocol_request_car_model ADD CONSTRAINT pk_dpr_protocol_request_car_model PRIMARY KEY (protocol_request_car_model_id)
;

ALTER TABLE dpr_protocol_request_car_model ADD CONSTRAINT ak_dpr_protocol_request_car_model_1 UNIQUE (protocol_request_car_model_code)
;

CREATE TRIGGER ti_dpr_protocol_request_car_model
  BEFORE INSERT
  ON dpr_protocol_request_car_model
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_request_car_model
  BEFORE UPDATE
  ON dpr_protocol_request_car_model
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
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
  npbccmb.dependent_value_from as default_discount,  
  prcm.comment as comment,  
  prcm.state as state  

from dpr_protocol_request_car_model prcm
     join dpr_protocol_request pr on (pr.protocol_request_id = prcm.protocol_request_id)
     left outer join dpr_protocol_car_model pcm on (pcm.protocol_car_model_id = prcm.protocol_car_model_id)
     left outer join dpr_protocol_base_condition_car_model pbccm on (pbccm.protocol_base_condition_car_model_id = coalesce(pcm.protocol_base_condition_car_model_id, prcm.protocol_base_condition_car_model_id))
     left outer join lca_car_model cm on (cm.car_model_id = pbccm.car_model_id)        
     left outer join dpr_protocol_base_condition_car_model npbccm on (npbccm.protocol_base_condition_id = pr.protocol_base_condition_id and npbccm.car_model_id = cm.car_model_id)
     left outer join dpr_protocol_base_condition_car_model_bonus npbccmb on (npbccmb.protocol_base_condition_car_model_id = npbccm.protocol_base_condition_car_model_id and npbccmb.is_default = true) 
;


DROP VIEW v_contact_for_grid
;
CREATE VIEW v_contact_for_grid
 AS
select
  c.contact_id as contact_id,   
  coalesce(dmm.market_id, cu.market_id) as market_id,        
  dmm.mandant_id as mandant_id,
  dmm.market_mandant_id as market_mandant_id,
  coalesce(dmk.market_name, cumk.market_name) as market_name,
  dmd.mandant_code as mandant_code,
  d.dealer_id as dealer_id,                                                       
  cu.customer_id as customer_id,  
  case when d.dealer_id is not null then 'D' when cu.customer_id is not null then 'C' else null end as contact_target_type,                                                    
  cu.customer_national_ident as contact_target_number,
  coalesce(d.dealer_name, cu.customer_legal_name) as contact_target_name,
  coalesce(d.dealer_number, coalesce(cu.customer_national_ident, substring(cu.customer_legal_name, 1, 3))) as contact_target_title,
  coalesce(d.zip, cu.zip) as contact_target_zip,
  coalesce(d.city, cu.city) as contact_target_city,
  cuc.customer_classification_name as customer_classification_name,   
  resolveContactTrafficLight(c.contact_state, c.contact_start_date) as traffic_light,
  c.contact_type as contact_type,
  c.contact_state as contact_state,
  cc.contact_category_name as contact_category_name,
  c.contact_start_date as contact_start_date,
  c.contact_end_date as contact_end_date,
  c.responsible_user_id as responsible_user_id,     
  resolveDisplayName(cru.first_name, cru.last_name) as responsible_user_name,
  resolveDisplayName(ccu.first_name, ccu.last_name) as contact_created_by_user_name,
  c.contact_created_at as contact_created_at,
  resolveContactParticipants(c.contact_id) as contact_participants,
  cu.customer_buy_phase_state as customer_buy_phase_state, 
  c.is_confidential as is_confidential
   
from dco_contact c
     left outer join dsy_dealer d on (d.dealer_id = c.dealer_id)
	 left outer join lsy_market_mandant dmm on (dmm.market_mandant_id = d.market_mandant_id)
	 left outer join lsy_market dmk on (dmk.market_id = dmm.market_id)
	 left outer join lsy_mandant dmd on (dmd.mandant_id = dmm.mandant_id)
     left outer join dcu_customer cu on (cu.customer_id = c.customer_id)
	 left outer join lsy_market cumk on (cumk.market_id = cu.market_id)
     left outer join lcu_customer_classification cuc on (cuc.customer_classification_id = cu.customer_classification_id)     
     join dsy_user ccu on (ccu.user_id = c.contact_created_by)    
     join dsy_user cru on (cru.user_id = c.responsible_user_id)
     join dco_contact_category cc on (cc.contact_category_id = c.contact_category_id) 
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
  c.street as street,
  c.street_number as street_number,
  c.city as city,
  c.zip as zip,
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
  cc.customer_classification_name as customer_classification_name, 
  c.customer_buy_phase_state as customer_buy_phase_state,
  case when c.customer_care_type = 'K' then true else false end as is_direct_customer_care,
  resolveCustomerRelationType(c.customer_id) as customer_relation_type, 
  c.vehicle_annual_demand as vehicle_annual_demand, 
  c.vehicle_annual_demand_for_mandant as vehicle_annual_demand_for_mandant,  
  (select sum(cvs.total_vehicle_count) from dcu_customer_vehicle_segment cvs where cvs.customer_id = c.customer_id) as vehicle_count
  
from dcu_customer c 
     join lsy_market mk on (mk.market_id = c.market_id)
     left outer join lsy_kam_district kamd on (kamd.kam_district_id = coalesce(c.preferred_kam_district_id, c.kam_district_id))
     left outer join dsy_user_kam_district kamud on (kamud.kam_district_id = kamd.kam_district_id)
     left outer join dsy_user kamu on (kamu.user_id = kamud.user_id)   
     left outer join lcu_customer_classification cc on (cc.customer_classification_id = c.customer_classification_id)
;


ALTER TABLE epr_external_protocol_promo_code ADD CONSTRAINT rel_epr_external_protocol_promo_code_1 FOREIGN KEY (external_system_id) REFERENCES lsy_external_system (external_system_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE epr_external_protocol_promo_code ADD CONSTRAINT rel_epr_external_protocol_promo_code_2 FOREIGN KEY (protocol_promo_code_id) REFERENCES dpr_protocol_promo_code (protocol_promo_code_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE epr_external_protocol_promo_code_log ADD CONSTRAINT rel_epr_external_protocol_promo_code_log_1 FOREIGN KEY (external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE epr_external_protocol_promo_code_log ADD CONSTRAINT rel_epr_external_protocol_promo_code_log_2 FOREIGN KEY (external_protocol_promo_code_id) REFERENCES epr_external_protocol_promo_code (external_protocol_promo_code_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE epr_external_protocol_promo_code ADD CONSTRAINT rel_epr_external_protocol_promo_code_3 FOREIGN KEY (last_external_export_log_id) REFERENCES epr_external_protocol_promo_code_log (external_protocol_promo_code_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE epr_external_protocol_dealer_access_log ADD CONSTRAINT rel_epr_external_protocol_log_3 FOREIGN KEY (external_protocol_dealer_access_id) REFERENCES epr_external_protocol_dealer_access (external_protocol_dealer_access_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE epr_external_protocol_dealer_access_log ADD CONSTRAINT rel_epr_external_protocol_dealer_access_log_1 FOREIGN KEY (external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE epr_external_protocol_dealer_access ADD CONSTRAINT rel_epr_external_protocol_dealer_access_1 FOREIGN KEY (external_system_id) REFERENCES lsy_external_system (external_system_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE epr_external_protocol_dealer_access ADD CONSTRAINT rel_epr_external_protocol_dealer_access_2 FOREIGN KEY (protocol_dealer_access_id) REFERENCES dpr_protocol_dealer_access (protocol_dealer_access_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE epr_external_protocol_dealer_access ADD CONSTRAINT rel_epr_external_protocol_dealer_access_3 FOREIGN KEY (last_external_export_log_id) REFERENCES epr_external_protocol_dealer_access_log (external_protocol_dealer_access_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_request ADD CONSTRAINT rel_dpr_protocol_request_1 FOREIGN KEY (protocol_id) REFERENCES dpr_protocol (protocol_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_request ADD CONSTRAINT rel_dpr_protocol_request_2 FOREIGN KEY (protocol_base_condition_id) REFERENCES dpr_protocol_base_condition (protocol_base_condition_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_request ADD CONSTRAINT rel_dpr_protocol_request_3 FOREIGN KEY (responsible_user_id) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_request ADD CONSTRAINT rel_dpr_protocol_request_4 FOREIGN KEY (created_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_request ADD CONSTRAINT rel_dpr_protocol_request_5 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_request_car_model ADD CONSTRAINT rel_dpr_protocol_request_car_model_1 FOREIGN KEY (protocol_request_id) REFERENCES dpr_protocol_request (protocol_request_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_request_car_model ADD CONSTRAINT rel_dpr_protocol_request_car_model_2 FOREIGN KEY (protocol_car_model_id) REFERENCES dpr_protocol_car_model (protocol_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_request_car_model ADD CONSTRAINT rel_dpr_protocol_request_car_model_3 FOREIGN KEY (protocol_base_condition_car_model_id) REFERENCES dpr_protocol_base_condition_car_model (protocol_base_condition_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

