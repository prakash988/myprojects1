/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dfa_financial_approval_authorization_notification DROP CONSTRAINT rel_dfa_financial_approval_authorization_notification_3;
ALTER TABLE dfa_financial_approval_authorization_notification DROP CONSTRAINT rel_dfa_financial_approval_authorization_notification_2;
ALTER TABLE dfa_financial_approval_authorization_notification DROP CONSTRAINT rel_dfa_financial_approval_authorization_notification_1;

DROP TRIGGER tu_dfa_financial_approval_authorization_notification ON dfa_financial_approval_authorization_notification;
DROP TRIGGER ti_dfa_financial_approval_authorization_notification ON dfa_financial_approval_authorization_notification;

DROP INDEX idx_dfa_financial_approval_authorization_notification_3;
DROP INDEX idx_dfa_financial_approval_authorization_notification_2;
DROP INDEX idx_dfa_financial_approval_authorization_notification_1;

ALTER TABLE dfa_financial_approval_authorization_notification DROP CONSTRAINT ak_dfa_financial_approval_authorization_notification_1;
ALTER TABLE dfa_financial_approval_authorization_notification DROP CONSTRAINT pk_dfa_financial_approval_authorization_notification;

DROP TABLE dfa_financial_approval_authorization_notification;

DROP SEQUENCE s_dfa_financial_approval_authorization_notification;

CREATE SEQUENCE s_dfa_financial_approval_notification
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


ALTER TABLE dsy_user ADD preferred_email Character varying(100);
ALTER TABLE dsy_user ADD preferred_phone Character varying(20);

ALTER TABLE dfa_financial_approval DROP COLUMN is_financed_by_bpf;
ALTER TABLE dfa_financial_approval DROP COLUMN is_associated_with_service_contracts;

ALTER TABLE dfa_financial_approval RENAME COLUMN is_central_validation TO is_forced_international_validation;
ALTER TABLE dfa_financial_approval ADD is_international_validation Boolean;

begin transaction;

update dfa_financial_approval
set is_international_validation = case when is_forced_international_validation = true then true else
  exists (select 1 
		  from dfa_financial_approval_authorization_rule_relation farr
		       join dfa_financial_approval_authorization_rule_version farv on (farv.financial_approval_authorization_rule_version_id = farr.financial_approval_authorization_rule_version_id)
		       join dfa_financial_approval_authorization_rule far on (far.financial_approval_authorization_rule_id = farv.financial_approval_authorization_rule_id)
		  where farr.financial_approval_id = dfa_financial_approval.financial_approval_id and far.authorization_level = 'I')
  end;

commit;

ALTER TABLE dfa_financial_approval ALTER COLUMN is_international_validation SET NOT NULL;


ALTER TABLE dfa_financial_approval_email_notification ADD comment Text;


CREATE TABLE dfa_financial_approval_notification(
 financial_approval_authorization_notification_id Integer NOT NULL,
 financial_approval_id Integer NOT NULL,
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

CREATE INDEX idx_dfa_financial_approval_notification_2 ON dfa_financial_approval_notification (email_id)
;

CREATE INDEX idx_dfa_financial_approval_notification_3 ON dfa_financial_approval_notification (sent_by)
;

CREATE INDEX idx_dfa_financial_approval_notification_1 ON dfa_financial_approval_notification (financial_approval_id)
;

ALTER TABLE dfa_financial_approval_notification ADD CONSTRAINT pk_dfa_financial_approval_notification PRIMARY KEY (financial_approval_authorization_notification_id)
;

ALTER TABLE dfa_financial_approval_notification ADD CONSTRAINT ak_dfa_financial_approval_notification_1 UNIQUE (financial_approval_id,email_id)
;

CREATE TRIGGER ti_dfa_financial_approval_notification
  BEFORE INSERT
  ON dfa_financial_approval_notification
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dfa_financial_approval_notification
  BEFORE UPDATE
  ON dfa_financial_approval_notification
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

CREATE VIEW v_financial_approval_email_notification_for_grid
 AS
select 
  faen.financial_approval_email_notification_id as financial_approval_email_notification_id,
  faen.market_id as market_id,
  faen.mandant_id as mandant_id,
  faag.authorization_group_name as authorization_group_name,
  coalesce(mk.market_name, '_all_') as market_name,
  coalesce(md.mandant_code, '_all_') as mandant_code,
  coalesce(facc.customer_category_name, '_all_') as customer_category_name,
  coalesce(facs.car_segment_name, '_all_') as car_segment_name,
  case faen.is_buyback when true then 'Y' when false then 'N' else 'A' end as buyback,
  case faen.is_f2m when true then 'Y' when false then 'N' else 'A' end as f2m,
  faen.email as email,
  faen.comment as comment

from dfa_financial_approval_email_notification faen
     join lfa_financial_approval_authorization_group faag on (faag.financial_approval_authorization_group_id = faen.financial_approval_authorization_group_id)
     left outer join lsy_market mk on (mk.market_id = faen.market_id)
     left outer join lsy_mandant md on (md.mandant_id = faen.mandant_id)
     left outer join lfa_financial_approval_customer_category facc on (facc.financial_approval_customer_category_id = faen.financial_approval_customer_category_id)
     left outer join lfa_financial_approval_car_segment facs on (facs.financial_approval_car_segment_id = faen.financial_approval_car_segment_id)
;


DROP VIEW v_user_for_grid
;
CREATE VIEW v_user_for_grid
 AS
select 
  u.user_id as user_id,
  u.user_ident as user_ident,
  u.username as username,
  u.first_name as first_name,
  u.last_name as last_name,
  coalesce(u.preferred_email, u.email) as email,
  u.active as active,
  u.visible as visible,
  (select string_agg(coalesce(urd.external_user_role_code, urd.user_role_code) || '.' || ma.market_code, ', ' order by urd.user_role_def_id, ma.market_id )
   from dsy_user_role ur
        join lsy_user_role_def urd on (urd.user_role_def_id = ur.user_role_def_id)
        join lsy_market ma on (ma.market_id = ur.market_id)
   where ur.user_id = u.user_id) as user_roles
  
from dsy_user u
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
  fa.financial_approval_code as financial_approval_code,   
  fat.financial_approval_type_name as financial_approval_type_name, 
  fa.financial_approval_state as financial_approval_state,
  fa.responsible_user_id as responsible_user_id, 
  resolveDisplayName(ru.first_name, ru.last_name) as responsible_user_name,
  fa.sales_type as sales_type,
  fa.financing_type as financing_type,
  fa.buyback_type as buyback_type, 
  fa.is_international_validation as is_international,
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


ALTER TABLE dfa_financial_approval_notification ADD CONSTRAINT rel_dfa_financial_approval_notification_2 FOREIGN KEY (email_id) REFERENCES dsy_email (email_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_notification ADD CONSTRAINT rel_dfa_financial_approval_notification_3 FOREIGN KEY (sent_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_notification ADD CONSTRAINT rel_dfa_financial_approval_notification_1 FOREIGN KEY (financial_approval_id) REFERENCES dfa_financial_approval (financial_approval_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
