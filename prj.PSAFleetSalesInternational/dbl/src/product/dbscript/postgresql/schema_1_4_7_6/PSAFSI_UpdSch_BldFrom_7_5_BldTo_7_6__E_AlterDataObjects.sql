/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dfa_financial_approval DROP COLUMN expected_gross_profit;


ALTER TABLE dfa_financial_approval_email_configuration ADD body_plain_text Text;

begin transaction;

UPDATE dfa_financial_approval_email_configuration
set body_plain_text = body;

commit;

ALTER TABLE dfa_financial_approval_email_configuration ALTER COLUMN body_plain_text SET NOT NULL;


DROP VIEW v_financial_approval_email_configuration_for_grid
;
CREATE VIEW v_financial_approval_email_configuration_for_grid
 AS
select
  faec.financial_approval_email_configuration_id as financial_approval_email_configuration_id,
  faec.financial_approval_email_type as financial_approval_email_type,
  mk.market_id as market_id,
  mk.market_name as market_name, 
  l.language_id as language_id,
  l.language_name as language_name,
  faec.subject as subject,
  faec.body as body,            
  faec.body_plain_text as body_plain_text,            
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  faec.created_at as created_at,
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  faec.changed_at as changed_at
 
 from dfa_financial_approval_email_configuration faec  
      left outer join lsy_market mk on (mk.market_id = faec.market_id)
      join lsy_language l on (l.language_id = faec.language_id) 
      join dsy_user cru on (cru.user_id = faec.created_by)
      join dsy_user chu on (chu.user_id = faec.changed_by)
;

