/*
  Update external system configurations

  (c) 2021 Baader Computer, Roman Kunovsky

*/

begin transaction;

update lsy_external_system
set external_system_code = 'CRONOS', external_system_name = 'CRONOS'
where external_system_id = 6;


insert into lsy_external_system (
  external_system_id,
  external_system_code,
  external_system_name	
)
values (
  12,
  'C1ST',
  'C1ST'	
);


insert into lsy_external_system_configuration (
  external_system_configuration_id,
  external_system_id,
  market_mandant_id,
  external_market_code,
  external_mandant_code,
  external_mandant_subsidiary_code,
  is_import_supported,
  is_export_supported,	
  export_file_name_pattern	
)
select 
  12000 + mm.market_mandant_id,
  12,
  mm.market_mandant_id,
  m.market_code,
  case mm.mandant_id
    when 1 then 'AP'
    when 2 then 'AC'
    when 3 then 'DS'
    when 4 then 'OP'
  end,
  null,
  false,
  false,	
  null	
from lsy_market_mandant mm
     join lsy_market m on (m.market_id = mm.market_id)
where mm.market_id <> 1;     


commit;


