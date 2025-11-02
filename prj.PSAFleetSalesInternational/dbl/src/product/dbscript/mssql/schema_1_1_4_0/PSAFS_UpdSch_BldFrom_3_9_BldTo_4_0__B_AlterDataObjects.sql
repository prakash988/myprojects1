/*
  Alter database objects

  (c) 2016 Baader Computer, Roman Kunovsky

*/


ALTER TABLE lcu_contract_condition_special_bonus ADD is_available Bit NULL
go

ALTER TABLE lcu_contract_condition_special_bonus ADD is_applicable Bit NULL
go

ALTER TABLE lcu_contract_condition_special_bonus ADD special_bonus_application_comment Nvarchar(100) NULL
go

ALTER TABLE lcu_contract_condition_special_bonus ADD is_readonly Bit NULL
go


begin transaction
go

update lcu_contract_condition_special_bonus
set is_available = 1, is_applicable = 1, is_readonly = 0,
    special_bonus_application_comment = 'Beantragung Prämie über Fleet Sales'
go    

commit
go 
 
 
ALTER TABLE lcu_contract_condition_special_bonus ALTER COLUMN is_available Bit NOT NULL
go

ALTER TABLE lcu_contract_condition_special_bonus ALTER COLUMN is_applicable Bit NOT NULL
go

ALTER TABLE lcu_contract_condition_special_bonus ALTER COLUMN is_readonly Bit NOT NULL
go

 