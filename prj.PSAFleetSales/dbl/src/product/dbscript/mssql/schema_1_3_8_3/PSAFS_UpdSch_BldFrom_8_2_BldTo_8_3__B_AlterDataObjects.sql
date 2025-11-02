/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dsy_system_configuration ADD max_application_sales_contract_date Datetime2(3) NULL
go

ALTER TABLE dsy_system_configuration ADD profleets_contract_export_until Datetime2(3) NULL
go

ALTER TABLE dsy_system_configuration ADD profleets_application_export_until Datetime2(3) NULL
go
