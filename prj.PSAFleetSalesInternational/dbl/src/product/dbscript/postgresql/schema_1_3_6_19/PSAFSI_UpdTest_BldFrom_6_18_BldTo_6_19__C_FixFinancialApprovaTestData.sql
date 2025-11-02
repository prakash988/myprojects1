/*
  Inserts the financial approval data

  (c) 2022 Baader Computer, Simon Kohout

*/

begin transaction;
update dfa_financial_approval_authorization_rule_restriction set integer_value=200 where financial_approval_authorization_rule_restriction_id=41011;
update dfa_financial_approval_authorization_rule_restriction set integer_value=2 where financial_approval_authorization_rule_restriction_id=11011;
update  dfa_financial_approval_authorization_rule_restriction set operator='GE' where restriction_type in ('V','IV','EV','HF') and operator='LE';
commit;