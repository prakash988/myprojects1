/*
  Inserts CONTRIB external system and its configuration

  (c) 2021 Baader Computer, Roman Kunovsky

*/

begin transaction;

insert into lsy_external_system (
  external_system_id,
  external_system_code,
  external_system_name	
)
values (
  13,
  'CONTRIB',
  'CONTRIB'	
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
  13000 + mm.market_mandant_id,
  13,
  mm.market_mandant_id,
  m.market_code,
  case mm.mandant_id
    when 1 then 'AP'
    when 2 then 'AC'
    when 3 then 'AC'
    when 4 then 'OP'
    when 5 then 'VA'
  end,
  case mm.mandant_id
    when 1 then 'peugeot'
    when 2 then 'citroen'
    when 3 then 'citroen'
    when 4 then 'opel'
    when 5 then 'opel'
  end,
  false,
  false,	
  null	
from lsy_market_mandant mm
     join lsy_market m on (m.market_id = mm.market_id)
where mm.market_id <> 1;     


commit;


