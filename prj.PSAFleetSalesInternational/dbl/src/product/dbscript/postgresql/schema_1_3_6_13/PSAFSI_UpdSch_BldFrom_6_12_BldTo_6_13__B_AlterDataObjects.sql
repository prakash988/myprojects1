/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dsy_system_configuration ADD is_protocol_management_supported Boolean;
ALTER TABLE dsy_system_configuration ADD is_financial_approval_supported Boolean;

begin transaction;

update dsy_system_configuration
set is_protocol_management_supported = true, is_financial_approval_supported = false;

commit;

ALTER TABLE dsy_system_configuration ALTER COLUMN is_protocol_management_supported SET NOT NULL;
ALTER TABLE dsy_system_configuration ALTER COLUMN is_financial_approval_supported SET NOT NULL;



ALTER TABLE lsy_market ADD is_protocol_management_supported Boolean;
ALTER TABLE lsy_market ADD is_financial_approval_supported Boolean;

begin transaction;

update lsy_market
set is_protocol_management_supported = true, is_financial_approval_supported = false;

commit;

ALTER TABLE lsy_market ALTER COLUMN is_protocol_management_supported SET NOT NULL;
ALTER TABLE lsy_market ALTER COLUMN is_financial_approval_supported SET NOT NULL;





