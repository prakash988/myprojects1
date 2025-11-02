/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dfa_financial_approval DROP CONSTRAINT financial_approval_state_check;

ALTER TABLE dfa_financial_approval ADD CONSTRAINT financial_approval_state_check CHECK (financial_approval_state in ('P', 'R', 'A', 'C', 'E', 'W', 'L'));

