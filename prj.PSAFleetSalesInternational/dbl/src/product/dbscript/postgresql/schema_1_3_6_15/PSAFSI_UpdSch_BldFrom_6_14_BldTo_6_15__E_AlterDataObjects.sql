/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dfa_financial_approval DROP CONSTRAINT protocol_sales_type_check;

ALTER TABLE dfa_financial_approval ADD CONSTRAINT financial_approval_sales_type_check CHECK (sales_type in ('D', 'C', 'N', 'O'));