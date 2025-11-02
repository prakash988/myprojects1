/*
  Updates the financial approval data

  (c) 2022 Baader Computer, Simon Kohout

*/

begin transaction;

update dfa_financial_approval_authorization_rule_version 
set financial_approval_authorization_rule_id=4
where financial_approval_authorization_rule_version_id=41;

commit;

