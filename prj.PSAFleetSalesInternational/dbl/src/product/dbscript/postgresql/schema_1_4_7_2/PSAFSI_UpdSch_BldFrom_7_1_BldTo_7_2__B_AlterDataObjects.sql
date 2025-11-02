/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_financial_approval_for_grid;
DROP VIEW v_financial_approval_authorization_for_grid;
DROP VIEW v_financial_approval_type_for_grid;
DROP VIEW v_financial_approval_authorization_rule_for_grid;

CREATE SEQUENCE s_dfa_financial_approval_email_notification
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dfa_financial_approval_authorization_notification
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;



ALTER TABLE dsy_system_configuration
  ADD COLUMN financial_approval_opinion_authorization_expiration_in_hours Integer;
  
begin transaction;

update dsy_system_configuration
set financial_approval_opinion_authorization_expiration_in_hours = 24;

commit;

ALTER TABLE dsy_system_configuration
  ALTER COLUMN financial_approval_opinion_authorization_expiration_in_hours SET NOT NULL;



ALTER TABLE lsy_market 
  ADD COLUMN is_c1st_customer_management_supported Boolean;
  
begin transaction;

update lsy_market
set is_c1st_customer_management_supported = false;

commit;
  
ALTER TABLE lsy_market 
  ALTER COLUMN is_c1st_customer_management_supported SET NOT NULL;
  


ALTER TABLE dfa_financial_approval  
  ADD COLUMN financial_approval_code Character varying(30);

begin transaction;

update dfa_financial_approval
set financial_approval_code = financial_approval_id::text;

commit;

ALTER TABLE dfa_financial_approval  
  ALTER COLUMN financial_approval_code SET NOT NULL;

ALTER TABLE dfa_financial_approval ADD CONSTRAINT ak_dfa_financial_approval_1 UNIQUE (financial_approval_code)
;


ALTER TABLE dfa_financial_approval_authorization
  ADD COLUMN financial_approval_authorization_code Character varying(30);

begin transaction;

update dfa_financial_approval_authorization
set financial_approval_authorization_code = financial_approval_authorization_id::text;

commit;

ALTER TABLE dfa_financial_approval_authorization
  ALTER COLUMN financial_approval_authorization_code SET NOT NULL;


ALTER TABLE dfa_financial_approval_authorization ADD CONSTRAINT ak_dfa_financial_approval_authorization_3 UNIQUE (financial_approval_authorization_code)
;


ALTER TABLE dfa_financial_approval_type_version 
  ADD COLUMN financial_approval_type_state Character(1) 
        CONSTRAINT financial_approval_type_state_check CHECK (financial_approval_type_state in ('A', 'I', 'O'));
		
begin transaction;

update dfa_financial_approval_type_version
set financial_approval_type_state = case when is_obsolete=true then 'O' else 'A' end;

commit;

ALTER TABLE dfa_financial_approval_type_version 
  ALTER COLUMN financial_approval_type_state SET NOT NULL;


ALTER TABLE dfa_financial_approval_type_version 
  DROP COLUMN is_obsolete;


ALTER TABLE dfa_financial_approval_authorization_rule_version
   ADD COLUMN authorization_rule_state Character(1) 
        CONSTRAINT financial_approval_authorization_rule_state CHECK (authorization_rule_state in ('A', 'I'));
	
begin transaction;

update dfa_financial_approval_authorization_rule_version
set authorization_rule_state = 'A';

commit;

ALTER TABLE dfa_financial_approval_authorization_rule_version
   ALTER COLUMN authorization_rule_state SET NOT NULL;



ALTER TABLE dfa_financial_approval_number_sequence
  ADD COLUMN next_financial_approval_number Integer;

ALTER TABLE dfa_financial_approval_number_sequence
   ADD COLUMN next_financial_approval_authorization_number Integer;

begin transaction;

update dfa_financial_approval_number_sequence
set next_financial_approval_number = 1, 
    next_financial_approval_authorization_number = 1;

