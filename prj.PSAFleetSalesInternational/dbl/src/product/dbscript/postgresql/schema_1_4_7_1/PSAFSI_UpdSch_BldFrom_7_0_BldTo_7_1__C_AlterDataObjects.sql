/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dfa_financial_approval DROP CONSTRAINT ninancial_approval_buyback_type_check;

ALTER TABLE dfa_financial_approval ADD CONSTRAINT financial_approval_buyback_type_check CHECK (buyback_type in ('N', 'B', 'E'));
