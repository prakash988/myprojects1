/*
  Alter database objects

  (c) 2014 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dsy_user ADD contact_documentation_max_days Int NULL
go



ALTER TABLE lcu_contract_type ADD for_mandant_customer Bit NULL
go

ALTER TABLE lcu_contract_type ADD for_non_mandant_customer Bit NULL
go

ALTER TABLE lcu_contract_type ADD active Bit NULL
go


begin transaction
go

update lcu_contract_type
set active = 1,
    for_mandant_customer = 1,
    for_non_mandant_customer = 1
go
    
update lcu_contract_type
set for_non_mandant_customer = 0
where contract_type_id = 8
go

update lcu_contract_type
set contract_type_code = 'BKML'
where contract_type_id = 7
go


commit
go




ALTER TABLE lcu_contract_type ALTER COLUMN for_mandant_customer Bit NOT NULL
go

ALTER TABLE lcu_contract_type ALTER COLUMN for_non_mandant_customer Bit NOT NULL
go

ALTER TABLE lcu_contract_type ALTER COLUMN active Bit NOT NULL
go


