/*
  Updates the external system configuration 

  (c) 2021 Baader Computer, Roman Kunovsky

*/

begin transaction;

update lsy_external_system_configuration
set external_mandant_subsidiary_code = 'DS'
where external_system_id = 11 and market_mandant_id in (13, 23, 33, 43, 53, 63);

commit;