commit;

ALTER TABLE dfa_financial_approval_number_sequence
  ALTER COLUMN next_financial_approval_number SET NOT NULL;

ALTER TABLE dfa_financial_approval_number_sequence
   ALTER COLUMN next_financial_approval_authorization_number SET NOT NULL;


CREATE TABLE dfa_financial_approval_email_notification(
 financial_approval_email_notification_id Integer NOT NULL,
 financial_approval_authorization_group_id Integer NOT NULL,
 market_id Integer,
 mandant_id Integer,
 financial_approval_customer_category_id Integer,
 financial_approval_car_segment_id Integer,
 is_buyback Boolean,
 is_f2m Boolean,
 email Character varying(100) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dfa_financial_approval_email_notification_1 ON dfa_financial_approval_email_notification (financial_approval_authorization_group_id)
;

CREATE INDEX idx_dfa_financial_approval_email_notification_2 ON dfa_financial_approval_email_notification (market_id)
;

CREATE INDEX idx_dfa_financial_approval_email_notification_3 ON dfa_financial_approval_email_notification (mandant_id)
;

CREATE INDEX idx_dfa_financial_approval_email_notification_4 ON dfa_financial_approval_email_notification (financial_approval_customer_category_id)
;

CREATE INDEX idx_dfa_financial_approval_email_notification_5 ON dfa_financial_approval_email_notification (financial_approval_car_segment_id)
;

ALTER TABLE dfa_financial_approval_email_notification ADD CONSTRAINT pk_dfa_financial_approval_email_notification PRIMARY KEY (financial_approval_email_notification_id)
;

CREATE TRIGGER ti_dfa_financial_approval_email_notification
  BEFORE INSERT
  ON dfa_financial_approval_email_notification
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dfa_financial_approval_email_notification
  BEFORE UPDATE
  ON dfa_financial_approval_email_notification
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dfa_financial_approval_authorization_notification(
 financial_approval_authorization_notification_id Integer NOT NULL,
 financial_approval_authorization_id Integer NOT NULL,
 email_id Integer NOT NULL,
 sent_by Integer NOT NULL,
 sent_at Timestamp(3) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dfa_financial_approval_authorization_notification_1 ON dfa_financial_approval_authorization_notification (financial_approval_authorization_id)
;

CREATE INDEX idx_dfa_financial_approval_authorization_notification_2 ON dfa_financial_approval_authorization_notification (email_id)
;

CREATE INDEX idx_dfa_financial_approval_authorization_notification_3 ON dfa_financial_approval_authorization_notification (sent_by)
;

ALTER TABLE dfa_financial_approval_authorization_notification ADD CONSTRAINT pk_dfa_financial_approval_authorization_notification PRIMARY KEY (financial_approval_authorization_notification_id)
;

ALTER TABLE dfa_financial_approval_authorization_notification ADD CONSTRAINT ak_dfa_financial_approval_authorization_notification_1 UNIQUE (financial_approval_authorization_id,email_id)
;

CREATE TRIGGER ti_dfa_financial_approval_authorization_notification
  BEFORE INSERT
  ON dfa_financial_approval_authorization_notification
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dfa_financial_approval_authorization_notification
  BEFORE UPDATE
  ON dfa_financial_approval_authorization_notification
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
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
  fa.financial_approval_code as financial_approval_code,   
  fat.financial_approval_type_name as financial_approval_type_name, 
  fa.financial_approval_state as financial_approval_state,
  fa.responsible_user_id as responsible_user_id, 
  resolveDisplayName(ru.first_name, ru.last_name) as responsible_user_name,
  fa.sales_type as sales_type,
  fa.financing_type as financing_type,
  fa.buyback_type as buyback_type, 
  case when exists (
    select 1
    from dfa_financial_approval_authorization_rule_relation faarr
         join dfa_financial_approval_authorization_rule_version faarv on (faarv.financial_approval_authorization_rule_version_id = faarr.financial_approval_authorization_rule_version_id)
         join dfa_financial_approval_authorization_rule faar on (faar.financial_approval_authorization_rule_id = faarv.financial_approval_authorization_rule_id)
    where faarr.financial_approval_id = fa.financial_approval_id and faar.authorization_level = 'I'   
    )
    then true else false end as is_international,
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
     join lfa_financial_approval_customer_category facc on (facc.financial_approval_customer_category_id = fa.financial_approval_customer_category_id)     
     join dsy_user cru on (cru.user_id = fa.created_by)
     join dsy_user chu on (chu.user_id = fa.changed_by)
     
;



CREATE VIEW v_financial_approval_authorization_for_grid
 AS
select
  faa.financial_approval_authorization_id as financial_approval_authorization_id,
  faarg.financial_approval_id as financial_approval_id,     
  faa.financial_approval_authorization_code as financial_approval_authorization_code, 
  faarg.ranking as ranking,                     
  faag.financial_approval_authorization_group_id as financial_approval_authorization_group_id, 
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
  coalesce(fatv.financial_approval_type_state, 'A') as financial_approval_type_state, 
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



CREATE VIEW v_financial_approval_authorization_rule_for_grid
 AS
select
  faar.financial_approval_authorization_rule_id as financial_approval_authorization_rule_id, 
  faar.authorization_rule_name as authorization_rule_name,
  faar.authorization_rule_type as authorization_rule_type,
  faarv.authorization_rule_state as authorization_rule_state, 
  facc.customer_category_name as customer_category_name,     
  faarv.financing_type as financing_type, 
   (select string_agg(m.market_code, ', ' order by m.market_code)
   from dfa_financial_approval_authorization_rule_market_restriction faarmr
        join lsy_market m on (m.market_id = faarmr.market_id)
   where faarmr.financial_approval_authorization_rule_version_id = faarv.financial_approval_authorization_rule_version_id) as market_codes,
  faarv.description as description  
  
from dfa_financial_approval_authorization_rule faar
     join lfa_financial_approval_customer_category facc on (facc.financial_approval_customer_category_id = faar.financial_approval_customer_category_id)
     join dfa_financial_approval_authorization_rule_version faarv on (faarv.financial_approval_authorization_rule_version_id = faar.current_financial_approval_authorization_rule_version_id)
;


ALTER TABLE dfa_financial_approval_email_notification ADD CONSTRAINT rel_dfa_financial_approval_email_notification_1 FOREIGN KEY (financial_approval_authorization_group_id) REFERENCES lfa_financial_approval_authorization_group (financial_approval_authorization_group_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_email_notification ADD CONSTRAINT rel_dfa_financial_approval_email_notification_2 FOREIGN KEY (market_id) REFERENCES lsy_market (market_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_email_notification ADD CONSTRAINT rel_dfa_financial_approval_email_notification_3 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_email_notification ADD CONSTRAINT rel_dfa_financial_approval_email_notification_4 FOREIGN KEY (financial_approval_customer_category_id) REFERENCES lfa_financial_approval_customer_category (financial_approval_customer_category_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_email_notification ADD CONSTRAINT rel_dfa_financial_approval_email_notification_5 FOREIGN KEY (financial_approval_car_segment_id) REFERENCES lfa_financial_approval_car_segment (financial_approval_car_segment_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_authorization_notification ADD CONSTRAINT rel_dfa_financial_approval_authorization_notification_1 FOREIGN KEY (financial_approval_authorization_id) REFERENCES dfa_financial_approval_authorization (financial_approval_authorization_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_authorization_notification ADD CONSTRAINT rel_dfa_financial_approval_authorization_notification_2 FOREIGN KEY (email_id) REFERENCES dsy_email (email_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_authorization_notification ADD CONSTRAINT rel_dfa_financial_approval_authorization_notification_3 FOREIGN KEY (sent_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

