/*
  Alter database objects

  (c) 2022 Baader Computer, Simon Kohout

*/
ALTER TABLE dfa_financial_approval_type_authorization_trn DROP CONSTRAINT check_dfa_financial_approval_type_authorization_trn_1;
ALTER TABLE dfa_financial_approval_type_authorization_trn ADD CONSTRAINT check_dfa_financial_approval_type_authorization_trn_1 CHECK ((financial_approval_type_version_id is not null and financial_approval_type_authorization_id is null) or
(financial_approval_type_version_id is not null and financial_approval_type_authorization_id is not null) or (financial_approval_type_version_id is null and financial_approval_type_authorization_id is null));
