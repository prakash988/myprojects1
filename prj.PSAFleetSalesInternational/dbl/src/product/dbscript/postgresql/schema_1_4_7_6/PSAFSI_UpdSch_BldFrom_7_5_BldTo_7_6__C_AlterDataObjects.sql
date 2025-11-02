/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dfa_financial_approval_authorization_rule_restriction DROP CONSTRAINT financial_approval_authorization_rule_restriction_type_check;

ALTER TABLE dfa_financial_approval_authorization_rule_restriction ADD CONSTRAINT 
  financial_approval_authorization_rule_restriction_type_check CHECK (restriction_type in ('V', 'M', 'GA', 'GP', 'GG', 'BB', 'RE', 'MI', 'IV', 'LV'));

