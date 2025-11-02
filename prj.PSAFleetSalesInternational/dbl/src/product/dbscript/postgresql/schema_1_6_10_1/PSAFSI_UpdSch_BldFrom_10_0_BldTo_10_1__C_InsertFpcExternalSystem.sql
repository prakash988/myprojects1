/*
  Inserts FPC external system and its configuration

  (c) 2022 Baader Computer, Roman Kunovsky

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

insert into lsy_external_system (
  external_system_id,
  external_system_code,
  external_system_name	
)
values (
  17,
  'FPC',
  'xF Product catalog'	
);

insert into lsy_external_system_configuration (
  external_system_configuration_id,
  external_system_id,
  market_mandant_id,
  external_market_code,
  external_mandant_code,
  external_mandant_subsidiary_code,
  external_language_code,	
  is_external_system_supported,
  is_import_supported,
  is_export_supported,	
  is_export_processing_supported,	
  export_file_name_pattern	
)
select 
  170000 + esc.market_mandant_id,
  17,
  esc.market_mandant_id,
  case mm.market_id 
    when 2 then '3110'
    when 3 then '1000'
    when 4 then '3136'
    when 5 then '3124'
    when 6 then '3109'
    when 7 then '3112'
    when 8 then '3103'
    when 9 then '3123'
    when 10 then '3104'
    when 11 then '3122'
  end,
  case mm.mandant_id
    when 6 then '00'
    when 7 then '66'
    when 8 then '57'
    when 10 then '83'
    when 12 then '70'
    when 13 then '77'
  end,
  null,
  case when mm.market_id = 7 then '1' else null end,
  case when not mm.mandant_id in (1,2,3,4,5) then true else false end,
  case when not mm.mandant_id in (1,2,3,4,5) then true else false end,
  false,
  false,
  null	
from lsy_external_system_configuration esc
     join lsy_market_mandant mm on (mm.market_mandant_id = esc.market_mandant_id)
	 join dsy_system_configuration sc on (sc.market_mandant_id = esc.market_mandant_id)
where esc.external_system_id = 9
order by 1;

commit;

