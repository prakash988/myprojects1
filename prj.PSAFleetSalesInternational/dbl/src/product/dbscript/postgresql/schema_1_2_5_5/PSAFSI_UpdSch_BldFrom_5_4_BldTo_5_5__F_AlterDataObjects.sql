/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dsy_system_configuration ADD is_regular_init_export_supported Boolean;

begin transaction;

update dsy_system_configuration
set is_regular_init_export_supported = case when market_mandant_id in (61, 62, 63, 64) then true else false end;

commit;

ALTER TABLE dsy_system_configuration ALTER COLUMN is_regular_init_export_supported SET NOT NULL;
