/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

CREATE SEQUENCE s_dfa_financial_approval_authorization_rule_restriction
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


ALTER TABLE dpr_profitability_study_car_model RENAME COLUMN residual_value TO residual_value_percentage;

ALTER TABLE dpr_profitability_study_car_model ALTER COLUMN residual_value_percentage TYPE Numeric(5,2);


ALTER TABLE lfa_financial_approval_car_segment 
  ADD COLUMN car_utilization_type Character(1) 
        CONSTRAINT car_utilization_type_check CHECK (car_utilization_type in ('P', 'C')),
  ADD COLUMN is_default Boolean;

begin transaction;

update lfa_financial_approval_car_segment
set car_utilization_type = case 
  when car_segment_code like 'VP%' then 'P'
  when car_segment_code like 'VU%' then 'C'
  end,
  is_default = is_default_passenger_car_segment or is_default_commercial_car_segment;

commit;

ALTER TABLE lfa_financial_approval_car_segment ALTER COLUMN car_utilization_type SET NOT NULL;
ALTER TABLE lfa_financial_approval_car_segment ALTER COLUMN is_default SET NOT NULL;
ALTER TABLE lfa_financial_approval_car_segment DROP COLUMN is_default_passenger_car_segment;
ALTER TABLE lfa_financial_approval_car_segment DROP COLUMN is_default_commercial_car_segment;


ALTER TABLE dfa_financial_approval_type_authorization DROP CONSTRAINT ak_dfa_financial_approval_type_authorization_1;
ALTER TABLE dfa_financial_approval_type_authorization ADD CONSTRAINT ak_dfa_financial_approval_type_authorization_1 UNIQUE (financial_approval_type_version_id,financial_approval_authorization_group_id);
ALTER TABLE dfa_financial_approval_type_authorization ADD CONSTRAINT ak_dfa_financial_approval_type_authorization_2 UNIQUE (financial_approval_type_version_id,sort_order);



ALTER TABLE dfa_financial_approval_type_version ADD COLUMN is_obsolete Boolean;

begin transaction;

update dfa_financial_approval_type_version
set is_obsolete = false;

commit;

ALTER TABLE dfa_financial_approval_type_version ALTER COLUMN is_obsolete SET NOT NULL;


ALTER TABLE dfa_financial_approval_authorization_rule_version ADD COLUMN description Text;



ALTER TABLE dfa_financial_approval_authorization_rule_mandant_restrict ADD COLUMN is_obsolete Boolean;

begin transaction;

update dfa_financial_approval_authorization_rule_mandant_restrict
set is_obsolete = false;

commit;

ALTER TABLE dfa_financial_approval_authorization_rule_mandant_restrict ALTER COLUMN is_obsolete SET NOT NULL;



