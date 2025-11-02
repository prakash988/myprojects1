/*
  Update ARCAD external system

  (c) 2023 Baader Computer, Roman Kunovsky

*/


begin transaction;

update lsy_external_system_configuration
set is_external_system_supported = true, is_import_supported = true,
    external_mandant_code = (select mm.external_mandant_code from lsy_market_mandant mm where mm.market_mandant_id = lsy_external_system_configuration.market_mandant_id)
where external_system_id = 4 and mod(market_mandant_id, 100) in (6,7,8,10,12,13); 

commit;