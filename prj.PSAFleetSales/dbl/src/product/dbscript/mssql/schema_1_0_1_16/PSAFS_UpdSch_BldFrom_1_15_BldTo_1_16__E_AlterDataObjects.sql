/*
  Alter database objects

  (c) 2014 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dcu_contract_period DROP CONSTRAINT ak_dcu_contract_period_1
go

ALTER TABLE dcu_contract_period ADD CONSTRAINT ak_dcu_contract_period_1 UNIQUE (contract_id, contract_condition_id, valid_since)
go

ALTER TABLE dcu_contract_period ADD CONSTRAINT ak_dcu_contract_period_2 UNIQUE (contract_id, contract_condition_id, valid_until)
go