CREATE TABLE dfa_financial_approval_authorization_rule_restriction(
 financial_approval_authorization_rule_restriction_id Integer NOT NULL,
 financial_approval_authorization_rule_id Integer,
 financial_approval_authorization_rule_mandant_restriction_id Integer,
 restriction_type Character varying(2) NOT NULL
        CONSTRAINT financial_approval_authorization_rule_restriction_type_check CHECK (restriction_type in ('V', 'M', 'GA', 'GP', 'BB', 'RE', 'MI', 'IV', 'EV', 'HV')),
 operator Character(2) NOT NULL
        CONSTRAINT financial_approval_authorization_rule_restriction_operator_chck CHECK (operator in ('EQ, GT, GE, LT, LE, IC, EC')),
 integer_value Integer,
 decimal_value Numeric(10,2),
 string_value Character varying(500),
 logical_value Boolean,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dfa_financial_approval_authorization_rule_restriction_1 CHECK ((financial_approval_authorization_rule_id is not null and financial_approval_authorization_rule_mandant_restriction_id is null) or
(financial_approval_authorization_rule_id is null and financial_approval_authorization_rule_mandant_restriction_id is not null)
),
  CONSTRAINT check_dfa_financial_approval_authorization_rule_restriction_2 CHECK ((integer_value is not null and decimal_value is null and string_value is null and logical_value is null) or
(integer_value is null and decimal_value is not null and string_value is null and logical_value is null) or
(integer_value is null and decimal_value is null and string_value is not null and logical_value is null) or
(integer_value is null and decimal_value is null and string_value is null and logical_value is not null))
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dfa_financial_approval_authorization_rule_restriction_1 ON dfa_financial_approval_authorization_rule_restriction (financial_approval_authorization_rule_id)
;

CREATE INDEX idx_dfa_financial_approval_authorization_rule_restriction_2 ON dfa_financial_approval_authorization_rule_restriction (financial_approval_authorization_rule_mandant_restriction_id)
;

ALTER TABLE dfa_financial_approval_authorization_rule_restriction ADD CONSTRAINT pk_dfa_financial_approval_authorization_rule_restriction PRIMARY KEY (financial_approval_authorization_rule_restriction_id)
;

CREATE TRIGGER ti_dfa_financial_approval_authorization_rule_restriction
  BEFORE INSERT
  ON dfa_financial_approval_authorization_rule_restriction
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dfa_financial_approval_authorization_rule_restriction
  BEFORE UPDATE
  ON dfa_financial_approval_authorization_rule_restriction
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

CREATE VIEW v_financial_approval_type_authorization_trn_for_grid
 AS
select
  fatat.financial_approval_type_authorization_trn_id as financial_approval_type_authorization_trn_id,
  fatat.financial_approval_type_authorization_id as financial_approval_type_authorization_id,
  fatat.financial_approval_type_version_id as financial_approval_type_version_id,
  fatat.transaction_id as transaction_id,
  faag.authorization_group_name as authorization_group_name,
  fatat.ranking as ranking,
  fatat.authorization_level as authorization_level,
  fatat.authorization_type as authorization_type,
  fatat.is_buyback as is_buyback,    
  fatat.is_f2m as is_f2m,    
  fatat.is_mandatory as is_mandatory,
  case when (exists (select 1 from dfa_financial_approval_type_authorization_volume_restriction fatavr where fatavr.financial_approval_type_authorization_trn_id = fatat.financial_approval_type_authorization_trn_id)) then true else false end is_volume_restriction,
  (select string_agg(m.market_code, ', ' order by m.market_code)
   from dfa_financial_approval_type_authorization_market_restriction fatamr
        join lsy_market m on (m.market_id = fatamr.market_id)
   where fatamr.financial_approval_type_authorization_trn_id = fatat.financial_approval_type_authorization_trn_id and fatamr.included = true) as included_market_codes,
  (select string_agg(m.market_code, ', ' order by m.market_code)
   from dfa_financial_approval_type_authorization_market_restriction fatamr
        join lsy_market m on (m.market_id = fatamr.market_id)
   where fatamr.financial_approval_type_authorization_trn_id = fatat.financial_approval_type_authorization_trn_id and fatamr.included = true) as excluded_market_codes,
  fatat.is_deleted as is_deleted,
  fatat.original_change_date as original_change_date
      
from dfa_financial_approval_type_authorization_trn fatat
     left outer join lfa_financial_approval_authorization_group faag on (faag.financial_approval_authorization_group_id = fatat.financial_approval_authorization_group_id)
;

CREATE VIEW v_financial_approval_authorization_rule_for_grid
 AS
select
  faar.financial_approval_authorization_rule_id as financial_approval_authorization_rule_id, 
  faar.authorization_rule_name as authorization_rule_name,
  faar.authorization_rule_type as authorization_rule_type,
  fadt.deal_type_name as deal_type_name,   
   (select string_agg(m.market_code, ', ' order by m.market_code)
   from dfa_financial_approval_authorization_rule_market_restriction faarmr
        join lsy_market m on (m.market_id = faarmr.market_id)
   where faarmr.financial_approval_authorization_rule_version_id = faarv.financial_approval_authorization_rule_version_id) as market_codes,
  faarv.description as description  
  
from dfa_financial_approval_authorization_rule faar
     join lfa_financial_approval_deal_type fadt on (fadt.financial_approval_deal_type_id = faar.financial_approval_deal_type_id)
     join dfa_financial_approval_authorization_rule_version faarv on (faarv.financial_approval_authorization_rule_version_id = faar.current_financial_approval_authorization_rule_version_id)
;


DROP VIEW v_financial_approval_authorization_for_grid
;
CREATE VIEW v_financial_approval_authorization_for_grid
 AS
select
  faa.financial_approval_authorization_id as financial_approval_authorization_id,
  faarg.financial_approval_id as financial_approval_id,    
  faarg.ranking as ranking,
  faag.authorization_group_name as authorization_group_name,
  faarg.authorization_level as authorization_level,          
  faa.authorization_type as authorization_type, 
  faa.authorization_state as authorization_state,
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  faa.changed_at as changed_at,
  faa.comment as comment,    
  faa.sort_order as sort_order
     
from dfa_financial_approval_authorization faa
     join dfa_financial_approval_authorization_ranking_group faarg on (faarg.financial_approval_authorization_ranking_group_id = faa.financial_approval_authorization_ranking_group_id)
     join lfa_financial_approval_authorization_group faag on (faag.financial_approval_authorization_group_id = faa.financial_approval_authorization_group_id)
     left outer join dsy_user chu on (chu.user_id = faa.changed_by)
;


ALTER TABLE dfa_financial_approval_authorization_rule_restriction ADD CONSTRAINT rel_dfa_financial_approval_authorization_rule_restriction_1 FOREIGN KEY (financial_approval_authorization_rule_id) REFERENCES dfa_financial_approval_authorization_rule (financial_approval_authorization_rule_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_authorization_rule_restriction ADD CONSTRAINT rel_dfa_financial_approval_authorization_rule_restriction_2 FOREIGN KEY (financial_approval_authorization_rule_mandant_restriction_id) REFERENCES dfa_financial_approval_authorization_rule_mandant_restrict (financial_approval_authorization_rule_mandant_restriction_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

