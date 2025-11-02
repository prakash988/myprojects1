/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_financial_approval_for_grid;
DROP VIEW v_financial_approval_authorization_rule_for_grid;


ALTER TABLE dfa_financial_approval_authorization_rule_mandant_restrict DROP CONSTRAINT rel_dfa_financial_approval_authorization_rule_mandant_rest_3;

DROP INDEX idx_dfa_financial_approval_authorization_rule_mandant_rest_3;

ALTER TABLE dfa_financial_approval_authorization_rule_mandant_restrict
  DROP COLUMN is_obsolete,
  DROP COLUMN conflict_authorization_rule_mandant_restriction_id
;


ALTER TABLE dfa_financial_approval DROP CONSTRAINT rel_dfa_financial_approval_7;

DROP INDEX idx_dfa_financial_approval_7;

ALTER TABLE dfa_financial_approval
  DROP COLUMN financial_approval_deal_type_id
;

DROP INDEX idx_dfa_financial_approval_authorization_rule_1;
ALTER TABLE dfa_financial_approval_authorization_rule DROP CONSTRAINT ak_dfa_financial_approval_authorization_rule_1;

ALTER TABLE dfa_financial_approval_authorization_rule DROP CONSTRAINT rel_dfa_financial_approval_authorization_rule_1;



ALTER TABLE dfa_financial_approval_authorization_rule
  ADD COLUMN financial_approval_customer_category_id Integer;

begin transaction;

update dfa_financial_approval_authorization_rule
set financial_approval_customer_category_id = 1;

commit;

ALTER TABLE dfa_financial_approval_authorization_rule ALTER COLUMN financial_approval_customer_category_id SET NOT NULL;

CREATE INDEX idx_dfa_financial_approval_authorization_rule_1 ON dfa_financial_approval_authorization_rule (financial_approval_customer_category_id);

ALTER TABLE dfa_financial_approval_authorization_rule ADD CONSTRAINT ak_dfa_financial_approval_authorization_rule_1 UNIQUE (authorization_rule_name);

ALTER TABLE dfa_financial_approval_authorization_rule DROP COLUMN financial_approval_deal_type_id;


ALTER TABLE dfa_financial_approval_authorization_rule_version ADD COLUMN financing_type Character(1) 
        CONSTRAINT financial_approval_financing_type_check CHECK (financing_type in ('C', 'F', 'A'));

begin transaction;

update dfa_financial_approval_authorization_rule_version
set financing_type = 'A';

commit;

ALTER TABLE dfa_financial_approval_authorization_rule_version ALTER COLUMN financing_type SET NOT NULL;


DROP TRIGGER tu_lfa_financial_approval_deal_type ON lfa_financial_approval_deal_type;
DROP TRIGGER ti_lfa_financial_approval_deal_type ON lfa_financial_approval_deal_type;

ALTER TABLE lfa_financial_approval_deal_type DROP CONSTRAINT ak_lfa_financial_approval_deal_type_1;
ALTER TABLE lfa_financial_approval_deal_type DROP CONSTRAINT pk_lfa_financial_approval_deal_type;

DROP TABLE lfa_financial_approval_deal_type;

DROP SEQUENCE s_lfa_financial_approval_deal_type;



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


CREATE VIEW v_financial_approval_authorization_rule_for_grid
 AS
select
  faar.financial_approval_authorization_rule_id as financial_approval_authorization_rule_id, 
  faar.authorization_rule_name as authorization_rule_name,
  faar.authorization_rule_type as authorization_rule_type,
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


ALTER TABLE dfa_financial_approval_authorization_rule ADD CONSTRAINT rel_dfa_financial_approval_authorization_rule_1 FOREIGN KEY (financial_approval_customer_category_id) REFERENCES lfa_financial_approval_customer_category (financial_approval_customer_category_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;


