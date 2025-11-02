/*
  Inserts ISIS external system and its configuration

  (c) 2022 Baader Computer, Roman Kunovsky

*/

begin transaction;

insert into lsy_external_system (
  external_system_id,
  external_system_code,
  external_system_name	
)
values (
  14,
  'ISIS',
  'ISIS'	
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
  export_file_name_pattern	
)
select 
  14000 + esc.market_mandant_id,
  14,
  esc.market_mandant_id,
  esc.external_market_code,
  esc.external_mandant_code,
  esc.external_mandant_subsidiary_code,
  esc.is_external_system_supported,
  esc.is_import_supported,
  esc.is_export_supported,	
  esc.export_file_name_pattern	
from lsy_external_system_configuration esc
where esc.external_system_id = 6;     

commit;


