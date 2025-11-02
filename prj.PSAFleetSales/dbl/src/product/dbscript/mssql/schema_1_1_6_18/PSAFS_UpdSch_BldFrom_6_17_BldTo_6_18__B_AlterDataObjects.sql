/*
  Alter database objects

  (c) 2018 Baader Computer, Roman Kunovsky

*/

ALTER TABLE lcu_contract_type ADD is_same_contract_conditions_for_contract_supported Bit
go


begin transaction
go

update lcu_contract_type
set is_same_contract_conditions_for_contract_supported = 0

commit
go


ALTER TABLE lcu_contract_type ALTER COLUMN is_same_contract_conditions_for_contract_supported Bit NOT NULL
go




ALTER TABLE dca_car_bonus_application ADD customer_contract_usage_type Varchar(10) NULL
go

