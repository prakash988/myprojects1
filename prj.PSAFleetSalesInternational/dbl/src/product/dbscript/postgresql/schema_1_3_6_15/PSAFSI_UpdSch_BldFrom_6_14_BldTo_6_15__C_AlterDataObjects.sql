/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

ALTER TABLE lfa_financial_approval_authorization_group ADD COLUMN 
 authorization_level Character(1) NOT NULL
        CONSTRAINT financial_approval_authorization_level_check CHECK (authorization_level in ('N', 'I'));
