/*
  Alter database objects

  (c) 2014 Baader Computer, Roman Kunovsky

*/





ALTER TABLE lcu_contract_type ADD action_code_supported Bit NULL
go

begin transaction
go

update lcu_contract_type
set action_code_supported = case when contract_type_name in ('Kundengruppe "L"', 'Kundengruppe "XL"', 'Kundengruppe "TL"') then 1 else 0 end;

commit
go

ALTER TABLE lcu_contract_type ALTER COLUMN action_code_supported Bit NOT NULL
go




ALTER TABLE dcu_contract_car_model_bonus ADD action_code Varchar(30) NULL
go
