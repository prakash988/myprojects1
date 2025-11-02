/*
  Inserts the "DIALOG" external system

  (c) 2023 Baader Computer, Roman Kunovsky

*/

begin transaction;

insert into lsy_external_system (
  external_system_id,
  external_system_code,
  external_system_name	
)
values (
  16, 
  'DIALOG',
  'DIALOG'	
);

insert into lsy_external_system_configuration (
  external_system_configuration_id,
  external_system_id,
  market_mandant_id,
  external_market_code,
  external_mandant_code,
  external_mandant_subsidiary_code,
  is_external_system_supported,	
  is_import_supported,
  is_export_supported,
  is_export_processing_supported,	
  export_file_name_pattern
)
values (
  160201,
  16,
  201,
  'DE',
  'AP',
  null,
  true,
  false,
  true,
  true,
  'D5GF048.TXT');

insert into lsy_external_system_configuration (
  external_system_configuration_id,
  external_system_id,
  market_mandant_id,
  external_market_code,
  external_mandant_code,
  external_mandant_subsidiary_code,
  is_external_system_supported,	
  is_import_supported,
  is_export_supported,
  is_export_processing_supported,	
  export_file_name_pattern
)
values (
  160202,
  16,
  202,
  'DE',
  'AC',
  null,
  true,
  false,
  true,
  true,
  'PY8BRPFJ.TXT');

insert into lsy_external_system_configuration (
  external_system_configuration_id,
  external_system_id,
  market_mandant_id,
  external_market_code,
  external_mandant_code,
  external_mandant_subsidiary_code,
  is_external_system_supported,	
  is_import_supported,
  is_export_supported,
  is_export_processing_supported,	
  export_file_name_pattern
)
values (
  160203,
  16,
  203,
  'DE',
  'DS',
  null,
  true,
  false,
  true,
  false,
  null);

commit;