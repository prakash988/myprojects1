/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dfa_financial_approval_type_authorization_restriction ALTER COLUMN volume_threshold DROP NOT NULL;
