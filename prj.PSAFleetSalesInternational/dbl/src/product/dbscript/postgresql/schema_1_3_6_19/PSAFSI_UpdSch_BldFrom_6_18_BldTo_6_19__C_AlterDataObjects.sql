/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dsy_system_configuration ADD is_national_protocol_exported_as_local Boolean;

begin transaction;

update dsy_system_configuration
set is_national_protocol_exported_as_local = case when market_mandant_id in (71, 72, 73, 75) then true else false end;  

commit;

ALTER TABLE dsy_system_configuration ALTER COLUMN is_national_protocol_exported_as_local SET NOT NULL;
