/*
  Alter database objects

  (c) 2014 Baader Computer, Roman Kunovsky

*/



ALTER TABLE lcu_contract_type ADD action_bonus_supported Bit NULL
go

begin transaction
go

update lcu_contract_type
set action_bonus_supported = 0;

commit
go

ALTER TABLE lcu_contract_type ALTER COLUMN action_bonus_supported Bit NOT NULL
go


ALTER TABLE lcu_contract_condition_car_model_bonus ADD action_bonus Numeric(4,2) NULL
go

ALTER TABLE dcu_contract_car_model_bonus ADD action_bonus Numeric(4,2) NULL
go

