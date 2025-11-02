/*
  Inserts the external data

  (c) 2023 Baader Computer, Roman Kunovsky

*/

begin transaction;

insert into lsy_external_system (
  external_system_id,
  external_system_code,
  external_system_name	
)
values (
  20,
  'GCP',
  'Generic car pool'	
);

insert into lsy_external_system_configuration (
  external_system_configuration_id,
  external_system_id,
  market_mandant_id,
  external_market_code,
  external_mandant_code,
  external_mandant_subsidiary_code,
  external_language_code,	
  external_service_code,
  is_external_system_supported,
  is_import_supported,
  is_export_supported,	
  is_export_processing_supported,	
  export_file_name_pattern	
)
select 
  200000 + mm.market_mandant_id,
  20,
  mm.market_mandant_id,
  null,
  null,
  null,
  null,
  'SIRWEB',
  true,
  true,
  false,
  false,
  null	
from lsy_market_mandant mm
where mm.market_id = 6;

commit;

