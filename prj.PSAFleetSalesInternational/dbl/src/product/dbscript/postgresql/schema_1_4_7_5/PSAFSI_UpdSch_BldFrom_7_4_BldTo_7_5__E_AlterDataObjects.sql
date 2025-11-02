/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_financial_approval_authorization_rule_for_grid;

CREATE VIEW v_financial_approval_authorization_rule_for_grid
 AS
select
  faar.financial_approval_authorization_rule_id as financial_approval_authorization_rule_id,    
  faar.current_financial_approval_authorization_rule_version_id as current_financial_approval_authorization_rule_version_id, 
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
