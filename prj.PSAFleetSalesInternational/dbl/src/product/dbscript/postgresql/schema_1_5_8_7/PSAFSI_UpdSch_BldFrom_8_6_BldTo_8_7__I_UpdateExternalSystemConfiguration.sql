/*
  Updates the OV Contrib configuration

  (c) 2023 Baader Computer, Roman Kunovsky

*/

begin transaction;

update lsy_external_system_configuration
set external_mandant_code = 'OV'
where external_system_id = 13 and mod(market_mandant_id, 100) in (4,5);

commit;


