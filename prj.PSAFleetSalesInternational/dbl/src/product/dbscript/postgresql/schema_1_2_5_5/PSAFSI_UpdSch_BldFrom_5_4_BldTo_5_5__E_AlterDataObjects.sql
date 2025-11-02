/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/


ALTER TABLE lsy_external_system_configuration ADD is_export_processing_supported Boolean;

begin transaction;

update lsy_external_system_configuration
set is_export_processing_supported = case when market_mandant_id in (23, 33, 43, 53, 63, 73, 83, 93) then false else is_export_supported end;

commit;

ALTER TABLE lsy_external_system_configuration ALTER COLUMN is_export_processing_supported SET NOT NULL;
ALTER TABLE lsy_external_system_configuration ADD CONSTRAINT check_lsy_external_system_configuration_2 CHECK (is_export_supported = true or is_export_processing_supported = false);
