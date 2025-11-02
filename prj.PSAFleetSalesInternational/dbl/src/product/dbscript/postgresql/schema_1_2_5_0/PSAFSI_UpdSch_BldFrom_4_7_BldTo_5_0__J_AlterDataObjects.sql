/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/

ALTER TABLE lsy_external_system_configuration ADD is_external_system_supported Boolean;

begin transaction;

update lsy_external_system_configuration
set is_external_system_supported = case when external_system_id = 13 and market_mandant_id in (24, 34, 44, 54, 64, 75, 84) then false else true end; 

commit;

ALTER TABLE lsy_external_system_configuration ALTER COLUMN is_external_system_supported SET NOT NULL;

ALTER TABLE lsy_external_system_configuration ADD CONSTRAINT check_lsy_external_system_configuration_1 CHECK ((is_external_system_supported = true) or (is_import_supported = false and is_export_supported = false));
