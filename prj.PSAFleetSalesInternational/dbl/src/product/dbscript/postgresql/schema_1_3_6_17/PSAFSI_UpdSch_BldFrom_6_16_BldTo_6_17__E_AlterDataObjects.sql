/*
  Alter database objects

  (c) 2022 Baader Computer, Simon Kohout

*/
ALTER TABLE dfa_financial_approval_authorization_rule_restriction DROP CONSTRAINT IF EXISTS financial_approval_authorization_rule_restriction_operator_check;
ALTER TABLE dfa_financial_approval_authorization_rule_restriction DROP CONSTRAINT IF EXISTS financial_approval_authorization_rule_restriction_operator_chck;
ALTER TABLE dfa_financial_approval_authorization_rule_restriction DROP CONSTRAINT IF EXISTS financial_approval_authorization_rule_restriction_operator_chec;
ALTER TABLE dfa_financial_approval_authorization_rule_restriction DROP CONSTRAINT IF EXISTS bonus_recipient_type_check;

ALTER TABLE dfa_financial_approval_authorization_rule_restriction ADD CONSTRAINT financial_approval_authorization_rule_restriction_operator_chck CHECK (operator in ('EQ', 'GT', 'GE', 'LT', 'LE', 'IC', 'EC'));