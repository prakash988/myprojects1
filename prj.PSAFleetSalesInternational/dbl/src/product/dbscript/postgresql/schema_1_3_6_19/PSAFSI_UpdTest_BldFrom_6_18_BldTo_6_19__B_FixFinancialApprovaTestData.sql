/*
  Inserts the financial approval data

  (c) 2022 Baader Computer, Simon Kohout

*/

begin transaction;
update dfa_financial_approval_authorization_rule_restriction set operator='LE' where financial_approval_authorization_rule_restriction_id=3102;
update dfa_financial_approval_type_authorization set is_mandatory=false where authorization_level='I';
commit;