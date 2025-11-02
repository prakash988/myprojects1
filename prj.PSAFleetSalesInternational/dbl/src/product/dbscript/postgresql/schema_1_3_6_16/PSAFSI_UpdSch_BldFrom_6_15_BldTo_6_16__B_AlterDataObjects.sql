/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dfa_financial_approval DROP CONSTRAINT rel_dfa_financial_approval_4
;
DROP INDEX idx_dfa_financial_approval_4
;


CREATE SEQUENCE s_dfa_financial_approval_authorization_rule
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dfa_financial_approval_type_customer_category
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dfa_financial_approval_type_authorization
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dfa_financial_approval_type_authorization_market_restriction
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dfa_financial_approval_type_authorization_volume_restriction
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dfa_financial_approval_type_version
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dfa_financial_approval_type_authorization_trn
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dfa_financial_approval_authorization_rule_version
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dfa_financial_approval_authorization_rule_market_restriction
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dfa_financial_approval_authorization_rule_mandant_restrict
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;



ALTER TABLE dsy_system_configuration DROP COLUMN new_customer_contract_minimal_customer_total_vehicle_count;
ALTER TABLE dsy_system_configuration DROP COLUMN new_customer_contract_minimal_contract_total_vehicle_count;
ALTER TABLE dsy_system_configuration DROP COLUMN usage_of_expired_protocol_in_days;

ALTER TABLE dsy_system_configuration ADD COLUMN is_passenger_car_supported Boolean;
ALTER TABLE dsy_system_configuration ADD COLUMN is_commercial_car_supported Boolean;

begin transaction;

update dsy_system_configuration
set is_passenger_car_supported = true, is_commercial_car_supported = true;

commit;

ALTER TABLE dsy_system_configuration ALTER COLUMN is_passenger_car_supported SET NOT NULL;
ALTER TABLE dsy_system_configuration ALTER COLUMN is_commercial_car_supported SET NOT NULL;


ALTER TABLE dfa_financial_approval DROP COLUMN financial_approval_type_id;

ALTER TABLE dfa_financial_approval ADD COLUMN financial_approval_type_version_id Integer;
ALTER TABLE dfa_financial_approval ADD COLUMN financial_approval_authorization_rule_version_id Integer;

CREATE INDEX idx_dfa_financial_approval_4 ON dfa_financial_approval (financial_approval_type_version_id);
CREATE INDEX idx_dfa_financial_approval_11 ON dfa_financial_approval (financial_approval_authorization_rule_version_id);


begin transaction;

delete from dfa_financial_approval_type;

commit;

ALTER TABLE dfa_financial_approval_type
 ADD COLUMN market_mandant_id Integer NOT NULL,
 ADD COLUMN financial_approval_type_code Character varying(30) NOT NULL,
 ADD COLUMN car_utilization_type Character(1) NOT NULL
        CONSTRAINT financial_approval_car_utilization_type_check CHECK (car_utilization_type in ('P', 'C', 'A')),
 ADD COLUMN created_by Integer NOT NULL,
 ADD COLUMN created_at Timestamp(3) NOT NULL,
 ADD COLUMN changed_by Integer NOT NULL,
 ADD COLUMN changed_at Timestamp(3) NOT NULL,
 ADD COLUMN current_financial_approval_type_version_id Integer;

CREATE INDEX idx_dfa_financial_approval_type_1 ON dfa_financial_approval_type (market_mandant_id);
CREATE INDEX idx_dfa_financial_approval_type_2 ON dfa_financial_approval_type (created_by);
CREATE INDEX idx_dfa_financial_approval_type_3 ON dfa_financial_approval_type (changed_by);
CREATE INDEX idx_dfa_financial_approval_type_4 ON dfa_financial_approval_type (current_financial_approval_type_version_id);

ALTER TABLE dfa_financial_approval_type ADD CONSTRAINT ak_dfa_financial_approval_type_1 UNIQUE (financial_approval_type_code);

ALTER TABLE dfa_financial_approval_type ADD CONSTRAINT ak_dfa_financial_approval_type_2 UNIQUE (market_mandant_id,financial_approval_type_name);



ALTER TABLE dfa_financial_approval_authorization
  ALTER COLUMN changed_by DROP NOT NULL
;

ALTER TABLE dfa_financial_approval_authorization
  ALTER COLUMN changed_at DROP NOT NULL
;

ALTER TABLE dfa_financial_approval_authorization ADD CONSTRAINT check_dfa_financial_approval_authorization_2 CHECK ((changed_by is not null and changed_at is not null and authorization_state in ('A', 'R')) or
(changed_by is null and changed_at is null and authorization_state in ('N', 'P', 'E')))
;


