/*
  Inserts the external system configurations for the "Financial Team"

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
  is_export_processing_supported,	
  export_file_name_pattern
)
select
  150000 + mm.market_mandant_id,
  15,
  mm.market_mandant_id,
  mk.market_code,
  mm.external_mandant_code,
  null,
  sc.is_protocol_management_supported,
  false,
  sc.is_protocol_management_supported,
  sc.is_protocol_management_supported,
  case when sc.is_protocol_management_supported then 'financial_daily_export_' || lower(mm.external_mandant_code) || lower(mk.market_code) || '.xlsx' else null end  
from dsy_system_configuration sc
     join lsy_market_mandant mm on (mm.market_mandant_id = sc.market_mandant_id)
	 join lsy_market mk on (mk.market_id = mm.market_id);

commit;

