/*
  Alter database objects

  (c) 2015 Baader Computer, Roman Kunovsky

*/


ALTER TABLE dsy_system_configuration ADD max_diff_between_application_and_sales_contract_date_in_days Int
go

ALTER TABLE dsy_system_configuration ADD max_diff_between_application_and_sales_contract_date_warning Bit
go


begin transaction
go


update dsy_system_configuration
set max_diff_between_application_and_sales_contract_date_in_days = 14,
max_diff_between_application_and_sales_contract_date_warning = 1
go


commit
go



ALTER TABLE dsy_system_configuration ALTER COLUMN max_diff_between_application_and_sales_contract_date_in_days Int NOT NULL
go

ALTER TABLE dsy_system_configuration ALTER COLUMN max_diff_between_application_and_sales_contract_date_warning Bit NOT NULL
go