CREATE TABLE dfa_financial_approval_authorization_rule(
 financial_approval_authorization_rule_id Integer NOT NULL,
 financial_approval_deal_type_id Integer NOT NULL,
 authorization_rule_type Character(1) NOT NULL
        CONSTRAINT financial_approval_authorization_rule_type_check CHECK (authorization_rule_type in ('V', 'G', 'B')),
 authorization_rule_name Character varying(100) NOT NULL,
 authorization_level Character(1) NOT NULL
        CONSTRAINT financial_approval_authorization_level_check CHECK (authorization_level in ('N', 'I')),
 created_by Integer NOT NULL,
 created_at Timestamp(3) NOT NULL,
 changed_by Integer NOT NULL,
 changed_at Timestamp(3) NOT NULL,
 current_financial_approval_authorization_rule_version_id Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dfa_financial_approval_authorization_rule_1 ON dfa_financial_approval_authorization_rule (financial_approval_deal_type_id)
;

CREATE INDEX idx_dfa_financial_approval_authorization_rule_2 ON dfa_financial_approval_authorization_rule (created_by)
;

CREATE INDEX idx_dfa_financial_approval_authorization_rule_3 ON dfa_financial_approval_authorization_rule (changed_by)
;

CREATE INDEX idx_dfa_financial_approval_authorization_rule_4 ON dfa_financial_approval_authorization_rule (current_financial_approval_authorization_rule_version_id)
;

ALTER TABLE dfa_financial_approval_authorization_rule ADD CONSTRAINT pk_dfa_financial_approval_authorization_rule PRIMARY KEY (financial_approval_authorization_rule_id)
;

ALTER TABLE dfa_financial_approval_authorization_rule ADD CONSTRAINT ak_dfa_financial_approval_authorization_rule_1 UNIQUE (financial_approval_deal_type_id,authorization_rule_type,authorization_rule_name)
;

CREATE TRIGGER ti_dfa_financial_approval_authorization_rule
  BEFORE INSERT
  ON dfa_financial_approval_authorization_rule
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dfa_financial_approval_authorization_rule
  BEFORE UPDATE
  ON dfa_financial_approval_authorization_rule
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dfa_financial_approval_type_customer_category(
 financial_approval_type_customer_category_id Integer NOT NULL,
 financial_approval_type_id Integer NOT NULL,
 financial_approval_customer_category_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dfa_financial_approval_type_customer_category_1 ON dfa_financial_approval_type_customer_category (financial_approval_type_id)
;

CREATE INDEX idx_dfa_financial_approval_type_customer_category_2 ON dfa_financial_approval_type_customer_category (financial_approval_customer_category_id)
;

ALTER TABLE dfa_financial_approval_type_customer_category ADD CONSTRAINT pk_dfa_financial_approval_type_customer_category PRIMARY KEY (financial_approval_type_customer_category_id)
;

ALTER TABLE dfa_financial_approval_type_customer_category ADD CONSTRAINT ak_dfa_financial_approval_type_customer_category_1 UNIQUE (financial_approval_type_id,financial_approval_customer_category_id)
;

CREATE TRIGGER ti_dfa_financial_approval_type_customer_category
  BEFORE INSERT
  ON dfa_financial_approval_type_customer_category
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dfa_financial_approval_type_customer_category
  BEFORE UPDATE
  ON dfa_financial_approval_type_customer_category
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dfa_financial_approval_type_authorization(
 financial_approval_type_authorization_id Integer NOT NULL,
 financial_approval_type_version_id Integer NOT NULL,
 financial_approval_authorization_group_id Integer NOT NULL,
 ranking Integer NOT NULL,
 authorization_level Character(1) NOT NULL
        CONSTRAINT financial_approval_authorization_level_check CHECK (authorization_level in ('N', 'I')),
 authorization_type Character(1) NOT NULL
        CONSTRAINT financial_approval_authorization_type_check CHECK (authorization_type in ('O', 'V')),
 is_buyback Boolean NOT NULL,
 is_f2m Boolean NOT NULL,
 is_mandatory Boolean NOT NULL,
 sort_order Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dfa_financial_approval_type_authorization_1 ON dfa_financial_approval_type_authorization (financial_approval_type_version_id)
;

CREATE INDEX idx_dfa_financial_approval_type_authorization_2 ON dfa_financial_approval_type_authorization (financial_approval_authorization_group_id)
;

ALTER TABLE dfa_financial_approval_type_authorization ADD CONSTRAINT pk_dfa_financial_approval_type_authorization PRIMARY KEY (financial_approval_type_authorization_id)
;

ALTER TABLE dfa_financial_approval_type_authorization ADD CONSTRAINT ak_dfa_financial_approval_type_authorization_1 UNIQUE (financial_approval_type_version_id,sort_order)
;

CREATE TRIGGER ti_dfa_financial_approval_type_authorization
  BEFORE INSERT
  ON dfa_financial_approval_type_authorization
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dfa_financial_approval_type_authorization
  BEFORE UPDATE
  ON dfa_financial_approval_type_authorization
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dfa_financial_approval_type_authorization_market_restriction(
 financial_approval_type_authorization_market_restriction_id Integer NOT NULL,
 financial_approval_type_authorization_id Integer,
 financial_approval_type_authorization_trn_id Integer,
 market_id Integer NOT NULL,
 included Boolean NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dfa_financial_approval_type_authorization_market_rest_1 CHECK ((financial_approval_type_authorization_id is not null and financial_approval_type_authorization_trn_id is null) or
(financial_approval_type_authorization_id is null and financial_approval_type_authorization_trn_id is not null))
)
WITH (
 autovacuum_enabled=true)
;

CREATE UNIQUE INDEX uidx_dfa_financial_approval_type_authorization_market_restric_1 ON dfa_financial_approval_type_authorization_market_restriction (financial_approval_type_authorization_id,market_id)
WHERE financial_approval_type_authorization_id is not null
;

CREATE UNIQUE INDEX uidx_dfa_financial_approval_type_authorization_market_restric_2 ON dfa_financial_approval_type_authorization_market_restriction (financial_approval_type_authorization_trn_id,market_id)
WHERE financial_approval_type_authorization_trn_id is not null
;

CREATE INDEX idx_dfa_financial_approval_type_authorization_market_restrict_1 ON dfa_financial_approval_type_authorization_market_restriction (financial_approval_type_authorization_id)
;

CREATE INDEX idx_dfa_financial_approval_type_authorization_market_restrict_2 ON dfa_financial_approval_type_authorization_market_restriction (financial_approval_type_authorization_trn_id)
;

CREATE INDEX idx_dfa_financial_approval_type_authorization_market_restrict_3 ON dfa_financial_approval_type_authorization_market_restriction (market_id)
;

ALTER TABLE dfa_financial_approval_type_authorization_market_restriction ADD CONSTRAINT pk_dfa_financial_approval_type_authorization_market_restriction PRIMARY KEY (financial_approval_type_authorization_market_restriction_id)
;

CREATE TRIGGER ti_dfa_financial_approval_type_authorization_market_restriction
  BEFORE INSERT
  ON dfa_financial_approval_type_authorization_market_restriction
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dfa_financial_approval_type_authorization_market_restriction
  BEFORE UPDATE
  ON dfa_financial_approval_type_authorization_market_restriction
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dfa_financial_approval_type_authorization_volume_restriction(
 financial_approval_type_authorization_volume_restriction_id Integer NOT NULL,
 financial_approval_type_authorization_id Integer,
 financial_approval_type_authorization_trn_id Integer,
 market_id Integer,
 threshold Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dfa_financial_approval_type_authorization_volume_rest_1 CHECK ((financial_approval_type_authorization_id is not null and financial_approval_type_authorization_trn_id is null) or
(financial_approval_type_authorization_id is null and financial_approval_type_authorization_trn_id is not null))
)
WITH (
 autovacuum_enabled=true)
;

CREATE UNIQUE INDEX uidx_dfa_financial_approval_type_authorization_volume_restric_1 ON dfa_financial_approval_type_authorization_volume_restriction (financial_approval_type_authorization_id,market_id)
WHERE financial_approval_type_authorization_id is not null
;

CREATE UNIQUE INDEX uidx_dfa_financial_approval_type_authorization_volume_restric_2 ON dfa_financial_approval_type_authorization_volume_restriction (financial_approval_type_authorization_trn_id,market_id)
WHERE financial_approval_type_authorization_trn_id is not  null
;

CREATE INDEX idx_dfa_financial_approval_type_authorization_volume_restrict_1 ON dfa_financial_approval_type_authorization_volume_restriction (financial_approval_type_authorization_id)
;

CREATE INDEX idx_dfa_financial_approval_type_authorization_volume_restrict_2 ON dfa_financial_approval_type_authorization_volume_restriction (financial_approval_type_authorization_trn_id)
;

CREATE INDEX idx_dfa_financial_approval_type_authorization_volume_restrict_3 ON dfa_financial_approval_type_authorization_volume_restriction (market_id)
;

ALTER TABLE dfa_financial_approval_type_authorization_volume_restriction ADD CONSTRAINT pk_dfa_financial_approval_type_authorization_volume_restriction PRIMARY KEY (financial_approval_type_authorization_volume_restriction_id)
;

CREATE TRIGGER ti_dfa_financial_approval_type_authorization_volume_restriction
  BEFORE INSERT
  ON dfa_financial_approval_type_authorization_volume_restriction
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dfa_financial_approval_type_authorization_volume_restriction
  BEFORE UPDATE
  ON dfa_financial_approval_type_authorization_volume_restriction
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dfa_financial_approval_type_version(
 financial_approval_type_version_id Integer NOT NULL,
 financial_approval_type_id Integer NOT NULL,
 original_financial_approval_type_version_id Integer,
 created_by Integer NOT NULL,
 created_at Timestamp(3) NOT NULL,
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

CREATE INDEX idx_dfa_financial_approval_type_version_1 ON dfa_financial_approval_type_version (financial_approval_type_id)
;

CREATE INDEX idx_dfa_financial_approval_type_version_2 ON dfa_financial_approval_type_version (original_financial_approval_type_version_id)
;

CREATE INDEX idx_dfa_financial_approval_type_version_3 ON dfa_financial_approval_type_version (created_by)
;

CREATE INDEX idx_dfa_financial_approval_type_version_4 ON dfa_financial_approval_type_version (changed_by)
;

ALTER TABLE dfa_financial_approval_type_version ADD CONSTRAINT pk_dfa_financial_approval_type_version PRIMARY KEY (financial_approval_type_version_id)
;

CREATE TRIGGER ti_dfa_financial_approval_type_version
  BEFORE INSERT
  ON dfa_financial_approval_type_version
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dfa_financial_approval_type_version
  BEFORE UPDATE
  ON dfa_financial_approval_type_version
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dfa_financial_approval_type_authorization_trn(
 financial_approval_type_authorization_trn_id Integer NOT NULL,
 financial_approval_type_version_id Integer,
 financial_approval_type_authorization_id Integer,
 transaction_id Integer NOT NULL,
 financial_approval_authorization_group_id Integer,
 ranking Integer,
 authorization_level Character(1)
        CONSTRAINT financial_approval_authorization_level_check CHECK (authorization_level in ('N', 'I')),
 authorization_type Character(1)
        CONSTRAINT financial_approval_authorization_type_check CHECK (authorization_type in ('O', 'V')),
 is_buyback Boolean,
 is_f2m Boolean,
 is_mandatory Boolean,
 sort_order Integer,
 is_deleted Boolean NOT NULL,
 original_change_date Timestamp(3),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dfa_financial_approval_type_authorization_trn_1 CHECK ((financial_approval_type_version_id is not null and financial_approval_type_authorization_id is null) or
(financial_approval_type_version_id is null and financial_approval_type_authorization_id is not null)),
  CONSTRAINT check_dfa_financial_approval_type_authorization_trn_2 CHECK (financial_approval_type_authorization_id is not null or is_deleted = false)
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dfa_financial_approval_type_authorization_trn_1 ON dfa_financial_approval_type_authorization_trn (financial_approval_type_version_id)
;

CREATE INDEX idx_dfa_financial_approval_type_authorization_trn_2 ON dfa_financial_approval_type_authorization_trn (financial_approval_type_authorization_id)
;

CREATE INDEX idx_dfa_financial_approval_type_authorization_trn_3 ON dfa_financial_approval_type_authorization_trn (transaction_id)
;

CREATE INDEX idx_dfa_financial_approval_type_authorization_trn_4 ON dfa_financial_approval_type_authorization_trn (financial_approval_authorization_group_id)
;

ALTER TABLE dfa_financial_approval_type_authorization_trn ADD CONSTRAINT pk_dfa_financial_approval_type_authorization_trn PRIMARY KEY (financial_approval_type_authorization_trn_id)
;

CREATE TRIGGER ti_dfa_financial_approval_type_authorization_trn
  BEFORE INSERT
  ON dfa_financial_approval_type_authorization_trn
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dfa_financial_approval_type_authorization_trn
  BEFORE UPDATE
  ON dfa_financial_approval_type_authorization_trn
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dfa_financial_approval_authorization_rule_version(
 financial_approval_authorization_rule_version_id Integer NOT NULL,
 financial_approval_authorization_rule_id Integer NOT NULL,
 created_by Integer NOT NULL,
 created_at Timestamp(3) NOT NULL,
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

CREATE INDEX idx_dfa_financial_approval_authorization_rule_version_1 ON dfa_financial_approval_authorization_rule_version (financial_approval_authorization_rule_id)
;

CREATE INDEX idx_dfa_financial_approval_authorization_rule_version_2 ON dfa_financial_approval_authorization_rule_version (created_by)
;

CREATE INDEX idx_dfa_financial_approval_authorization_rule_version_3 ON dfa_financial_approval_authorization_rule_version (changed_by)
;

ALTER TABLE dfa_financial_approval_authorization_rule_version ADD CONSTRAINT pk_dfa_financial_approval_authorization_rule_version PRIMARY KEY (financial_approval_authorization_rule_version_id)
;

CREATE TRIGGER ti_dfa_financial_approval_authorization_rule_version
  BEFORE INSERT
  ON dfa_financial_approval_authorization_rule_version
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dfa_financial_approval_authorization_rule_version
  BEFORE UPDATE
  ON dfa_financial_approval_authorization_rule_version
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dfa_financial_approval_authorization_rule_market_restriction(
 financial_approval_authorization_rule_market_restriction_id Integer NOT NULL,
 financial_approval_authorization_rule_version_id Integer NOT NULL,
 market_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dfa_financial_approval_authorization_rule_market_restrict_1 ON dfa_financial_approval_authorization_rule_market_restriction (financial_approval_authorization_rule_version_id)
;

CREATE INDEX idx_dfa_financial_approval_authorization_rule_market_restrict_2 ON dfa_financial_approval_authorization_rule_market_restriction (market_id)
;

ALTER TABLE dfa_financial_approval_authorization_rule_market_restriction ADD CONSTRAINT pk_dfa_financial_approval_authorization_rule_market_restriction PRIMARY KEY (financial_approval_authorization_rule_market_restriction_id)
;

ALTER TABLE dfa_financial_approval_authorization_rule_market_restriction ADD CONSTRAINT ak_dfa_financial_approval_authorization_rule_market_restrict_1 UNIQUE (financial_approval_authorization_rule_version_id,market_id)
;

CREATE TRIGGER ti_dfa_financial_approval_authorization_rule_market_restriction
  BEFORE INSERT
  ON dfa_financial_approval_authorization_rule_market_restriction
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dfa_financial_approval_authorization_rule_market_restriction
  BEFORE UPDATE
  ON dfa_financial_approval_authorization_rule_market_restriction
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dfa_financial_approval_authorization_rule_mandant_restrict(
 financial_approval_authorization_rule_mandant_restriction_id Integer NOT NULL,
 financial_approval_authorization_rule_version_id Integer NOT NULL,
 mandant_id Integer NOT NULL,
 car_utilization_type Character(1) NOT NULL
        CONSTRAINT car_utilization_type_check CHECK (car_utilization_type in ('P', 'C')),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dfa_financial_approval_authorization_rule_mandant_rest_1 ON dfa_financial_approval_authorization_rule_mandant_restrict (financial_approval_authorization_rule_version_id)
;

CREATE INDEX idx_dfa_financial_approval_authorization_rule_mandant_rest_2 ON dfa_financial_approval_authorization_rule_mandant_restrict (mandant_id)
;

ALTER TABLE dfa_financial_approval_authorization_rule_mandant_restrict ADD CONSTRAINT pk_dfa_financial_approval_authorization_rule_mandant_restrict PRIMARY KEY (financial_approval_authorization_rule_mandant_restriction_id)
;

ALTER TABLE dfa_financial_approval_authorization_rule_mandant_restrict ADD CONSTRAINT ak_dfa_financial_approval_authorization_rule_mandant_rest_1 UNIQUE (financial_approval_authorization_rule_version_id,mandant_id,car_utilization_type)
;

CREATE TRIGGER ti_dfa_financial_approval_authorization_rule_mandant_restrict
  BEFORE INSERT
  ON dfa_financial_approval_authorization_rule_mandant_restrict
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dfa_financial_approval_authorization_rule_mandant_restrict
  BEFORE UPDATE
  ON dfa_financial_approval_authorization_rule_mandant_restrict
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

CREATE VIEW v_financial_approval_type_for_grid
 AS
select
  fat.financial_approval_type_id as financial_approval_type_id,
  mm.market_id as market_id, 
  mm.mandant_id as mandant_id,  
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,       
  fat.financial_approval_type_code as financial_approval_type_code, 
  fat.financial_approval_type_name as financial_approval_type_name, 
  (select string_agg(facc.customer_category_name, ', ' order by facc.customer_category_name)
   from dfa_financial_approval_type_customer_category fatcc
        join lfa_financial_approval_customer_category facc on (facc.financial_approval_customer_category_id = fatcc.financial_approval_customer_category_id)
   where fatcc.financial_approval_type_id = fat.financial_approval_type_id) as customer_category_names,
  fat.car_utilization_type as car_utilization_type,  
  (select max(fata.ranking) 
   from dfa_financial_approval_type_authorization fata
   where fata.financial_approval_type_version_id = fatv.financial_approval_type_version_id) as highest_ranking,  
  case when (exists (
    select 1 
    from dfa_financial_approval fa 
         join dfa_financial_approval_type_version fatv2 on (fatv2.financial_approval_type_version_id = fa.financial_approval_type_version_id)
    where fatv2.financial_approval_type_id = fat.financial_approval_type_id)) 
  then true else false end is_used, 
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  fat.created_at as created_at,
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  fat.changed_at as changed_at
 
from dfa_financial_approval_type fat
     left outer join dfa_financial_approval_type_version fatv on (fatv.financial_approval_type_version_id = fat.current_financial_approval_type_version_id)
     join lsy_market_mandant mm on (mm.market_mandant_id = fat.market_mandant_id)  
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)   
     join dsy_user cru on (cru.user_id = fat.created_by)
     join dsy_user chu on (chu.user_id = fat.changed_by)
          

;

CREATE VIEW v_financial_approval_type_authorization_for_grid
 AS
select
  fata.financial_approval_type_authorization_id as financial_approval_type_authorization_id,
  fata.financial_approval_type_version_id as financial_approval_type_version_id,
  faag.authorization_group_name as authorization_group_name,
  fata.ranking as ranking,
  fata.authorization_level as authorization_level,
  fata.authorization_type as authorization_type,
  fata.is_buyback as is_buyback,    
  fata.is_f2m as is_f2m,    
  fata.is_mandatory as is_mandatory,
  case when (exists (select 1 from dfa_financial_approval_type_authorization_volume_restriction fatavr where fatavr.financial_approval_type_authorization_id = fata.financial_approval_type_authorization_id)) then true else false end is_volume_restriction,
  (select string_agg(m.market_code, ', ' order by m.market_code)
   from dfa_financial_approval_type_authorization_market_restriction fatamr
        join lsy_market m on (m.market_id = fatamr.market_id)
   where fatamr.financial_approval_type_authorization_id = fata.financial_approval_type_authorization_id and fatamr.included = true) as included_market_codes,
  (select string_agg(m.market_code, ', ' order by m.market_code)
   from dfa_financial_approval_type_authorization_market_restriction fatamr
        join lsy_market m on (m.market_id = fatamr.market_id)
   where fatamr.financial_approval_type_authorization_id = fata.financial_approval_type_authorization_id and fatamr.included = true) as excluded_market_codes
      
from dfa_financial_approval_type_authorization fata
     join lfa_financial_approval_authorization_group faag on (faag.financial_approval_authorization_group_id = fata.financial_approval_authorization_group_id)
;




DROP VIEW v_financial_approval_for_grid
;
CREATE VIEW v_financial_approval_for_grid
 AS
select 
  fa.financial_approval_id as financial_approval_id,
  mm.market_id as market_id, 
  mm.mandant_id as mandant_id,  
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,
  c.customer_id as customer_id,
  c.customer_code as customer_code,
  c.customer_national_ident as customer_national_ident,
  c.customer_legal_name as customer_legal_name,
  facc.customer_category_name as customer_category_name,
  p.protocol_id as protocol_id,
  p.protocol_code as protocol_code,
  coalesce(ps.profitability_study_code, fa.profitability_study_code) as profitability_study_code,  
  ps.created_at as profitability_study_created_at,    
  fat.financial_approval_type_name as financial_approval_type_name, 
  fa.financial_approval_state as financial_approval_state,
  fa.responsible_user_id as responsible_user_id, 
  resolveDisplayName(ru.first_name, ru.last_name) as responsible_user_name,
  fa.sales_type as sales_type,
  fa.financing_type as financing_type,
  fadt.deal_type_name as deal_type_name,       
  fa.buyback_type as buyback_type, 
  case when faar.authorization_level = 'I' then true else false end as is_international,
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  fa.created_at as created_at,
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  fa.changed_at as changed_at
     
from dfa_financial_approval fa
     left outer join dpr_profitability_study ps on (ps.profitability_study_id = fa.profitability_study_id)         
     left outer join dpr_protocol p on (p.protocol_id = ps.protocol_id)
     left outer join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = p.protocol_base_condition_id)
     left outer join dpr_protocol_type pt on (pt.protocol_type_id = pbc.protocol_type_id) 
     join lsy_market_mandant mm on (mm.market_mandant_id = coalesce(pt.market_mandant_id, fa.market_mandant_id))  
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)   
     join dcu_customer c on (c.customer_id = coalesce(p.customer_id, fa.customer_id))  
     join dsy_user ru on (ru.user_id = fa.responsible_user_id)
     left outer join dfa_financial_approval_type_version fatv on (fatv.financial_approval_type_version_id = fa.financial_approval_type_version_id)
     left outer join dfa_financial_approval_type fat on (fat.financial_approval_type_id = fatv.financial_approval_type_id)
     left outer join dfa_financial_approval_authorization_rule_version faarv on (faarv.financial_approval_authorization_rule_version_id = fa.financial_approval_authorization_rule_version_id)
     left outer join dfa_financial_approval_authorization_rule faar on (faar.financial_approval_authorization_rule_id = faarv.financial_approval_authorization_rule_id)
     join lfa_financial_approval_customer_category facc on (facc.financial_approval_customer_category_id = fa.financial_approval_customer_category_id)     
     join lfa_financial_approval_deal_type fadt on (fadt.financial_approval_deal_type_id = fa.financial_approval_deal_type_id)
     join dsy_user cru on (cru.user_id = fa.created_by)
     join dsy_user chu on (chu.user_id = fa.changed_by)
     
;


ALTER TABLE dfa_financial_approval_type ADD CONSTRAINT rel_dfa_financial_approval_type_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_type_customer_category ADD CONSTRAINT rel_dfa_financial_approval_type_customer_category_1 FOREIGN KEY (financial_approval_type_id) REFERENCES dfa_financial_approval_type (financial_approval_type_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_type_customer_category ADD CONSTRAINT rel_dfa_financial_approval_type_customer_category_2 FOREIGN KEY (financial_approval_customer_category_id) REFERENCES lfa_financial_approval_customer_category (financial_approval_customer_category_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_type_authorization ADD CONSTRAINT rel_dfa_financial_approval_type_authorization_2 FOREIGN KEY (financial_approval_authorization_group_id) REFERENCES lfa_financial_approval_authorization_group (financial_approval_authorization_group_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_type ADD CONSTRAINT rel_dfa_financial_approval_type_2 FOREIGN KEY (created_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_type ADD CONSTRAINT rel_dfa_financial_approval_type_3 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_type_authorization_market_restriction ADD CONSTRAINT rel_dfa_financial_approval_type_authorization_market_restrict_1 FOREIGN KEY (financial_approval_type_authorization_id) REFERENCES dfa_financial_approval_type_authorization (financial_approval_type_authorization_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_type_authorization_market_restriction ADD CONSTRAINT rel_dfa_financial_approval_type_authorization_market_restrict_3 FOREIGN KEY (market_id) REFERENCES lsy_market (market_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_type_authorization_volume_restriction ADD CONSTRAINT rel_dfa_financial_approval_type_authorization_volume_restrict_1 FOREIGN KEY (financial_approval_type_authorization_id) REFERENCES dfa_financial_approval_type_authorization (financial_approval_type_authorization_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_type_authorization_volume_restriction ADD CONSTRAINT rel_dfa_financial_approval_type_authorization_volume_restrict_3 FOREIGN KEY (market_id) REFERENCES lsy_market (market_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_type_version ADD CONSTRAINT rel_dfa_financial_approval_type_version_1 FOREIGN KEY (financial_approval_type_id) REFERENCES dfa_financial_approval_type (financial_approval_type_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_type ADD CONSTRAINT rel_dfa_financial_approval_type_4 FOREIGN KEY (current_financial_approval_type_version_id) REFERENCES dfa_financial_approval_type_version (financial_approval_type_version_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_type_version ADD CONSTRAINT rel_dfa_financial_approval_type_version_2 FOREIGN KEY (original_financial_approval_type_version_id) REFERENCES dfa_financial_approval_type_version (financial_approval_type_version_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_type_version ADD CONSTRAINT rel_dfa_financial_approval_type_version_3 FOREIGN KEY (created_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_type_version ADD CONSTRAINT rel_dfa_financial_approval_type_version_4 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_type_authorization ADD CONSTRAINT rel_dfa_financial_approval_type_authorization_1 FOREIGN KEY (financial_approval_type_version_id) REFERENCES dfa_financial_approval_type_version (financial_approval_type_version_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval ADD CONSTRAINT rel_dfa_financial_approval_4 FOREIGN KEY (financial_approval_type_version_id) REFERENCES dfa_financial_approval_type_version (financial_approval_type_version_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_type_authorization_trn ADD CONSTRAINT rel_dfa_financial_approval_type_authorization_trn_1 FOREIGN KEY (financial_approval_type_version_id) REFERENCES dfa_financial_approval_type_version (financial_approval_type_version_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_type_authorization_trn ADD CONSTRAINT rel_dfa_financial_approval_type_authorization_trn_2 FOREIGN KEY (financial_approval_type_authorization_id) REFERENCES dfa_financial_approval_type_authorization (financial_approval_type_authorization_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_type_authorization_trn ADD CONSTRAINT rel_dfa_financial_approval_type_authorization_trn_3 FOREIGN KEY (transaction_id) REFERENCES dsy_transaction (transaction_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_type_authorization_trn ADD CONSTRAINT rel_dfa_financial_approval_type_authorization_trn_4 FOREIGN KEY (financial_approval_authorization_group_id) REFERENCES lfa_financial_approval_authorization_group (financial_approval_authorization_group_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_authorization_rule_version ADD CONSTRAINT rel_dfa_financial_approval_authorization_rule_version_1 FOREIGN KEY (financial_approval_authorization_rule_id) REFERENCES dfa_financial_approval_authorization_rule (financial_approval_authorization_rule_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval ADD CONSTRAINT rel_dfa_financial_approval_11 FOREIGN KEY (financial_approval_authorization_rule_version_id) REFERENCES dfa_financial_approval_authorization_rule_version (financial_approval_authorization_rule_version_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_authorization_rule ADD CONSTRAINT rel_dfa_financial_approval_authorization_rule_1 FOREIGN KEY (financial_approval_deal_type_id) REFERENCES lfa_financial_approval_deal_type (financial_approval_deal_type_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_authorization_rule ADD CONSTRAINT rel_dfa_financial_approval_authorization_rule_2 FOREIGN KEY (created_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_authorization_rule ADD CONSTRAINT rel_dfa_financial_approval_authorization_rule_3 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_authorization_rule ADD CONSTRAINT rel_dfa_financial_approval_authorization_rule_4 FOREIGN KEY (current_financial_approval_authorization_rule_version_id) REFERENCES dfa_financial_approval_authorization_rule_version (financial_approval_authorization_rule_version_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_authorization_rule_market_restriction ADD CONSTRAINT rel_dfa_financial_approval_authorization_rule_market_restrict_1 FOREIGN KEY (financial_approval_authorization_rule_version_id) REFERENCES dfa_financial_approval_authorization_rule_version (financial_approval_authorization_rule_version_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_authorization_rule_market_restriction ADD CONSTRAINT rel_dfa_financial_approval_authorization_rule_market_restrict_2 FOREIGN KEY (market_id) REFERENCES lsy_market (market_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_type_authorization_volume_restriction ADD CONSTRAINT rel_dfa_financial_approval_type_authorization_volume_restrict_2 FOREIGN KEY (financial_approval_type_authorization_trn_id) REFERENCES dfa_financial_approval_type_authorization_trn (financial_approval_type_authorization_trn_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_type_authorization_market_restriction ADD CONSTRAINT rel_dfa_financial_approval_type_authorization_market_restrict_2 FOREIGN KEY (financial_approval_type_authorization_trn_id) REFERENCES dfa_financial_approval_type_authorization_trn (financial_approval_type_authorization_trn_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_authorization_rule_mandant_restrict ADD CONSTRAINT rel_dfa_financial_approval_authorization_rule_mandant_rest_1 FOREIGN KEY (financial_approval_authorization_rule_version_id) REFERENCES dfa_financial_approval_authorization_rule_version (financial_approval_authorization_rule_version_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_authorization_rule_mandant_restrict ADD CONSTRAINT rel_dfa_financial_approval_authorization_rule_mandant_rest_2 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_authorization_rule_version ADD CONSTRAINT rel_dfa_financial_approval_authorization_rule_version_2 FOREIGN KEY (created_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_authorization_rule_version ADD CONSTRAINT rel_dfa_financial_approval_authorization_rule_version_3 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
