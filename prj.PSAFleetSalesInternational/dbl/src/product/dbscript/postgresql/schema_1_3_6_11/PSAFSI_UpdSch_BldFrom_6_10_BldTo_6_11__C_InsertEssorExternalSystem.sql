/*
  Inserts ESSOR external system and its configuration

  (c) 2022 Baader Computer, Roman Kunovsky

*/

begin transaction;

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
  7000 + esc.market_mandant_id,
  7,
  esc.market_mandant_id,
  esc.external_market_code,
  coalesce(esc.external_mandant_subsidiary_code, esc.external_mandant_code),
  null,
  true,
  false,
  true,	
  esc.export_file_name_pattern	
from lsy_external_system_configuration esc
where esc.external_system_id = 11;     

commit;



