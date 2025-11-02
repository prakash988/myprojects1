/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dbo_bonus DROP CONSTRAINT bonus_state_check;

ALTER TABLE dbo_bonus ADD CONSTRAINT bonus_state_check CHECK (bonus_state in ('P', 'L', 'A', 'E', 'C'));
