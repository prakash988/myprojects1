/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/

CREATE SEQUENCE s_dbo_bonus
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dbo_bonus_number_sequence
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dbo_bonus_customer
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dbo_bonus_protocol
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dbo_bonus_level
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


CREATE TABLE dbo_bonus(
 bonus_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 kam_district_id Integer,
 sales_area_id Integer,
 bonus_perimeter Character(1) NOT NULL
        CONSTRAINT bonus_perimeter_check CHECK (bonus_perimeter in ('L', 'N', 'I')),
 bonus_code Character varying(30) NOT NULL,
 bonus_name Character varying(100) NOT NULL,
 bonus_short_name Character varying(50) NOT NULL,
 valid_since Timestamp(3) NOT NULL,
 valid_until Timestamp(3) NOT NULL,
 bonus_type Character(1) NOT NULL
        CONSTRAINT bonus_type_check CHECK (bonus_type in ('V', 'R', 'L')),
 bonus_state Character(1) NOT NULL
        CONSTRAINT bonus_state_check CHECK (bonus_state in ('P', 'L', 'A', 'E')),
 bonus_recipient_type Character(1) NOT NULL
        CONSTRAINT bonus_recipient_type_check CHECK (bonus_recipient_type in ('C', 'D')),
 reference_date_type Character(1) NOT NULL
        CONSTRAINT bonus_reference_date_type_check CHECK (reference_date_type in ('F', 'O', 'D', 'R')),
 payment_date Timestamp(3),
 total_amount Numeric(10,2),
 bonus_calculation_type Character(1) NOT NULL
        CONSTRAINT bonus_calculation_type_check CHECK (bonus_calculation_type in ('C', 'G', 'L', 'P')),
 comment Text,
 internal_comment Text,
 created_by Integer NOT NULL,
 created_at Timestamp(3) NOT NULL,
 changed_by Integer NOT NULL,
 changed_at Timestamp(3) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dbo_bonus_1 CHECK ((bonus_perimeter in ('N', 'I') and kam_district_id is not null and sales_area_id is null) or 
(bonus_perimeter = 'L' and kam_district_id is null and sales_area_id is not null))
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dbo_bonus_1 ON dbo_bonus (market_mandant_id)
;

CREATE INDEX idx_dbo_bonus_2 ON dbo_bonus (kam_district_id)
;

CREATE INDEX idx_dbo_bonus_3 ON dbo_bonus (sales_area_id)
;

CREATE INDEX idx_dbo_bonus_4 ON dbo_bonus (created_by)
;

CREATE INDEX idx_dbo_bonus_5 ON dbo_bonus (changed_by)
;

ALTER TABLE dbo_bonus ADD CONSTRAINT pk_dbo_bonus PRIMARY KEY (bonus_id)
;

ALTER TABLE dbo_bonus ADD CONSTRAINT ak_dbo_bonus_1 UNIQUE (bonus_code)
;

ALTER TABLE dbo_bonus ADD CONSTRAINT ak_dbo_bonus_2 UNIQUE (market_mandant_id,bonus_short_name)
;

CREATE TRIGGER ti_dbo_bonus
  BEFORE INSERT
  ON dbo_bonus
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dbo_bonus
  BEFORE UPDATE
  ON dbo_bonus
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dbo_bonus_number_sequence(
 bonus_number_sequence_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 year Integer NOT NULL
        CONSTRAINT year_check CHECK ((year >= 1900) and (year <= 2100) ),
 next_bonus_number Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dbo_bonus_number_sequence_1 ON dbo_bonus_number_sequence (market_mandant_id)
;

ALTER TABLE dbo_bonus_number_sequence ADD CONSTRAINT pk_dbo_bonus_number_sequence PRIMARY KEY (bonus_number_sequence_id)
;

ALTER TABLE dbo_bonus_number_sequence ADD CONSTRAINT ak_dbo_bonus_number_sequence_1 UNIQUE (market_mandant_id,year)
;

CREATE TRIGGER ti_dbo_bonus_number_sequence
  BEFORE INSERT
  ON dbo_bonus_number_sequence
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dbo_bonus_number_sequence
  BEFORE UPDATE
  ON dbo_bonus_number_sequence
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dbo_bonus_customer(
 bonus_customer_id Integer NOT NULL,
 bonus_id Integer NOT NULL,
 customer_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dbo_bonus_customer_1 ON dbo_bonus_customer (bonus_id)
;

CREATE INDEX idx_dbo_bonus_customer_2 ON dbo_bonus_customer (customer_id)
;

ALTER TABLE dbo_bonus_customer ADD CONSTRAINT pk_dbo_bonus_customer PRIMARY KEY (bonus_customer_id)
;

ALTER TABLE dbo_bonus_customer ADD CONSTRAINT ak_dbo_bonus_customer_1 UNIQUE (bonus_id,customer_id)
;

CREATE TRIGGER ti_dbo_bonus_customer
  BEFORE INSERT
  ON dbo_bonus_customer
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dbo_bonus_customer
  BEFORE UPDATE
  ON dbo_bonus_customer
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dbo_bonus_protocol(
 bonus_protocol_id Integer NOT NULL,
 bonus_id Integer NOT NULL,
 protocol_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dbo_bonus_protocol_1 ON dbo_bonus_protocol (bonus_id)
;

CREATE INDEX idx_dbo_bonus_protocol_2 ON dbo_bonus_protocol (protocol_id)
;

ALTER TABLE dbo_bonus_protocol ADD CONSTRAINT pk_dbo_bonus_protocol PRIMARY KEY (bonus_protocol_id)
;

ALTER TABLE dbo_bonus_protocol ADD CONSTRAINT ak_dbo_bonus_protocol_1 UNIQUE (bonus_id,protocol_id)
;

CREATE TRIGGER ti_dbo_bonus_protocol
  BEFORE INSERT
  ON dbo_bonus_protocol
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dbo_bonus_protocol
  BEFORE UPDATE
  ON dbo_bonus_protocol
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dbo_bonus_level(
 bonus_level_id Integer NOT NULL,
 bonus_id Integer NOT NULL,
 volume_from Integer NOT NULL,
 volume_to Integer NOT NULL,
 bonus_value Numeric(10,2),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dbo_bonus_level_1 ON dbo_bonus_level (bonus_id)
;

ALTER TABLE dbo_bonus_level ADD CONSTRAINT pk_dbo_bonus_level PRIMARY KEY (bonus_level_id)
;

CREATE TRIGGER ti_dbo_bonus_level
  BEFORE INSERT
  ON dbo_bonus_level
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dbo_bonus_level
  BEFORE UPDATE
  ON dbo_bonus_level
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE VIEW v_bonus_for_grid
 AS
select
  b.bonus_id as bonus_id,       
  mm.market_id as market_id, 
  mm.mandant_id as mandant_id,  
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,
  b.bonus_code as bonus_code,  
  b.bonus_name as bonus_name,  
  b.bonus_short_name as bonus_short_name,  
  b.bonus_type as bonus_type,          
  b.bonus_perimeter as bonus_perimeter,          
  b.bonus_recipient_type as bonus_recipient_type,          
  b.bonus_calculation_type as bonus_calculation_type,  
  b.reference_date_type as reference_date_type,
  resolveProtocolOwnerUserId(b.kam_district_id, b.sales_area_id) as owner_user_id,
  resolveProtocolOwnerUserName(b.kam_district_id, b.sales_area_id) as owner_user_name,
  resolveProtocolOwnerAreaName(b.kam_district_id, b.sales_area_id) as owner_area_name,
  b.valid_since as valid_since,
  b.valid_until as valid_until,      
  b.bonus_state as bonus_state,
  0 as car_count,
  0.00 as total_amount,
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  b.created_at as created_at, 
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  b.changed_at as changed_at 
  
from dbo_bonus b
     join lsy_market_mandant mm on (mm.market_mandant_id = b.market_mandant_id)  
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)  
     join dsy_user cru on (cru.user_id = b.created_by)
     join dsy_user chu on (chu.user_id = b.changed_by)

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
  pscm.discount_type as discount_type,   
  pcm.discount as discount,           
  pscm.discount_amount as discount_amount,
  pscm.estimated_rbcv_percentage as estimated_rbcv_percentage,  
  pscm.estimated_rbcv_per_car as estimated_rbcv_per_car,
  psc.currency_symbol as currency_symbol,  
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
  case when prcm.state = 'N' then null else pcm.valid_since end as original_valid_since,
  case when prcm.state = 'N' then null else pcm.valid_until end as original_valid_until,
  prcm.valid_since as valid_since,  
  prcm.valid_until as valid_until,  
  prcm.transform_type as transform_type,  
  prcm.original_requested_car_count as original_requested_car_count,  
  prcm.original_requested_discount as original_requested_discount,
  prcm.requested_car_count as requested_car_count, 
  pscm.discount_type as requested_discount_type, 
  prcm.requested_discount as requested_discount,
  pscm.discount_amount as requested_discount_amount, 
  npbccmb.dependent_value_from as default_discount,  
  pscm.estimated_rbcv_percentage as estimated_rbcv_percentage, 
  pscm.estimated_rbcv_per_car as estimated_rbcv_per_car,
  psc.currency_symbol as currency_symbol,  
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
     left outer join dpr_profitability_study_car_model pscm on (pscm.profitability_study_car_model_id = prcm.profitability_study_car_model_id)
     left outer join dpr_profitability_study ps on (ps.profitability_study_id = pscm.profitability_study_id)
     left outer join lsy_currency psc on (psc.currency_id = ps.currency_id)  
   
;


ALTER TABLE dbo_bonus ADD CONSTRAINT rel_dbo_bonus_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dbo_bonus ADD CONSTRAINT rel_dbo_bonus_2 FOREIGN KEY (kam_district_id) REFERENCES lsy_kam_district (kam_district_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dbo_bonus ADD CONSTRAINT rel_dbo_bonus_3 FOREIGN KEY (sales_area_id) REFERENCES lsy_sales_area (sales_area_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dbo_bonus_number_sequence ADD CONSTRAINT rel_dbo_bonus_number_sequence_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dbo_bonus ADD CONSTRAINT rel_dbo_bonus_4 FOREIGN KEY (created_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dbo_bonus ADD CONSTRAINT rel_dbo_bonus_5 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dbo_bonus_customer ADD CONSTRAINT rel_dbo_bonus_customer_1 FOREIGN KEY (bonus_id) REFERENCES dbo_bonus (bonus_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dbo_bonus_customer ADD CONSTRAINT rel_dbo_bonus_customer_2 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dbo_bonus_protocol ADD CONSTRAINT rel_dbo_bonus_protocol_1 FOREIGN KEY (bonus_id) REFERENCES dbo_bonus (bonus_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dbo_bonus_protocol ADD CONSTRAINT rel_dbo_bonus_protocol_2 FOREIGN KEY (protocol_id) REFERENCES dpr_protocol (protocol_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dbo_bonus_level ADD CONSTRAINT rel_dbo_bonus_level_1 FOREIGN KEY (bonus_id) REFERENCES dbo_bonus (bonus_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
