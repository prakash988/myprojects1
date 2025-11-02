/*
  Alter database objects

  (c) 2020 Baader Computer, Roman Kunovsky

*/

CREATE SEQUENCE s_lca_car_brand
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_protocol_request_dealer_person
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_protocol_request_car_pool
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_lca_car_segment
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dca_car_segment_configuration
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dca_car_brand_configuration
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dcu_customer_car_pool_profile
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dcu_customer_car_pool
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_protocol_request_car_pool_profile
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;



ALTER TABLE dpr_protocol_request ADD comment Text;

CREATE TABLE lca_car_brand(
 car_brand_id Integer NOT NULL,
 car_brand_code Character varying(30) NOT NULL,
 car_brand_name Character varying(50) NOT NULL,
 external_car_brand_code Character varying(30),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

ALTER TABLE lca_car_brand ADD CONSTRAINT pk_lca_car_brand PRIMARY KEY (car_brand_id)
;

ALTER TABLE lca_car_brand ADD CONSTRAINT ak_lca_car_brand_1 UNIQUE (car_brand_code)
;

ALTER TABLE lca_car_brand ADD CONSTRAINT ak_lca_car_brand_2 UNIQUE (car_brand_name)
;

CREATE TRIGGER ti_lca_car_brand
  BEFORE INSERT
  ON lca_car_brand
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lca_car_brand
  BEFORE UPDATE
  ON lca_car_brand
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_request_dealer_person(
 protocol_request_dealer_person_id Integer NOT NULL,
 protocol_request_id Integer NOT NULL,
 dealer_person_ident Character varying(30) NOT NULL,
 first_name Character varying(100),
 last_name Character varying(100),
 phone Character varying(20),
 email Character varying(100),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE UNIQUE INDEX uidx_dpr_protocol_request_dealer_person_1 ON dpr_protocol_request_dealer_person (protocol_request_id)
;

ALTER TABLE dpr_protocol_request_dealer_person ADD CONSTRAINT pk_dpr_protocol_request_dealer_person PRIMARY KEY (protocol_request_dealer_person_id)
;

CREATE TRIGGER ti_dpr_protocol_request_dealer_person
  BEFORE INSERT
  ON dpr_protocol_request_dealer_person
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_request_dealer_person
  BEFORE UPDATE
  ON dpr_protocol_request_dealer_person
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_request_car_pool_profile(
 protocol_request_car_pool_profile_id Integer NOT NULL,
 protocol_request_id Integer NOT NULL,
 total_car_count Integer,
 zero_total_count_reason Text,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE UNIQUE INDEX uidx_dpr_protocol_request_car_pool_profile_1 ON dpr_protocol_request_car_pool_profile (protocol_request_id)
;

ALTER TABLE dpr_protocol_request_car_pool_profile ADD CONSTRAINT pk_dpr_protocol_request_car_pool_profile PRIMARY KEY (protocol_request_car_pool_profile_id)
;

CREATE TRIGGER ti_dpr_protocol_request_car_pool_profile
  BEFORE INSERT
  ON dpr_protocol_request_car_pool_profile
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_request_car_pool_profile
  BEFORE UPDATE
  ON dpr_protocol_request_car_pool_profile
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_request_car_pool(
 protocol_request_car_pool_id Integer NOT NULL,
 protocol_request_car_pool_profile_id Integer NOT NULL,
 car_brand_id Integer,
 car_brand_name Character varying(50),
 passenger_car_count Integer,
 commercial_car_count Integer,
 total_car_count Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dpr_protocol_request_car_pool_car_brand_1 CHECK ((car_brand_id is not null and car_brand_name is null) or
(car_brand_id is null and car_brand_name is not null)
)
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_request_car_pool_1 ON dpr_protocol_request_car_pool (protocol_request_car_pool_profile_id)
;

CREATE INDEX idx_dpr_protocol_request_car_pool_2 ON dpr_protocol_request_car_pool (car_brand_id)
;

ALTER TABLE dpr_protocol_request_car_pool ADD CONSTRAINT pk_dpr_protocol_request_car_pool PRIMARY KEY (protocol_request_car_pool_id)
;

CREATE TRIGGER ti_dpr_protocol_request_car_pool
  BEFORE INSERT
  ON dpr_protocol_request_car_pool
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_request_car_pool
  BEFORE UPDATE
  ON dpr_protocol_request_car_pool
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_request_solicitation(
 protocol_request_id Integer NOT NULL,
 country_iso2_code Character varying(2) NOT NULL,
 psa_brand_code Character varying(30) NOT NULL,
 currency_name Character varying(30) NOT NULL,
 financing_mode_name Character varying(30),
 is_psa_financing Character varying(30) NOT NULL,
 promo_code Character varying(30),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE UNIQUE INDEX uidx_dpr_protocol_request_solicitation_1 ON dpr_protocol_request_solicitation (protocol_request_id)
;

ALTER TABLE dpr_protocol_request_solicitation ADD CONSTRAINT pk_dpr_protocol_request_solicitation PRIMARY KEY (protocol_request_id)
;

CREATE TRIGGER ti_dpr_protocol_request_solicitation
  BEFORE INSERT
  ON dpr_protocol_request_solicitation
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_request_solicitation
  BEFORE UPDATE
  ON dpr_protocol_request_solicitation
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE lca_car_segment(
 car_segment_id Integer NOT NULL,
 car_segment_code Character varying(30) NOT NULL,
 car_segment_name Character varying(100) NOT NULL,
 is_estimated_total Boolean NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

ALTER TABLE lca_car_segment ADD CONSTRAINT pk_lca_car_segment PRIMARY KEY (car_segment_id)
;

ALTER TABLE lca_car_segment ADD CONSTRAINT ak_lca_car_segment_1 UNIQUE (car_segment_code)
;

ALTER TABLE lca_car_segment ADD CONSTRAINT ak_lca_car_segment_2 UNIQUE (car_segment_name)
;

CREATE TRIGGER ti_lca_car_segment
  BEFORE INSERT
  ON lca_car_segment
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lca_car_segment
  BEFORE UPDATE
  ON lca_car_segment
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dca_car_segment_configuration(
 car_segment_configuration_id Integer NOT NULL,
 year Integer NOT NULL
        CONSTRAINT year_check CHECK ((year >= 1900) and (year <= 2100) ),
 car_segment_id Integer NOT NULL,
 sort_order Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dca_car_segment_configuration_1 ON dca_car_segment_configuration (car_segment_id)
;

ALTER TABLE dca_car_segment_configuration ADD CONSTRAINT pk_dca_car_segment_configuration PRIMARY KEY (car_segment_configuration_id)
;

ALTER TABLE dca_car_segment_configuration ADD CONSTRAINT ak_dca_car_segment_configuration_1 UNIQUE (year,car_segment_id)
;

ALTER TABLE dca_car_segment_configuration ADD CONSTRAINT ak_dca_car_segment_configuration_2 UNIQUE (year,sort_order)
;

CREATE TRIGGER ti_dca_car_segment_configuration
  BEFORE INSERT
  ON dca_car_segment_configuration
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dca_car_segment_configuration
  BEFORE UPDATE
  ON dca_car_segment_configuration
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dca_car_brand_configuration(
 car_brand_configuration_id Integer NOT NULL,
 market_id Integer NOT NULL,
 year Integer NOT NULL
        CONSTRAINT year_check CHECK ((year >= 1900) and (year <= 2100) ),
 car_brand_id Integer NOT NULL,
 sort_order Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dca_car_brand_configuration_1 ON dca_car_brand_configuration (market_id)
;

CREATE INDEX idx_dca_car_brand_configuration_2 ON dca_car_brand_configuration (car_brand_id)
;

ALTER TABLE dca_car_brand_configuration ADD CONSTRAINT pk_dca_car_brand_configuration PRIMARY KEY (car_brand_configuration_id)
;

ALTER TABLE dca_car_brand_configuration ADD CONSTRAINT ak_dca_car_brand_configuration_1 UNIQUE (market_id,year,car_brand_id)
;

ALTER TABLE dca_car_brand_configuration ADD CONSTRAINT ak_dca_car_brand_configuration_2 UNIQUE (market_id,year,sort_order)
;

CREATE TRIGGER ti_dca_car_brand_configuration
  BEFORE INSERT
  ON dca_car_brand_configuration
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dca_car_brand_configuration
  BEFORE UPDATE
  ON dca_car_brand_configuration
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dcu_customer_car_pool_profile(
 customer_car_pool_profile_id Integer NOT NULL,
 customer_id Integer NOT NULL,
 year Integer NOT NULL
        CONSTRAINT year_check CHECK ((year >= 1900) and (year <= 2100) ),
 passenger_car_lifetime Integer,
 annual_passenger_car_mileage Integer,
 commercial_car_lifetime Integer,
 annual_commercial_car_mileage Integer,
 total_annual_demand Integer,
 peugeot_annual_demand Integer,
 citroen_annual_demand Integer,
 ds_annual_demand Integer,
 opel_annual_demand Integer,
 financing_type_id Integer,
 financing_provider_id Integer,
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

CREATE INDEX idx_dcu_customer_car_pool_profile_1 ON dcu_customer_car_pool_profile (customer_id)
;

CREATE INDEX idx_dcu_customer_car_pool_profile_2 ON dcu_customer_car_pool_profile (financing_type_id)
;

CREATE INDEX idx_dcu_customer_car_pool_profile_3 ON dcu_customer_car_pool_profile (financing_provider_id)
;

CREATE INDEX idx_dcu_customer_car_pool_profile_4 ON dcu_customer_car_pool_profile (changed_by)
;

ALTER TABLE dcu_customer_car_pool_profile ADD CONSTRAINT pk_dcu_customer_car_pool_profile PRIMARY KEY (customer_car_pool_profile_id)
;

ALTER TABLE dcu_customer_car_pool_profile ADD CONSTRAINT ak_dcu_customer_car_pool_profile_1 UNIQUE (customer_id,year)
;

CREATE TRIGGER ti_dcu_customer_car_pool_profile
  BEFORE INSERT
  ON dcu_customer_car_pool_profile
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dcu_customer_car_pool_profile
  BEFORE UPDATE
  ON dcu_customer_car_pool_profile
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dcu_customer_car_pool(
 customer_car_pool_id Integer NOT NULL,
 customer_car_pool_profile_id Integer NOT NULL,
 car_brand_id Integer,
 is_total Boolean NOT NULL,
 car_segment_id Integer NOT NULL,
 car_count Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dcu_customer_car_pool_1 CHECK ((is_total = true and car_brand_id is null) or
(is_total = false and car_brand_id is not null) )
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dcu_customer_car_pool_1 ON dcu_customer_car_pool (customer_car_pool_profile_id)
;

CREATE INDEX idx_dcu_customer_car_pool_2 ON dcu_customer_car_pool (car_brand_id)
;

CREATE INDEX idx_dcu_customer_car_pool_3 ON dcu_customer_car_pool (car_segment_id)
;

ALTER TABLE dcu_customer_car_pool ADD CONSTRAINT pk_dcu_customer_car_pool PRIMARY KEY (customer_car_pool_id)
;

CREATE TRIGGER ti_dcu_customer_car_pool
  BEFORE INSERT
  ON dcu_customer_car_pool
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dcu_customer_car_pool
  BEFORE UPDATE
  ON dcu_customer_car_pool
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

CREATE VIEW v_kam_district_for_grid
 AS
select 
  kd.kam_district_id as kam_district_id,
  mk.market_id as market_id,
  mk.market_name as market_name,
  kd.kam_district_name as kam_district_name,
  ukd.user_id as responsible_user_id,
  resolveDisplayName(u.first_name, u.last_name) as responsible_user_name,
  (select string_agg(zkd.zip_rule || '*', ', ') from lsy_zip_kam_district zkd where zkd.kam_district_id = kd.kam_district_id and zkd.included = true) as included_zip_rules,
  (select string_agg(zkd.zip_rule || '*', ', ') from lsy_zip_kam_district zkd where zkd.kam_district_id = kd.kam_district_id and zkd.included = false) as excluded_zip_rules
    
from lsy_kam_district kd
     join lsy_market mk on (mk.market_id = kd.market_id)  
     left outer join dsy_user_kam_district ukd on (ukd.kam_district_id = kd.kam_district_id)
     left outer join dsy_user u on (u.user_id = ukd.user_id)
;

CREATE VIEW v_protocol_request_for_grid
 AS
select
  pr.protocol_request_id as protocol_request_id,
  mm.market_id as market_id,
  mm.mandant_id as mandant_id,
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,
  pr.protocol_request_code as protocol_request_code,
  pr.protocol_request_type as protocol_request_type,
  pt.protocol_type_name as  protocol_type_name,
  pt.protocol_level as protocol_level,
  pt.protocol_sales_type as prtoocol_sales_type,
  (select string_agg(pc.promo_code, ', ' order by pc.promo_code)
   from dpr_protocol_promo_code ppc       
        join dpr_promo_code pc on (pc.promo_code_id = ppc.promo_code_id) 
   where ppc.protocol_id = p.protocol_id) as promo_codes,
  (select string_agg(pc.promo_code_name, ', ' order by pc.promo_code)
   from dpr_protocol_promo_code ppc       
        join dpr_promo_code pc on (pc.promo_code_id = ppc.promo_code_id) 
   where ppc.protocol_id = p.protocol_id) as promo_code_names,
  c.customer_id as customer_id,           
  c.customer_code as customer_code,
  c.customer_national_ident as customer_national_ident,
  c.customer_legal_name as customer_legal_name,
  d.dealer_id as dealer_id,
  d.dealer_number as dealer_number,
  d.dealer_name as dealer_name,
  (select count(*) from dpr_protocol_request_car_model prcm where prcm.protocol_request_id = pr.protocol_request_id) as car_model_count,
  c.vehicle_annual_demand as vehicle_annual_demand,
  pr.comment as comment,
  pr.protocol_request_state as protocol_request_state,
  pr.created_at as created_at,
  pr.created_by as created_by,
  resolveDisplayName(ru.first_name, ru.last_name) as responsible_user_name

from dpr_protocol_request pr
     join dpr_protocol p on (p.protocol_id = pr.protocol_id)
     join dcu_customer c on (c.customer_id = p.customer_id)
     left outer join dsy_dealer d on (d.dealer_id = pr.dealer_id)
     join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = p.protocol_base_condition_id)
     join dpr_protocol_type pt on (pt.protocol_type_id = pbc.protocol_type_id)
     join lsy_market_mandant mm on (mm.market_mandant_id = pt.market_mandant_id)  
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)
     left outer join dsy_user ru on (ru.user_id = pr.responsible_user_id) 




;


ALTER TABLE ONLY dpr_protocol_request_car_model DROP CONSTRAINT check_dpr_protocol_request_car_model_1
;
ALTER TABLE dpr_protocol_request_car_model ADD CONSTRAINT check_dpr_protocol_request_car_model_1 CHECK (((protocol_car_model_id is not null or protocol_base_condition_car_model_id is not null) and (car_model_id is null)) or
(protocol_car_model_id is null and protocol_base_condition_car_model_id is null and car_model_id is not null and state in ('N', 'R')))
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
  coalesce(
	  (select count(*) 
	   from dpr_protocol_request_car_model prcm 
	        join dpr_protocol_request pr on (pr.protocol_request_id = prcm.protocol_request_id)
	   where prcm.protocol_car_model_id = pcm.protocol_car_model_id and pr.protocol_request_state in ('C', 'W') and prcm.state in ('P', 'A')), 0) as request_count,  
  pcm.change_date as protocol_car_model_change_date                        

from dpr_protocol_car_model pcm
     join dpr_protocol_base_condition_car_model pbccm on (pbccm.protocol_base_condition_car_model_id = pcm.protocol_base_condition_car_model_id)
     join lca_car_model cm on (cm.car_model_id = pbccm.car_model_id)
;



ALTER TABLE dpr_protocol_request_dealer_person ADD CONSTRAINT rel_dpr_protocol_request_dealer_person_1 FOREIGN KEY (protocol_request_id) REFERENCES dpr_protocol_request (protocol_request_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_request_car_pool_profile ADD CONSTRAINT rel_dpr_protocol_request_car_pool_profile_1 FOREIGN KEY (protocol_request_id) REFERENCES dpr_protocol_request (protocol_request_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_request_car_pool ADD CONSTRAINT rel_dpr_protocol_request_car_pool_1 FOREIGN KEY (protocol_request_car_pool_profile_id) REFERENCES dpr_protocol_request_car_pool_profile (protocol_request_car_pool_profile_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_request_car_pool ADD CONSTRAINT rel_dpr_protocol_request_car_pool_2 FOREIGN KEY (car_brand_id) REFERENCES lca_car_brand (car_brand_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_request_solicitation ADD CONSTRAINT rel_dpr_protocol_request_solicitation_1 FOREIGN KEY (protocol_request_id) REFERENCES dpr_protocol_request (protocol_request_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dca_car_segment_configuration ADD CONSTRAINT rel_dca_car_segment_configuration_1 FOREIGN KEY (car_segment_id) REFERENCES lca_car_segment (car_segment_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dca_car_brand_configuration ADD CONSTRAINT rel_dca_car_brand_configuration_1 FOREIGN KEY (market_id) REFERENCES lsy_market (market_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dca_car_brand_configuration ADD CONSTRAINT rel_dca_car_brand_configuration_2 FOREIGN KEY (car_brand_id) REFERENCES lca_car_brand (car_brand_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer_car_pool_profile ADD CONSTRAINT rel_dcu_customer_car_pool_profile_1 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer_car_pool_profile ADD CONSTRAINT rel_dcu_customer_car_pool_profile_2 FOREIGN KEY (financing_type_id) REFERENCES lsy_financing_type (financing_type_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer_car_pool_profile ADD CONSTRAINT rel_dcu_customer_car_pool_profile_3 FOREIGN KEY (financing_provider_id) REFERENCES lsy_financing_provider (financing_provider_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer_car_pool_profile ADD CONSTRAINT rel_dcu_customer_car_pool_profile_4 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer_car_pool ADD CONSTRAINT rel_dcu_customer_car_pool_1 FOREIGN KEY (customer_car_pool_profile_id) REFERENCES dcu_customer_car_pool_profile (customer_car_pool_profile_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer_car_pool ADD CONSTRAINT rel_dcu_customer_car_pool_2 FOREIGN KEY (car_brand_id) REFERENCES lca_car_brand (car_brand_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer_car_pool ADD CONSTRAINT rel_dcu_customer_car_pool_3 FOREIGN KEY (car_segment_id) REFERENCES lca_car_segment (car_segment_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
