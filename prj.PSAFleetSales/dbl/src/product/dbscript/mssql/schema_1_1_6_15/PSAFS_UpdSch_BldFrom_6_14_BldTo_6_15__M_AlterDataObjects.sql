/*
  Alter database objects

  (c) 2018 Baader Computer, Roman Kunovsky

*/


ALTER TABLE dsy_system_configuration ADD customer_contract_period_split_required_since Datetime2(3)
go

begin transaction
go

update dsy_system_configuration
set customer_contract_period_split_required_since = 
  case mandant_id 
    when 1 then '2018-10-24 00:00:00.000' 
    when 2 then '2014-01-01 00:00:00.000' 
    when 3 then '2018-01-01 00:00:00.000' 
  end;

commit
go


ALTER TABLE dsy_system_configuration ALTER COLUMN customer_contract_period_split_required_since Datetime2(3) NOT NULL
go

